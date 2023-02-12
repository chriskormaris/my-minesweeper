package com.chriskormaris.myminesweeper.gui;


import com.chriskormaris.myminesweeper.api.ai.AI;
import com.chriskormaris.myminesweeper.api.ai.FastAI;
import com.chriskormaris.myminesweeper.api.ai.PLResolutionAI;
import com.chriskormaris.myminesweeper.api.ai.cnf.CNFClause;
import com.chriskormaris.myminesweeper.api.board.MinesweeperBoard;
import com.chriskormaris.myminesweeper.api.board.Move;
import com.chriskormaris.myminesweeper.api.board.Square;
import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import com.chriskormaris.myminesweeper.api.enumeration.GuiStyle;
import com.chriskormaris.myminesweeper.api.enumeration.PlayerType;
import com.chriskormaris.myminesweeper.api.enumeration.SquareContent;
import com.chriskormaris.myminesweeper.api.enumeration.SquareType;
import com.chriskormaris.myminesweeper.api.util.Constants;
import com.chriskormaris.myminesweeper.gui.util.GameParameters;
import com.chriskormaris.myminesweeper.gui.util.GuiConstants;
import com.chriskormaris.myminesweeper.gui.util.ResourceLoader;
import com.chriskormaris.myminesweeper.gui.util.SoundUtils;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.Stack;

import static com.chriskormaris.myminesweeper.gui.util.GuiConstants.AI_LANDED_ON_MINE_MESSAGE;
import static com.chriskormaris.myminesweeper.gui.util.GuiConstants.AI_WINS_MESSAGE;
import static com.chriskormaris.myminesweeper.gui.util.GuiConstants.HUMAN_LANDED_ON_MINE_MESSAGE;
import static com.chriskormaris.myminesweeper.gui.util.GuiConstants.HUMAN_WINS_MESSAGE;
import static com.chriskormaris.myminesweeper.gui.util.GuiConstants.OUT_OF_TIME_MESSAGE;
import static com.chriskormaris.myminesweeper.gui.util.GuiConstants.TITLE;


public class GUI {

	private static int WIDTH = GuiConstants.DEFAULT_WIDTH;
	private static final int HEIGHT = GuiConstants.DEFAULT_HEIGHT;

	public static GameParameters gameParameters = new GameParameters();
	public static GameParameters newGameParameters = new GameParameters(gameParameters);

	public static JFrame frame;

	public static JPanel gui = new JPanel();
	public static JPanel minesweeperBoardPanel;

	public static JToolBar northTools = new JToolBar();
	public static JToolBar southTools = new JToolBar();

	public static JLabel turnLabel;
	public static JLabel remainingFlagsLabel;
	public static JLabel remainingSecondsLabel;

	// The position (0, 0) of the gameBoardSquares,
	// corresponds to the position (0, 0) of the Minesweeper's gameBoard.
	public static JButton[][] minesweeperBoardButtons;

	// The position (0, 0) of the "minesweeperBoard.getGameBoard()" is the upper left button
	// of the JButton array "minesweeperBoardSquares".
	// The position (numOfRows-1, 0) of the "minesweeperBoard.getGameBoard()" is the lower left button
	// of the JButton array "minesweeperBoardSquares".
	public static MinesweeperBoard minesweeperBoard = new MinesweeperBoard();

	// These stacks of "MinesweeperBoard" objects are used to handle the "undo" and "redo" functionality.
	public static Stack<MinesweeperBoard> previousMinesweeperBoards = new Stack<>();
	public static Stack<MinesweeperBoard> redoMinesweeperBoards = new Stack<>();

	public static boolean buttonsEnabled = false;
	public static MinesweeperBoard savedGameBoard;
	public static Timer timer;
	public static int elapsedSeconds;

	// This variable is used to fix a bug about popping up the gameOver window twice,
	// when winning the game.
	public static boolean isGameOver = false;

	public static AI ai;

	private static JMenuBar menuBar;
	private static JMenu fileMenu;
	private static JMenuItem newGameItem;
	private static JMenuItem undoItem;
	private static JMenuItem redoItem;
	private static JMenuItem exportToGifItem;
	private static JMenuItem settingsItem;
	private static JMenuItem saveCheckpointItem;
	private static JMenuItem loadCheckpointItem;
	private static JMenuItem exitItem;
	private static JMenu helpMenu;
	private static JMenuItem howToPlayItem;
	private static JMenuItem aiItem;
	private static JMenuItem aboutItem;


	public GUI(String title) {
		// Change JDialog style.
		// JDialog.setDefaultLookAndFeelDecorated(true);

		configureGuiStyle();
		initializeGUI();
		initializeAI();

		// Set up the main GUI.
		// gui.setBorder(new EmptyBorder(0, 0, 0, 0));
		gui.setLayout(new BoxLayout(gui, BoxLayout.Y_AXIS));


		if (gameParameters.getPlayerType() == PlayerType.HUMAN && gameParameters.isEnableTimeLimit()) {
			initializeTimer();
		} else {
			if (timer != null) {
				elapsedSeconds = 0;
				timer.stop();
			}
		}

		frame = new JFrame(title);
		frame.add(gui);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setLocationByPlatform(true);

		// ensures the frame is the minimum size it needs to be
		// in order display the components within it
		frame.pack();

		frame.setSize(new Dimension(WIDTH, HEIGHT));

		// ensures the minimum size is enforced.
		frame.setMinimumSize(frame.getSize());

		frame.setLocation((int) (GuiConstants.SCREEN_SIZE.getWidth() - frame.getWidth()) / 2, 5);

		frame.setResizable(false);
		// frame.setFocusable(true);

		BufferedImage icon = null;
		try {
			icon = ImageIO.read(ResourceLoader.load(GuiConstants.ICON_PATH));
			frame.setIconImage(icon);
		} catch (IOException ex) {
			ex.printStackTrace();
		}

		// ALTERNATIVELY, use an empty transparent icon as an image
		/* BufferedImage icon = new BufferedImage(
				gameParameters.squareSize,
				gameParameters.squareSize,
				BufferedImage.TYPE_INT_ARGB
		);*/

		frame.setIconImage(icon);

		menuBar = new JMenuBar();

		fileMenu = new JMenu("File");
		newGameItem = new JMenuItem("New Game");
		undoItem = new JMenuItem("Undo    Ctrl+Z");
		redoItem = new JMenuItem("Redo    Ctrl+Y");
		exportToGifItem = new JMenuItem("Export to .gif");
		settingsItem = new JMenuItem("Settings");
		saveCheckpointItem = new JMenuItem("Save Checkpoint");
		loadCheckpointItem = new JMenuItem("Load Checkpoint");
		exitItem = new JMenuItem("Exit");

		helpMenu = new JMenu("Help");
		howToPlayItem = new JMenuItem("How to Play");
		aiItem = new JMenuItem("Artificial Intelligence");
		aboutItem = new JMenuItem("About");

		undoItem.setEnabled(false);
		redoItem.setEnabled(false);

		loadCheckpointItem.setEnabled(false);

		newGameItem.addActionListener(e -> startNewGame());

		undoItem.addActionListener(e -> {
			undoLastMove();
			saveCheckpointItem.setEnabled(true);
		});

		redoItem.addActionListener(e -> redoNextMove());

		exportToGifItem.addActionListener(e -> exportToGif());

		settingsItem.addActionListener(e -> {
			SettingsWindow settings = new SettingsWindow(frame);
			settings.setVisible(true);
		});

		saveCheckpointItem.addActionListener(e -> {
			if (!minesweeperBoard.isTerminalState()) {
				System.out.println("Game saved!");
				savedGameBoard = new MinesweeperBoard(minesweeperBoard);
				loadCheckpointItem.setEnabled(true);
			}
		});

		loadCheckpointItem.addActionListener(e -> {
			if (savedGameBoard != null) {
				System.out.println("Game loaded!");
				startNewGame();
				minesweeperBoard = new MinesweeperBoard(savedGameBoard);

				System.out.println();
				System.out.println(minesweeperBoard);

				redrawSquares();

				setNumOfRemainingFlagsMessage();
				setTurnMessage();

				elapsedSeconds = 0;
				if (timer != null) {
					timer.restart();
				}
			}
		});

		exitItem.addActionListener(e -> System.exit(0));

		howToPlayItem.addActionListener(e -> JOptionPane.showMessageDialog(null,
				"Play the traditional Minesweeper game, on a 10x10 or 16x30 dimensions board (or with other dimensions of your choice).\n"
						+ "Your goal is to flag only the mine squares and probe all other squares, without making a mistake or running out of time!\n"
						+ "The option to play with a countdown timer is optional.\n"
						+ "To determine if a square contains a mine, you need to look at the open neighbor squares,\n"
						+ "which will either be empty or will contain a number, indicating the square's number of neighbor squares with a mine.\n"
						+ "Do a left click to probe a square. Do a right click to flag, un-flag or place a question mark on a square.",
				"How to Play", JOptionPane.INFORMATION_MESSAGE));

		aiItem.addActionListener(e -> JOptionPane.showMessageDialog(null,
				"I've implemented two AI algorithms that use Propositional Logic with sub-clauses in CNF,\n" +
						"to store the state of the unprobed neighbor squares, that exist next to probed squares.\n"
						+ "    1) The first AI is faster, but has lower probability to win. I've named it \"Fast AI\".\n"
						+ "The \"Fast AI\" searches the Knowledge Base (KB) for sub-clauses with a single literal, for all the squares of the board.\n"
						+ "    2) The second AI is slower in big boards, but has higher probability to win. I've named it \"PL Resolution AI\".\n"
						+ "The \"PL Resolution AI\" does the following process:\n"
						+ "First, just like the \"Fast AI\", it searches the Knowledge Base (KB) for sub-clauses with a single literal,\n"
						+ "for all the squares of the board.\n"
						+ "Then, if no such sub-clause is found, it applies PL resolution on all the squares of the board.",
				"Artificial Intelligence", JOptionPane.INFORMATION_MESSAGE));

		aboutItem.addActionListener(e -> {
			String message = "A traditional minesweeper game.\n"
					+ "© Created by: Christos Kormaris, Athens 2021\n"
					+ "Version " + GuiConstants.VERSION;

			BufferedImage img = null;
			try {
				img = ImageIO.read(ResourceLoader.load(GuiConstants.ICON_PATH));
			} catch (IOException ex) {
				ex.printStackTrace();
			}

			// ALTERNATIVELY, use an empty transparent icon as an image
			// BufferedImage img = new BufferedImage(
			//		gameParameters.squareSize, gameParameters.squareSize, BufferedImage.TYPE_INT_ARGB);

			Image dImg = img.getScaledInstance(
					gameParameters.getSquarePixelSize(),
					gameParameters.getSquarePixelSize(),
					Image.SCALE_SMOOTH
			);
			ImageIcon icon1 = new ImageIcon(dImg);

			JOptionPane.showMessageDialog(frame, message, "About", JOptionPane.PLAIN_MESSAGE, icon1);
		});

		fileMenu.add(newGameItem);
		fileMenu.add(undoItem);
		fileMenu.add(redoItem);
		fileMenu.add(exportToGifItem);
		fileMenu.add(settingsItem);
		fileMenu.add(saveCheckpointItem);
		fileMenu.add(loadCheckpointItem);
		fileMenu.add(exitItem);

		helpMenu.add(howToPlayItem);
		helpMenu.add(aiItem);
		helpMenu.add(aboutItem);

		menuBar.add(fileMenu);
		menuBar.add(helpMenu);

		frame.setJMenuBar(menuBar);

		frame.setVisible(true);
		frame.addKeyListener(undoRedoKeyListener);
	}

	private static final KeyListener undoRedoKeyListener = new KeyListener() {
		@Override
		public void keyTyped(KeyEvent e) {
			// System.out.println("keyTyped = " + KeyEvent.getKeyText(e.getKeyCode()));
		}

		@Override
		public void keyPressed(KeyEvent e) {
			// System.out.println("keyPressed = " + KeyEvent.getKeyText(e.getKeyCode()));
			if (((e.getModifiersEx() & KeyEvent.CTRL_DOWN_MASK) != 0) &&
					(e.getKeyCode() == KeyEvent.VK_Z)) {
				undoLastMove();
			} else if (((e.getModifiersEx() & KeyEvent.CTRL_DOWN_MASK) != 0) &&
					(e.getKeyCode() == KeyEvent.VK_Y)) {
				redoNextMove();
			}
		}

		@Override
		public void keyReleased(KeyEvent e) {
			// System.out.println("keyReleased = " + KeyEvent.getKeyText(e.getKeyCode()));
		}
	};

	private static void initializeAI() {
		if (gameParameters.getAiType() == AiType.PL_RESOLUTION_AI) {
			ai = new PLResolutionAI();
		} else {
			ai = new FastAI();
		}
	}

	private static void configureGuiStyle() {
		try {
			// UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			if (gameParameters.getGuiStyle() == GuiStyle.CROSS_PLATFORM_STYLE) {
				// Option 1
				UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
			} else if (gameParameters.getGuiStyle() == GuiStyle.NIMBUS_STYLE) {
				// Option 2
				for (LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
					if ("Nimbus".equals(info.getName())) {
						UIManager.setLookAndFeel(info.getClassName());
						break;
					}
				}
			}
		} catch (Exception ex1) {
			try {
				UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
			} catch (Exception ex2) {
				ex2.printStackTrace();
			}
		}
	}


	private static void setNumOfRemainingFlagsMessage() {
		remainingFlagsLabel.setText(", Remaining flags: " + minesweeperBoard.getNumOfRemainingFlags());
	}


	private static void setRemainingSecondsMessage() {
		if (gameParameters.getPlayerType() == PlayerType.HUMAN && gameParameters.isEnableTimeLimit()) {
			int remainingSeconds = gameParameters.getGameOverSeconds() - elapsedSeconds;
			remainingSecondsLabel.setText("Elapsed seconds: " + elapsedSeconds + ", Remaining seconds: " + remainingSeconds);
		} else {
			remainingSecondsLabel.setText("");
		}
	}

	private static void setTurnMessage() {
		turnLabel.setText("Turn: " + minesweeperBoard.getTurn());
	}


	private static void undoLastMove() {
		if (!previousMinesweeperBoards.isEmpty()) {
			System.out.println("Undo is pressed!");

			redoMinesweeperBoards.push(new MinesweeperBoard(minesweeperBoard));

			minesweeperBoard = previousMinesweeperBoards.pop();

			isGameOver = false;

			// This is true if any terminal state has occurred.
			// The terminal states are: "land on mine", "out of time" and "win".
			if (!buttonsEnabled) {
				buttonsEnabled = true;
			}

			redrawSquares();

			System.out.println();
			System.out.println(minesweeperBoard);

			setNumOfRemainingFlagsMessage();
			setTurnMessage();

			if (gameParameters.getPlayerType() == PlayerType.HUMAN) {
				elapsedSeconds = 0;
				if (timer != null) {
					timer.restart();
				}
			}

			if (previousMinesweeperBoards.isEmpty()) {
				undoItem.setEnabled(false);
			}

			if (redoItem != null)
				redoItem.setEnabled(true);
		}
	}


	// NOTE: We are not able to perform a redo,
	// if we are in a terminal state, because the game has ended.
	private static void redoNextMove() {
		if (!redoMinesweeperBoards.isEmpty()) {
			System.out.println("Redo is pressed!");

			previousMinesweeperBoards.push(new MinesweeperBoard(minesweeperBoard));

			minesweeperBoard = redoMinesweeperBoards.pop();

			if (redoMinesweeperBoards.isEmpty()) {
				redoItem.setEnabled(false);
			}

			redrawSquares();

			if (gameParameters.getPlayerType() == PlayerType.HUMAN) {
				if (minesweeperBoard.hasLandedOnMine()) {
					gameOver(HUMAN_LANDED_ON_MINE_MESSAGE, "You Lose");
				} else if (minesweeperBoard.isWin()) {
					gameOver(HUMAN_WINS_MESSAGE, "You Win");
				}
			} else {
				if (minesweeperBoard.hasLandedOnMine()) {
					gameOver(AI_LANDED_ON_MINE_MESSAGE, "AI Loses");
				} else if (minesweeperBoard.isWin()) {
					gameOver(HUMAN_WINS_MESSAGE, "AI Wins");
				}
			}

			System.out.println();
			System.out.println(minesweeperBoard);

			setNumOfRemainingFlagsMessage();
			setTurnMessage();

			if (gameParameters.getPlayerType() == PlayerType.HUMAN) {
				elapsedSeconds = 0;
				if (timer != null) {
					timer.restart();
				}
			}

			if (undoItem != null)
				undoItem.setEnabled(true);
		}
	}


	public static void exportToGif() {
		String gifName = JOptionPane.showInputDialog("Please type the exported \".gif\" file name:", "com.chriskormaris.myminesweeper.minesweeper.gif");

		if (gifName != null) {
			BufferedImage bi = new BufferedImage(gui.getSize().width, gui.getSize().height, BufferedImage.TYPE_INT_ARGB);
			Graphics g = bi.createGraphics();
			gui.paint(g);
			g.dispose();
			try {
				ImageIO.write(bi, "gif", new File(gifName));
				System.out.println("Exported .gif file!");
			} catch (Exception ex) {
				System.err.println("Error exporting .gif file!");
				System.err.flush();
			}
		}
	}


	private static void initializeGUI() {
		initializeNorthToolbar();
		initializeMinesweeperBoardPanel();
		initializeMinesweeperBoardButtons();
		initializeSouthToolbar();
	}


	private static void initializeTimer() {
		timer = new Timer(1000, e -> {
			if (!minesweeperBoard.isTerminalState()) {
				if (gameParameters.getGameOverSeconds() - elapsedSeconds == 0 && gameParameters.isEnableTimeLimit()) {
					minesweeperBoard.setTimeUp(true);
					gameOver(OUT_OF_TIME_MESSAGE, "Out of Time");
				}
				setRemainingSecondsMessage();
				elapsedSeconds++;
			}
		});
		timer.start();
	}


	private static void initializeNorthToolbar() {
		if (northTools != null) {
			gui.remove(northTools);
		}
		northTools = new JToolBar();
		northTools.setFloatable(false);
		gui.add(northTools, BorderLayout.NORTH);

		turnLabel = new JLabel();
		setTurnMessage();
		northTools.add(turnLabel);

		remainingFlagsLabel = new JLabel();
		setNumOfRemainingFlagsMessage();
		northTools.add(remainingFlagsLabel);
	}


	private static void initializeSouthToolbar() {
		if (southTools != null) {
			gui.remove(southTools);
		}
		southTools = new JToolBar();
		southTools.setFloatable(false);
		gui.add(southTools, BorderLayout.SOUTH);
		remainingSecondsLabel = new JLabel();
		if (gameParameters.getPlayerType() == PlayerType.HUMAN && gameParameters.isEnableTimeLimit()) {
			remainingSecondsLabel.setText("Elapsed seconds: 0, Remaining seconds: " + gameParameters.getGameOverSeconds());
		} else {
			remainingSecondsLabel.setText("");
		}
		southTools.add(remainingSecondsLabel);
	}


	public static void initializeMinesweeperBoardPanel() {
		if (minesweeperBoardPanel != null) {
			gui.remove(minesweeperBoardPanel);
		}
		minesweeperBoardPanel = new JPanel(new GridLayout(gameParameters.getNumOfRows(), gameParameters.getNumOfColumns()));
		minesweeperBoardPanel.setBorder(new LineBorder(Color.BLACK));
		minesweeperBoardPanel.setPreferredSize(new Dimension(WIDTH, HEIGHT - 100));
		gui.add(minesweeperBoardPanel, BorderLayout.CENTER);
	}


	public static void initializeMinesweeperBoardButtons() {
		minesweeperBoardButtons = new JButton[gameParameters.getNumOfRows()][gameParameters.getNumOfColumns()];

		// Create the Minesweeper board square buttons.
		Insets buttonMargin = new Insets(0, 0, 0, 0);
		for (int i = 0; i < gameParameters.getNumOfRows(); i++) {
			for (int j = 0; j < gameParameters.getNumOfColumns(); j++) {
				JButton button = new JButton();
				button.setMargin(buttonMargin);

				// Our squares will be 64x64 px in size, so we'll
				// "fill this in" using a transparent icon...
				ImageIcon icon = new ImageIcon(new BufferedImage(
						gameParameters.getSquarePixelSize(), gameParameters.getSquarePixelSize(), BufferedImage.TYPE_INT_ARGB));
				button.setIcon(icon);

				button.setBackground(GuiConstants.UNPROBED_SQUARE_COLOR);

				// button.setBorderPainted(false);
				button.setFocusPainted(false);
				button.setFocusable(false);
				// button.setRolloverEnabled(true);
				// button.setOpaque(false);

				button.setBorder(BorderFactory.createRaisedBevelBorder());
				// button.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED));
				// button.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED));
				// button.setBorder(BorderFactory.createEtchedBorder(Color.LIGHT_GRAY, Color.YELLOW));
				// button.setBorder(BorderFactory.createLineBorder(GuiConstants.SQUARE_BORDER_COLOR));
				// button.setBorder(BorderFactory.createLineBorder(GuiConstants.SQUARE_BORDER_COLOR, 4));
				// button.setBorder(BorderFactory.createDashedBorder(null));

				int row = i;
				int column = j;

				button.addActionListener(e -> {
					if (buttonsEnabled) {
						probeSquare(row, column);
					}
				});

				button.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						if (buttonsEnabled) {
							rightClick(row, column, e);
						}
					}
				});

				minesweeperBoardButtons[i][j] = button;
			}
		}

		buttonsEnabled = true;

		for (int i = 0; i < gameParameters.getNumOfRows(); i++) {
			for (int j = 0; j < gameParameters.getNumOfColumns(); j++) {
				minesweeperBoardPanel.add(minesweeperBoardButtons[i][j]);
			}
		}

	}


	protected static void rightClick(int row, int column, MouseEvent e) {
		if (SwingUtilities.isRightMouseButton(e) && e.getClickCount() == 1) {
			if (minesweeperBoard.getGameBoard()[row][column].getSquareType() == SquareType.UNPROBED) {
				placeFlag(row, column);
			} else if (minesweeperBoard.getGameBoard()[row][column].getSquareType() == SquareType.FLAGGED) {
				placeQuestionMark(row, column);
			} else if (minesweeperBoard.getGameBoard()[row][column].getSquareType() == SquareType.QUESTION_MARK) {
				clearSquare(row, column);
			}
		}
	}


	public static void startNewGame() {
		System.out.println("Starting new game!");

		gameParameters = new GameParameters(newGameParameters);

		if (gameParameters.getNumOfColumns() > gameParameters.getNumOfRows()) {
			WIDTH = GuiConstants.WIDE_WIDTH;
		} else {
			WIDTH = GuiConstants.DEFAULT_WIDTH;
		}
		frame.setSize(new Dimension(WIDTH, HEIGHT));
		frame.setLocation((int) (GuiConstants.SCREEN_SIZE.getWidth() - frame.getWidth()) / 2, 5);

		if (undoItem != null) {
			undoItem.setEnabled(false);
		}
		if (redoItem != null) {
			redoItem.setEnabled(false);
		}

		configureGuiStyle();

		/* This is not necessarily needed! */
		minesweeperBoardPanel.removeAll();

		initializeGUI();

		//* IMPORTANT: MUST USE THIS! */
		frame.revalidate();

		restoreDefaultValues();

		initializeAI();

		System.out.println();
		System.out.println("Initial Minesweeper game board!\n");
		System.out.println(minesweeperBoard);

		if (gameParameters.getPlayerType() != PlayerType.HUMAN) {
			playAsAi();
		}
	}


	public static void playAsAi() {
		elapsedSeconds = 0;
		if (timer != null) {
			timer.stop();
		}

		// This is our Knowledge Base (KB).
		CNFClause KB = new CNFClause();

		buttonsEnabled = false;

		while (!minesweeperBoard.isTerminalState()) {
			// This is just a safeguard to avoid an endless loop.
			//&& minesweeperBoard.getSquaresOfGivenSquareType(SquareType.UNPROBED).size() != 0) {
			aiMove(KB);

			frame.paint(frame.getGraphics());
			frame.revalidate();

			try {
				Thread.sleep(Constants.AI_MOVE_MILLISECONDS);
			} catch (InterruptedException ex) {
				ex.printStackTrace();
			}
		}
	}


	// Restores all the default values.
	public static void restoreDefaultValues() {
		isGameOver = false;

		minesweeperBoard = new MinesweeperBoard(
				gameParameters.getNumOfRows(),
				gameParameters.getNumOfColumns(),
				gameParameters.getNumOfMines()
		);

		previousMinesweeperBoards.clear();
		redoMinesweeperBoards.clear();

		if (undoItem != null) {
			undoItem.setEnabled(false);
		}
		if (redoItem != null) {
			redoItem.setEnabled(false);
		}
		if (saveCheckpointItem != null) {
			saveCheckpointItem.setEnabled(true);
		}

		setNumOfRemainingFlagsMessage();
		setTurnMessage();

		elapsedSeconds = 0;
		if (timer == null) {
			initializeTimer();
		} else {
			timer.restart();
		}
		setRemainingSecondsMessage();
	}


	public static void gameOver(String message, String title) {
		isGameOver = true;
		if (timer != null) {
			timer.stop();
		}

		int dialogResult = JOptionPane.showConfirmDialog(gui, message, title, JOptionPane.YES_NO_OPTION);
		// System.out.println("dialogResult:" + dialogResult);

		if (dialogResult == JOptionPane.YES_OPTION) {
			startNewGame();
		} else {
			if (undoItem != null) {
				undoItem.setEnabled(true);
			}
			if (redoItem != null) {
				redoItem.setEnabled(false);
			}
			if (saveCheckpointItem != null) {
				saveCheckpointItem.setEnabled(false);
			}
			buttonsEnabled = false;
		}
	}


	// Gets called after the human player makes a move.
	// It makes a random or logical AI move, depending on the Knowledge Base.
	public static void aiMove(CNFClause KB) {
		Square squareToProbeOrFlag = new Square();
		// If there are mines left on the board and it's not the first turn, run the CNF AI algorithm.
		if (minesweeperBoard.getTurn() > 1) {
			squareToProbeOrFlag = ai.getSquareToProbeOrFlag(minesweeperBoard, KB);
		}

		int row = -1, column = -1;
		if (squareToProbeOrFlag.getSquareType() != SquareType.NULL) {
			row = squareToProbeOrFlag.getRow();
			column = squareToProbeOrFlag.getColumn();
		}

		if (squareToProbeOrFlag.getSquareType() == SquareType.NULL) {
			List<Square> unprobedSquaresWithLowestMineProbs = minesweeperBoard.getUnprobedSquaresWithLowestMineProbs();

			Random r = new Random();
			int randomNumber = r.nextInt(unprobedSquaresWithLowestMineProbs.size());

			Square squareToProbe = unprobedSquaresWithLowestMineProbs.get(randomNumber);
			row = squareToProbe.getRow();
			column = squareToProbe.getColumn();

			System.out.println("Probing a random square, row: " + row + ", column: " + column);
			System.out.println("mine probability: " + minesweeperBoard.getMineProbabilities()[row][column]);
			probeSquare(squareToProbe.getRow(), squareToProbe.getColumn());
		} else if (squareToProbeOrFlag.getSquareType() == SquareType.PROBED) {
			System.out.println("Probing a safe square, row: " + row + ", column: " + column);
			probeSquare(row, column);
		} else if (squareToProbeOrFlag.getSquareType() == SquareType.FLAGGED) {
			System.out.println("Flagging a square, row: " + row + ", column: " + column);
			placeFlag(row, column);
		}

		minesweeperBoard.updateMineProbabilities();

		ai.constructKnowledgeBase(minesweeperBoard, KB);

		// Print the Knowledge Base (KB).
        /*
        System.out.println("KB.getSubClauses().size(): " + KB.getSubClauses().size());
    	for (int i = 0; i < KB.getSubClauses().size(); i++) {
    		KB.getSubClauses().get(i).print();
        }
        */

	}

	// It probes and displays the square with the given coordinates, on the Minesweeper board.
	public static void probeSquare(int row, int column) {
		if (minesweeperBoard.getGameBoard()[row][column].getSquareType() != SquareType.UNPROBED) {
			return;
		}

		// For debugging
		// System.out.println("row: " + row + ", column: " + column);

		if (gameParameters.isEnableSounds() && gameParameters.getPlayerType() == PlayerType.HUMAN) {
			SoundUtils.playSound("click.wav");
		}

		previousMinesweeperBoards.push(new MinesweeperBoard(minesweeperBoard));
		undoItem.setEnabled(true);

		Move move = new Move(row, column, SquareType.PROBED);
		minesweeperBoard.makeMove(move);

		redoMinesweeperBoards.clear();
		redoItem.setEnabled(false);

		setTurnMessage();

		JButton button = minesweeperBoardButtons[row][column];

		button.setBackground(GuiConstants.PROBED_SQUARE_COLOR);

		if (minesweeperBoard.getGameBoard()[row][column].getSquareContent() == SquareContent.OPEN) {
			minesweeperBoard.probeOpenNeighborSquares(row, column);
			drawProbedSquares();
		} else if (minesweeperBoard.getGameBoard()[row][column].getSquareContent() == SquareContent.NUMBER) {
			String imagePath = getNumberImagePath(minesweeperBoard.getGameBoard()[row][column].getValue());
			drawImageOnButton(button, imagePath);
		} else if (minesweeperBoard.getGameBoard()[row][column].getSquareContent() == SquareContent.MINE) {
			minesweeperBoard.setLandedOnMine(true);
			drawImageOnButton(button, GuiConstants.MINE_IMG_PATH);

			if (gameParameters.getPlayerType() != PlayerType.HUMAN) {
				frame.paint(frame.getGraphics());
			}

			probeAllSquares();
			if (gameParameters.getPlayerType() == PlayerType.HUMAN) {
				gameOver(HUMAN_LANDED_ON_MINE_MESSAGE, "Game Over");
			} else {
				gameOver(AI_LANDED_ON_MINE_MESSAGE, "Game Over");
			}
		}

		if (!isGameOver) {  // This if-expression fixes a bug!
			System.out.println("Turn: " + minesweeperBoard.getTurn() + ", Remaining flags: " + minesweeperBoard.getNumOfRemainingFlags());
			System.out.println(minesweeperBoard);

			minesweeperBoard.checkForWin();
			if (minesweeperBoard.isWin()) {
				if (gameParameters.getPlayerType() == PlayerType.HUMAN) {
					gameOver(HUMAN_WINS_MESSAGE, "You Win");
				} else {
					gameOver(AI_WINS_MESSAGE, "AI Wins");
				}
			}
		}

	}


	// Places a flag on the square.
	public static void placeFlag(int row, int column) {
		if (minesweeperBoard.getGameBoard()[row][column].getSquareType() != SquareType.UNPROBED) {
			return;
		}

		// For debugging
		// System.out.println("row: " + row + ", column: " + column);

		if (gameParameters.isEnableSounds() && gameParameters.getPlayerType() == PlayerType.HUMAN) {
			SoundUtils.playSound("click.wav");
		}

		previousMinesweeperBoards.push(new MinesweeperBoard(minesweeperBoard));
		undoItem.setEnabled(true);

		JButton button = minesweeperBoardButtons[row][column];

		button.setBackground(GuiConstants.UNPROBED_SQUARE_COLOR);

		drawImageOnButton(button, GuiConstants.FLAG_IMG_PATH);

		Move move = new Move(row, column, SquareType.FLAGGED);
		minesweeperBoard.makeMove(move);

		redoMinesweeperBoards.clear();
		redoItem.setEnabled(false);

		setNumOfRemainingFlagsMessage();
		setTurnMessage();

		minesweeperBoard.checkForWin();
		if (minesweeperBoard.isWin()) {
			if (gameParameters.getPlayerType() == PlayerType.HUMAN) {
				gameOver(HUMAN_WINS_MESSAGE, "You Win");
			} else {
				gameOver(AI_WINS_MESSAGE, "AI Wins");
			}
		}

		System.out.println("Turn: " + minesweeperBoard.getTurn() + ", Remaining flags: " + minesweeperBoard.getNumOfRemainingFlags());
		System.out.println(minesweeperBoard);
	}


	// Places a question mark on the square.
	public static void placeQuestionMark(int row, int column) {
		if (minesweeperBoard.getGameBoard()[row][column].getSquareType() != SquareType.FLAGGED) {
			return;
		}

		// For debugging
		// System.out.println("row: " + row + ", column: " + column);

		if (gameParameters.isEnableSounds() && gameParameters.getPlayerType() == PlayerType.HUMAN) {
			SoundUtils.playSound("click.wav");
		}

		previousMinesweeperBoards.push(new MinesweeperBoard(minesweeperBoard));
		undoItem.setEnabled(true);

		JButton button = minesweeperBoardButtons[row][column];

		button.setBackground(GuiConstants.UNPROBED_SQUARE_COLOR);


		drawImageOnButton(button, GuiConstants.QUESTION_MARK_IMG_PATH);

		Move move = new Move(row, column, SquareType.QUESTION_MARK);
		minesweeperBoard.makeMove(move);

		redoMinesweeperBoards.clear();
		redoItem.setEnabled(false);

		setNumOfRemainingFlagsMessage();
		setTurnMessage();

		System.out.println("Turn: " + minesweeperBoard.getTurn() + ", Remaining flags: " + minesweeperBoard.getNumOfRemainingFlags());
		System.out.println(minesweeperBoard);
	}


	// Makes the square UNPROBED.
	public static void clearSquare(int row, int column) {
		if (minesweeperBoard.getGameBoard()[row][column].getSquareType() != SquareType.QUESTION_MARK) {
			return;
		}

		// For debugging
		// System.out.println("row: " + row + ", column: " + column);

		if (gameParameters.isEnableSounds() && gameParameters.getPlayerType() == PlayerType.HUMAN) {
			SoundUtils.playSound("click.wav");
		}

		previousMinesweeperBoards.push(new MinesweeperBoard(minesweeperBoard));
		undoItem.setEnabled(true);

		JButton button = minesweeperBoardButtons[row][column];

		button.setBackground(GuiConstants.UNPROBED_SQUARE_COLOR);

		ImageIcon icon = new ImageIcon(new BufferedImage(
				gameParameters.getSquarePixelSize(), gameParameters.getSquarePixelSize(), BufferedImage.TYPE_INT_ARGB));
		button.setIcon(icon);

		Move move = new Move(row, column, SquareType.UNPROBED);
		minesweeperBoard.makeMove(move);

		redoMinesweeperBoards.clear();
		redoItem.setEnabled(false);

		setTurnMessage();

		System.out.println("Turn: " + minesweeperBoard.getTurn() + ", Remaining flags: " + minesweeperBoard.getNumOfRemainingFlags());
		System.out.println(minesweeperBoard);
	}


	private static String getNumberImagePath(int value) {
		String imagePath = null;
		switch (value) {
			case 1:
				imagePath = GuiConstants.ONE_IMG_PATH;
				break;
			case 2:
				imagePath = GuiConstants.TWO_IMG_PATH;
				break;
			case 3:
				imagePath = GuiConstants.THREE_IMG_PATH;
				break;
			case 4:
				imagePath = GuiConstants.FOUR_IMG_PATH;
				break;
			case 5:
				imagePath = GuiConstants.FIVE_IMG_PATH;
				break;
			case 6:
				imagePath = GuiConstants.SIX_IMG_PATH;
				break;
			case 7:
				imagePath = GuiConstants.SEVEN_IMG_PATH;
				break;
			case 8:
				imagePath = GuiConstants.EIGHT_IMG_PATH;
				break;
			default:
				break;
		}

		return imagePath;
	}


	private static void drawProbedSquares() {
		for (int i = 0; i < gameParameters.getNumOfRows(); i++) {
			for (int j = 0; j < gameParameters.getNumOfColumns(); j++) {
				JButton button = minesweeperBoardButtons[i][j];

				if (minesweeperBoard.getGameBoard()[i][j].getSquareType() == SquareType.PROBED) {
					button.setBackground(GuiConstants.PROBED_SQUARE_COLOR);

					if (minesweeperBoard.getGameBoard()[i][j].getSquareContent() == SquareContent.NUMBER) {
						String imagePath = getNumberImagePath(minesweeperBoard.getGameBoard()[i][j].getValue());
						drawImageOnButton(button, imagePath);
					}
				}
			}
		}
	}


	private static void redrawSquares() {
		for (int i = 0; i < gameParameters.getNumOfRows(); i++) {
			for (int j = 0; j < gameParameters.getNumOfColumns(); j++) {
				JButton button = minesweeperBoardButtons[i][j];

				if (minesweeperBoard.getGameBoard()[i][j].getSquareType() == SquareType.PROBED) {
					button.setBackground(GuiConstants.PROBED_SQUARE_COLOR);

					if (minesweeperBoard.getGameBoard()[i][j].getSquareContent() == SquareContent.MINE) {
						drawImageOnButton(button, GuiConstants.MINE_IMG_PATH);
					} else if (minesweeperBoard.getGameBoard()[i][j].getSquareContent() == SquareContent.NUMBER) {
						String imagePath = getNumberImagePath(minesweeperBoard.getGameBoard()[i][j].getValue());
						drawImageOnButton(button, imagePath);
					}

				} else {
					button.setBackground(GuiConstants.UNPROBED_SQUARE_COLOR);

					if (minesweeperBoard.getGameBoard()[i][j].getSquareType() == SquareType.UNPROBED) {
						ImageIcon icon = new ImageIcon(new BufferedImage(
								gameParameters.getSquarePixelSize(), gameParameters.getSquarePixelSize(), BufferedImage.TYPE_INT_ARGB));
						button.setIcon(icon);
					} else if (minesweeperBoard.getGameBoard()[i][j].getSquareType() == SquareType.FLAGGED) {
						drawImageOnButton(button, GuiConstants.FLAG_IMG_PATH);
					} else if (minesweeperBoard.getGameBoard()[i][j].getSquareType() == SquareType.QUESTION_MARK) {
						drawImageOnButton(button, GuiConstants.QUESTION_MARK_IMG_PATH);
					}
				}
			}
		}
	}


	private static void drawImageOnButton(JButton button, String imagePath) {
		try {
			BufferedImage img = ImageIO.read(ResourceLoader.load(imagePath));
			ImageIcon icon = getScaledImage(img);
			button.setIcon(icon);
		} catch (IOException ex) {
			ex.printStackTrace();
		}
	}


	private static void probeAllSquares() {
		for (int i = 0; i < gameParameters.getNumOfRows(); i++) {
			for (int j = 0; j < gameParameters.getNumOfColumns(); j++) {
				JButton button = minesweeperBoardButtons[i][j];

				if (minesweeperBoard.getGameBoard()[i][j].getSquareType() != SquareType.PROBED
						|| minesweeperBoard.getGameBoard()[i][j].getSquareContent() == SquareContent.MINE) {

					minesweeperBoard.getGameBoard()[i][j].setSquareType(SquareType.PROBED);
					button.setBackground(GuiConstants.PROBED_SQUARE_COLOR);

					if (minesweeperBoard.getGameBoard()[i][j].getSquareContent() == SquareContent.NUMBER) {
						String imagePath = getNumberImagePath(minesweeperBoard.getGameBoard()[i][j].getValue());
						drawImageOnButton(button, imagePath);
					} else if (minesweeperBoard.getGameBoard()[i][j].getSquareContent() == SquareContent.MINE) {
						drawImageOnButton(button, GuiConstants.MINE_IMG_PATH);
					}

					// Draw every probed square, immediately when it's probed,
					// instead of waiting for all the squares to be probed and then draw the board.
					/*
					if (gameParameters.getPlayerType() != PlayerType.HUMAN) {
						frame.paint(frame.getGraphics());
					}
					*/

				}

			}
		}
	}


	private static ImageIcon getScaledImage(BufferedImage img) {
		double width = img.getWidth();
		double height = img.getHeight();

		Image dImg = img.getScaledInstance(
				(int) (width / (height / gameParameters.getSquarePixelSize())), gameParameters.getSquarePixelSize(), Image.SCALE_SMOOTH);

		return new ImageIcon(dImg);
	}

	public static void main(String[] args) {
		@SuppressWarnings("unused")
		GUI gui = new GUI(TITLE);

		System.out.println("Minesweeper game board\n");
		System.out.println(minesweeperBoard);
	}

}
