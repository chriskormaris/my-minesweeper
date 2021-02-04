package minesweeper_gui;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Stack;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JToolBar;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.border.LineBorder;

import ai.CNFClause;
import ai.CNFSubClause;
import ai.Literal;
import enumerations.CellContent;
import enumerations.CellType;
import enumerations.GuiStyle;
import enumerations.PlayerType;
import minesweeper.Cell;
import minesweeper.MineSweeperBoard;
import minesweeper.Move;
import utilities.Constants;
import utilities.GameParameters;
import utilities.ResourceLoader;
import utilities.Utilities;


public class MineSweeperGUI {
	
	public static GameParameters gameParameters = new GameParameters();
	public static GameParameters newGameParameters = new GameParameters(gameParameters);
	
	private final static String TITLE = "My MineSweeper Game";
		
	private static int HEIGHT = Constants.DEFAULT_HEIGHT;
	private static int WIDTH = Constants.DEFAULT_WIDTH;
	
	public static JFrame frame = new JFrame(TITLE);
	public static JPanel gui = new JPanel();
	
	public static JPanel mineSweeperBoardPanel;
	
	public static JToolBar northTools = new JToolBar();
	public static JToolBar southTools = new JToolBar();
	
	public static JLabel remainingFlagsLabel;
	public static JLabel remainingSecondsLabel;
	public static JLabel turnLabel;

	// The position (0, 0) of the gameBoardSquares,
	// corresponds to the position (numOfRows-1, 0) of the MineSweeper's gameBoard. 
	public static JButton[][] mineSweeperBoardSquares;
	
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
	
	// The position (0, 0) of the "mineSweeperBoard.getGameBoard()" is the lower left button 
	// of the JButton array "mineSweeperBoardSquares".
	// The position (numOfRows-1, 0) of the "mineSweeperBoard.getGameBoard()" is the upper left button 
	// of the JButton array "mineSweeperBoardSquares".
	public static MineSweeperBoard mineSweeperBoard = new MineSweeperBoard();
	
	// These stacks of "MineSweeperBoard" objects are used to handle the "undo" and "redo" functionality.
	public static Stack<MineSweeperBoard> previousMineSweeperBoards = new Stack<MineSweeperBoard>();
	public static Stack<MineSweeperBoard> redoMineSweeperBoards = new Stack<MineSweeperBoard>();
	
	public static boolean buttonsEnabled = true;
	
	public static MineSweeperBoard savedGameBoard;
	
	public static Timer timer;
	public static int elapsedSeconds;
	
	
	public static final String humanLandedOnMineMessage = "You lose! You landed on a mine! Start a new game?";
	public static final String aiLandedOnMineMessage = "AI loses! It landed on a mine! Start a new game?";
	public static final String outOfTimeMessage = "You lose! You are out of time! Start a new game?";
	public static final String humanWinsMessage = "You win! You have flagged all the correct mines! Start a new game?";
	public static final String aiWinsMessage = "AI wins! All the correct mines have been flagged! Start a new game?";
	
	
	public MineSweeperGUI(String title) {
				
		// Change JDialog style.
		// JDialog.setDefaultLookAndFeelDecorated(true);
		
		configureGuiStyle();
		
		// Set up the main GUI.
		// gui.setBorder(new EmptyBorder(0, 0, 0, 0));
		gui.setLayout(new BoxLayout(gui, BoxLayout.Y_AXIS));
		
		initializeGui();
		
		if (gameParameters.playerType == PlayerType.HUMAN && gameParameters.gameOverSeconds != 0) {
			initializeTimer();
		} else {
			if (timer != null) {
				elapsedSeconds = 0;
				timer.stop();
			}
		}
		
		frame.add(getGui());
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setLocationByPlatform(true);
		
		// ensures the frame is the minimum size it needs to be
		// in order display the components within it
		frame.pack();

		frame.setSize(new Dimension(WIDTH, HEIGHT));
		
		// ensures the minimum size is enforced.
		frame.setMinimumSize(frame.getSize());
		
		frame.setLocation((int) (Constants.SCREEN_SIZE.getWidth() - frame.getWidth()) / 2, 5);
		
		frame.setResizable(false);
		// frame.setFocusable(true);
		
		BufferedImage icon = null;
		try {
			icon = ImageIO.read(ResourceLoader.load(Constants.ICON_PATH));
			frame.setIconImage(icon);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		
		// ALTERNATIVELY, use an empty transparent icon as an image
		// BufferedImage icon = new BufferedImage(
		//		gameParameters.cellSize, gameParameters.cellSize, BufferedImage.TYPE_INT_ARGB);
		
		frame.setIconImage(icon);
		
		menuBar = new JMenuBar();
		
		fileMenu = new JMenu("File");
		newGameItem = new JMenuItem("New Game");
		undoItem = new JMenuItem("Undo");
		redoItem = new JMenuItem("Redo");
		exportToGifItem = new JMenuItem("Export to .gif");
		settingsItem = new JMenuItem("Preferences");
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
		
		newGameItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				startNewGame();
			}
		});
		
		undoItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				undoLastMove();
				saveCheckpointItem.setEnabled(true);
			}
		});
		
		redoItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				redoNextMove();
			}
		});
		
		exportToGifItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				exportToGif();
			}
		});
		
		settingsItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SettingsWindow settings = new SettingsWindow();
				settings.setVisible(true);
			}
		});
		
		saveCheckpointItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!mineSweeperBoard.isTerminalState()) {
					System.out.println("Game saved!");
					savedGameBoard = new MineSweeperBoard(mineSweeperBoard);
					loadCheckpointItem.setEnabled(true);
				}
			}
		});
		
		loadCheckpointItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {				
				if (savedGameBoard != null) {
					System.out.println("Game loaded!");
					mineSweeperBoard = savedGameBoard;
					System.out.println();
					System.out.println(mineSweeperBoard);
					redrawCells();
					
					// if (!buttonsEnabled) {
						// disableMineSweeperBoardSquares();
						enableMineSweeperBoardSquares();
					// }
					
					setNumOfRemainingFlagsMessage();
					setTurnMessage();
					
					elapsedSeconds = 0;
					timer.restart();
				}
			}

		});

		exitItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		
		howToPlayItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null,
						"Play the traditional MineSweeper game, on a 10x10, or 16x30 dimension board (or with other dimensions of your choice).\n"
						+ "You goal is to flag only the mine cells and probe all other cells, without making a mistake or running out of time!",
						"How to Play", JOptionPane.INFORMATION_MESSAGE);
			}
		});
		
		aiItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null,
						"I've implemented an AI algorithm that uses Propositional Logic with subclauses in CNF, to win the game.\n"
						+ "There are two options for the AI:\n"
						+ "1) A fast AI approach with slightly lower win probability.\n"
						+ "It just searches the Knowldegde Base (KB) for subclauses with a single literal, for all the cells of the board.\n"
						+ "2) A slow and safer AI approach with a bigger win probability.\n"
						+ "The difference is that is applies PL resolution on all the cells of the board.\n"
						+ "The PL resolution algorithm is slow, thus the AI takes longer to make a move.",
						"Artificial Intelligence", JOptionPane.INFORMATION_MESSAGE);
			}
		});
		
		aboutItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String message = "A traditional minesweeper game.\n"
						+ "© Created by: Christos Kormaris, Athens 2021\n"
						+ "Version " + Constants.VERSION;
				
				BufferedImage img = null;
				try {
					img = ImageIO.read(ResourceLoader.load(Constants.ICON_PATH));
				} catch (IOException e1) {
					e1.printStackTrace();
				}
				
				// ALTERNATIVELY, use an empty transparent icon as an image
				// BufferedImage img = new BufferedImage(
				//		gameParameters.cellSize, gameParameters.cellSize, BufferedImage.TYPE_INT_ARGB);
				
				Image dimg = img.getScaledInstance(
						gameParameters.cellSize, gameParameters.cellSize, Image.SCALE_SMOOTH);
				ImageIcon icon = new ImageIcon(dimg);
				
				JOptionPane.showMessageDialog(frame, message, "About", JOptionPane.PLAIN_MESSAGE, icon);
			}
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
	}
	
	
	public static void configureGuiStyle() {
		try {
			// UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			if (gameParameters.guiStyle == GuiStyle.CROSS_PLATFORM_STYLE) {
				// Option 1
				UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
			} else if (gameParameters.guiStyle == GuiStyle.NIMBUS_STYLE) {
				// Option 2
			    for (LookAndFeelInfo info: UIManager.getInstalledLookAndFeels()) {
			        if ("Nimbus".equals(info.getName())) {
			            UIManager.setLookAndFeel(info.getClassName());
			            break;
			        }
			    }
			}
		} catch (Exception e1) {
			try {
				UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
			} catch (Exception e2) {
				e2.printStackTrace();	
			}
		}
	}
	
	
	private static void setNumOfRemainingFlagsMessage() {
		remainingFlagsLabel.setText("Remaining flags: " + mineSweeperBoard.getNumOfRemainingFlags());
	}

	
	private static void setRemainingSecondsMessage() {
		if (gameParameters.playerType == PlayerType.HUMAN && gameParameters.gameOverSeconds != 0) {
			int remainingSeconds = gameParameters.gameOverSeconds - elapsedSeconds;
			remainingSecondsLabel.setText("Elapsed seconds: " + elapsedSeconds + ", Remaining seconds: " + remainingSeconds);
		} else {
			remainingSecondsLabel.setText("");
		}
	}
	
	private static void setTurnMessage() {
		turnLabel.setText(", Turn: " + mineSweeperBoard.getTurn());
	}
	
	
	private static void undoLastMove() {
		if (!previousMineSweeperBoards.isEmpty()) {
			System.out.println("Undo is pressed!");
			
			redoMineSweeperBoards.push(new MineSweeperBoard(mineSweeperBoard));

			mineSweeperBoard = previousMineSweeperBoards.pop();
						
			// This is true if any terminal state has occurred.
			// The terminal states are: "land on mine", "out of time" and "win".
			// if (!buttonsEnabled) {
				enableMineSweeperBoardSquaresLeftClick();
			// }
			
			redrawCells();
			
			System.out.println();
			System.out.println(mineSweeperBoard);
			
			setNumOfRemainingFlagsMessage();
			setTurnMessage();
			
			if (gameParameters.playerType == PlayerType.HUMAN) {
				elapsedSeconds = 0;
				timer.restart();
			}

			if (previousMineSweeperBoards.isEmpty()) {
				undoItem.setEnabled(false);
			}
			
			if (redoItem != null)
				redoItem.setEnabled(true);
		}
	}
	
	
	// NOTE: We are not able to perform a redo,
	// if we are in a terminal state, because the game has ended.
	private static void redoNextMove() {
		if (!redoMineSweeperBoards.isEmpty()) {
			System.out.println("Redo is pressed!");
			
			previousMineSweeperBoards.push(new MineSweeperBoard(mineSweeperBoard));
			
			mineSweeperBoard = redoMineSweeperBoards.pop();
			
			if (redoMineSweeperBoards.isEmpty()) {
				redoItem.setEnabled(false);
			}
			
			redrawCells();

			if (mineSweeperBoard.hasLandedOnMine()) {
				gameOver("You lose! You are out of time! Start a new game?", "Time Is Up");
			} else if (mineSweeperBoard.isWin()) {
				gameOver("You win! You have flagged all the correct mines! Start a new game?", "You Win");
			}
			
			System.out.println();
			System.out.println(mineSweeperBoard);
			
			setNumOfRemainingFlagsMessage();
			setTurnMessage();
			
			if (gameParameters.playerType == PlayerType.HUMAN) {
				elapsedSeconds = 0;
				timer.restart();
			}
			
			if (undoItem != null)
				undoItem.setEnabled(true);
		}
	}
	
	
	public static void exportToGif() {
		String gifName = JOptionPane.showInputDialog("Please type the exported \".gif\" file name:", "minesweeper.gif");
		
		BufferedImage bi = new BufferedImage(gui.getSize().width, gui.getSize().height, BufferedImage.TYPE_INT_ARGB); 
		Graphics g = bi.createGraphics();
		gui.paint(g);
		g.dispose();
		try {
			ImageIO.write(bi, "gif", new File(gifName));
			System.out.println("Exported .gif file!");
		} catch (Exception e) {
			
		}
	}
	
	
	public static void initializeGui() {		
		initializeNorthToolbar();
		initializeMineSweeperBoardPanel();
		initializeMineSweeperBoardSquareButtons();
		initializeSouthToolbar();
	}
	
	
	private static void initializeTimer() {
		timer = new Timer(1000, new ActionListener(){
		    public void actionPerformed(ActionEvent e) {
		    	if (!mineSweeperBoard.isTerminalState()) {
			    	if (gameParameters.gameOverSeconds - elapsedSeconds == 0 && gameParameters.gameOverSeconds > 0) {
			        	mineSweeperBoard.setTimeUp(true);
			        	gameOver(outOfTimeMessage, "Out of Time");
			        }
			        setRemainingSecondsMessage();
			        elapsedSeconds++;
		    	}
		    }
		});
		timer.start();
	}


	private static void initializeNorthToolbar() {
		if (northTools != null)
			gui.remove(northTools);
		northTools = new JToolBar();
		northTools.setFloatable(false);
		gui.add(northTools, BorderLayout.NORTH);
		
		remainingFlagsLabel = new JLabel();
		setNumOfRemainingFlagsMessage();
		northTools.add(remainingFlagsLabel);
		
		turnLabel = new JLabel();
		setTurnMessage();
		northTools.add(turnLabel);
	}

	
	private static void initializeSouthToolbar() {
		if (southTools != null)
			gui.remove(southTools);
		southTools = new JToolBar();
		southTools.setFloatable(false);
		gui.add(southTools, BorderLayout.SOUTH);
		remainingSecondsLabel = new JLabel();
		if (gameParameters.playerType == PlayerType.HUMAN && gameParameters.gameOverSeconds != 0) {
			remainingSecondsLabel.setText("Elapsed seconds: 0, Remaining seconds: " + gameParameters.gameOverSeconds);
		} else {
			remainingSecondsLabel.setText("");
		}
		southTools.add(remainingSecondsLabel);
	}


	public static void initializeMineSweeperBoardPanel() {
		if (mineSweeperBoardPanel != null)
			gui.remove(mineSweeperBoardPanel);
		mineSweeperBoardPanel = new JPanel(new GridLayout(gameParameters.numOfRows, gameParameters.numOfColumns));
		mineSweeperBoardPanel.setBorder(new LineBorder(Color.BLACK));
		mineSweeperBoardPanel.setPreferredSize(new Dimension(WIDTH, HEIGHT - 150));
		gui.add(mineSweeperBoardPanel, BorderLayout.CENTER);
	}
	
	
	public static void initializeMineSweeperBoardSquareButtons() {

		mineSweeperBoardSquares = new JButton[gameParameters.numOfRows][gameParameters.numOfColumns];
		
		// Create the MineSweeper board square buttons.
		Insets buttonMargin = new Insets(0, 0, 0, 0);
		for (int i=0; i<gameParameters.numOfRows; i++) {
			for (int j=0; j<gameParameters.numOfColumns; j++) {
				JButton button = new JButton();
				button.setMargin(buttonMargin);
				
				// Our cells will be 64x64 px in size, so we'll
				// "fill this in" using a transparent icon...
				ImageIcon icon = new ImageIcon(new BufferedImage(
						gameParameters.cellSize, gameParameters.cellSize, BufferedImage.TYPE_INT_ARGB));
				button.setIcon(icon);
								
				button.setBackground(Constants.UNPROBED_CELL_COLOR);
				
				// button.setBorderPainted(false);
				button.setFocusPainted(false);
				// button.setRolloverEnabled(true);
				// button.setOpaque(false);
				
				button.setBorder(BorderFactory.createRaisedBevelBorder());
				// button.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED));
				// button.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED));
				// button.setBorder(BorderFactory.createEtchedBorder(Color.LIGHT_GRAY, Color.YELLOW));
				// button.setBorder(BorderFactory.createLineBorder(Constants.CELL_BORDER_COLOR));
				// button.setBorder(BorderFactory.createLineBorder(Constants.CELL_BORDER_COLOR, 4));
				// button.setBorder(BorderFactory.createDashedBorder(null));
				
				int row = gameParameters.numOfRows - 1 - i;
				int column = j;
				
				button.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						probeCell(row, column);
					}
				});
				
				button.addMouseListener(new MouseAdapter() {
			        @Override
			        public void mouseClicked(MouseEvent e) {
			             rightClick(row, column, e);
			        }
			    });
				
				mineSweeperBoardSquares[i][j] = button;
			}
		}
		
		for (int i=0; i<gameParameters.numOfRows; i++) {
			for (int j=0; j<gameParameters.numOfColumns; j++) {
				mineSweeperBoardPanel.add(mineSweeperBoardSquares[i][j]);
			}
		}
		
	}

	
	protected static void rightClick(int row, int column, MouseEvent e) {
		if (SwingUtilities.isRightMouseButton(e) && e.getClickCount() == 1) {
 			if (mineSweeperBoard.getGameBoard()[row][column].getCellType() == CellType.UNPROBED) {
 				placeFlag(row, column);
 			} else if (mineSweeperBoard.getGameBoard()[row][column].getCellType() == CellType.FLAGGED) {
 				placeQuestionMark(row, column);
 			} else if (mineSweeperBoard.getGameBoard()[row][column].getCellType() == CellType.QUESTION_MARK) {
 				clearCell(row, column);
 			}
        }
	}


	public static void startNewGame() {
		System.out.println("Starting new game!");
		
		gameParameters = new GameParameters(newGameParameters);
		
		if (gameParameters.numOfColumns > gameParameters.numOfRows) {
			WIDTH = Constants.WIDE_WIDTH;
		} else {
			WIDTH = Constants.DEFAULT_WIDTH;
		}
		frame.setSize(new Dimension(WIDTH, HEIGHT));
		frame.setLocation((int) (Constants.SCREEN_SIZE.getWidth() - frame.getWidth()) / 2, 5);
		
		if (undoItem != null)
			undoItem.setEnabled(false);
		if (redoItem != null)
			redoItem.setEnabled(false);
		
		configureGuiStyle();
		
		/* This is not necessarily needed! */
		mineSweeperBoardPanel.removeAll();
		
		initializeGui();
				
		//* IMPORTANT: MUST USE THIS! */
		frame.revalidate();
		
		if (!buttonsEnabled)
			enableMineSweeperBoardSquares();
		
		restoreDefaultValues();
				
		System.out.println();
		System.out.println("Initial MineSweeper game board!\n");
		System.out.println(mineSweeperBoard);
		
		if (gameParameters.playerType != PlayerType.HUMAN) {
			elapsedSeconds = 0;
			timer.stop();
			
			// This is our Knowledge Base (KB).
	        CNFClause KB = new CNFClause();
	        
			while (!mineSweeperBoard.isTerminalState()
					// This is just a safe guard to avoid an endless loop.
					&& mineSweeperBoard.getCellsOfGivenCellType(CellType.UNPROBED).size() != 0) {
				aiMove(KB);
				frame.paint(frame.getGraphics());			
				frame.revalidate();
				
				try {					
					Thread.sleep(Constants.AI_MOVE_MILLISECONDS);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
		
	}

	
	// Restores all the default values.
	public static void restoreDefaultValues() {
		mineSweeperBoard = new MineSweeperBoard();
		
		previousMineSweeperBoards.clear();
		redoMineSweeperBoards.clear();
				
		if (undoItem != null)
			undoItem.setEnabled(false);
		if (redoItem != null)
			redoItem.setEnabled(false);
		if (saveCheckpointItem != null)
			saveCheckpointItem.setEnabled(true);
		
		setNumOfRemainingFlagsMessage();
		setTurnMessage();
		
		elapsedSeconds = 0;
		timer.restart();
		setRemainingSecondsMessage();
	}
	
	
	public static void gameOver(String message, String title) {
		timer.stop();
		
		int dialogResult = JOptionPane.showConfirmDialog(gui, message, title, JOptionPane.YES_NO_OPTION);
		// System.out.println("dialogResult:" + dialogResult);
		
		if (undoItem != null)
			undoItem.setEnabled(true);
		if (redoItem != null)
			redoItem.setEnabled(false);
		if (saveCheckpointItem != null)
			saveCheckpointItem.setEnabled(false);
		disableMineSweeperBoardSquares();
		
		if (dialogResult == JOptionPane.YES_OPTION) {
			startNewGame();
		}
	}
	
	
	// Gets called after the human player makes a move.
	// It makes a random or logical AI move, depending on the Knowledge Base.
	public static void aiMove(CNFClause KB) {
        Cell cellToProbeOrFlag = getCellToProbeOrFlag(KB);
        
        int row = -1, column = -1;
        if (cellToProbeOrFlag != null) {
        	row = cellToProbeOrFlag.getRow();
    		column = cellToProbeOrFlag.getColumn();
        }
        
        if (cellToProbeOrFlag == null) {
        	List<Cell> unprobedCellsWithLowestMineProbs = mineSweeperBoard.getUnprobedCellsWithLowestMineProbs();
        	
        	Random r = new Random();
        	int randomNumber = r.nextInt(unprobedCellsWithLowestMineProbs.size());
        	
        	Cell cellToProbe = unprobedCellsWithLowestMineProbs.get(randomNumber);
        	row = cellToProbe.getRow();
        	column = cellToProbe.getColumn();
        	
        	System.out.println("Probing a random cell, row: " + row + ", column: " + column);
        	System.out.println("mine probability: " + mineSweeperBoard.getMineProbabilities()[row][column]);
        	probeCell(cellToProbe.getRow(), cellToProbe.getColumn());
    	} else if (cellToProbeOrFlag.getCellType() == CellType.PROBED) {
    		System.out.println("Probing a safe cell, row: " + row + ", column: " + column);
        	probeCell(row, column);
    	} else if (cellToProbeOrFlag.getCellType() == CellType.FLAGGED) {
    		System.out.println("Flagging a cell, row: " + row + ", column: " + column);
        	placeFlag(row, column);
    	}
        
        updateMineProbabilities();
        
        constructKnowldedgeBase(KB);
		
        // Print the Knowledge Base (KB).
        /*
        System.out.println("KB.getSubclauses().size(): " + KB.getSubclauses().size());
    	for (int i = 0; i < KB.getSubclauses().size(); i++) {
    		KB.getSubclauses().get(i).print();
        }
        */
        		
	}
	

	// Check for mine cells or safe cells.
	private static Cell getCellToProbeOrFlag(CNFClause KB) {
		// First, randomize the array indices.
		List<Integer> is = new ArrayList<Integer>();
        for (int i=0; i<gameParameters.numOfRows; i++) {
        	is.add(i);
        }
        Collections.shuffle(is);
        
        List<Integer> js = new ArrayList<Integer>();
        for (int j=0; j<gameParameters.numOfColumns; j++) {
        	js.add(j);
        }
        Collections.shuffle(js);
		
        // Then, iterate the array randomly.
		for (int i: is) {
			for (int j: js) {
				if (mineSweeperBoard.getGameBoard()[i][j].getCellType() == CellType.UNPROBED) {
					int number = i * gameParameters.numOfColumns + j;
					
					// A mine certainly exists on (i, j).
					Literal Xk = new Literal("X" + number, false);
					
					// A mine certainly does not exist on (i, j).
					Literal notXk = new Literal("X" + number, true);
					
					if (KB.containsLiteral(Xk)) {
						// System.out.println("Extracted literal: X" + number);
						Cell cell = new Cell(mineSweeperBoard.getGameBoard()[i][j]);
						cell.setCellType(CellType.FLAGGED);
						return cell;
					} else if (KB.containsLiteral(notXk)) {
						// System.out.println("Extracted literal: notX" + number);
						Cell cell = new Cell(mineSweeperBoard.getGameBoard()[i][j]);
						cell.setCellType(CellType.PROBED);
						return cell;
					}
				}
			}
		}
		
		
		// Iterate the array randomly again.
		if (gameParameters.playerType == PlayerType.SLOW_SAFE_AI) {
	        Collections.shuffle(is);
	        Collections.shuffle(js);
			for (int i: is) {
				for (int j: js) {
					Cell currentCell = mineSweeperBoard.getGameBoard()[i][j];
					List<Cell> probedNeighbourCells = mineSweeperBoard.getNeighbourCellsOfGivenCellType(currentCell, CellType.PROBED);
					if (currentCell.getCellType() == CellType.UNPROBED
							&& probedNeighbourCells.size() >= 1) {
						int number = i * gameParameters.numOfColumns + j;
						
						// A mine certainly exists on (i, j).
						Literal Xk = new Literal("X" + number, false);
						
						// A mine certainly does not exist on (i, j).
						Literal notXk = new Literal("X" + number, true);
						
						// We run the PL resolution algorithm to determine if the literal
						// can be inferred from our Knowledge Base.
						if (Utilities.PL_Resolution(KB, Xk)) {
							// System.out.println("Extracted literal with PL resolution: X" + number);
							Cell cell = new Cell(mineSweeperBoard.getGameBoard()[i][j]);
							cell.setCellType(CellType.FLAGGED);
							return cell;
						} else if (Utilities.PL_Resolution(KB, notXk)) {
							// System.out.println("Extracted literal with PL resolution: notX" + number);
							Cell cell = new Cell(mineSweeperBoard.getGameBoard()[i][j]);
							cell.setCellType(CellType.PROBED);
							return cell;
						}
					}
				}
			}
		}

		return null;
	}
	

	// It constructs the CNF sub clauses that are produced from the new RPOBED cells
	// and add them to the Knowledge Base (KB) CNFClause.
	// "Xk" is a literal that means that a mine certainly exists in the k-th cell.
	// "notXk" is a literal that means that the k-th cell is certainly safe.
	private static void constructKnowldedgeBase(CNFClause KB) {
		
		for (int i=0; i<gameParameters.numOfRows; i++) {
			for (int j=0; j<gameParameters.numOfColumns; j++) {
				
            	Cell currentCell = mineSweeperBoard.getGameBoard()[i][j];
            	
				List<Cell> unprobedNeighbourCells = mineSweeperBoard.getNeighbourCellsOfGivenCellType(currentCell, CellType.UNPROBED);
				List<Cell> flaggedNeighbourCells = mineSweeperBoard.getNeighbourCellsOfGivenCellType(currentCell, CellType.FLAGGED);
				
				// Check only the RPOBED cells that contain a number and that have UNRPOBED neighbour cells. 
				if (unprobedNeighbourCells.size() != 0
						&& currentCell.getCellType() == CellType.PROBED
		    			&& currentCell.getCellContent() == CellContent.NUMBER) {
						
					// System.out.println("Setting literals for i: " + i + ", j: " + j);
					
    				constructCNFSubClausesForNeighbourCells(KB, currentCell.getValue(), unprobedNeighbourCells, flaggedNeighbourCells);
				}
				
			}
			
		}
		
	}


	// Here are the cases that determine if the neighbours of a cell have a mine or not.
	private static void constructCNFSubClausesForNeighbourCells(CNFClause KB, int cellValue, List<Cell> unprobedNeighbourCells,
			List<Cell> flaggedNeighbourCells) {
		
		boolean minesExist = (unprobedNeighbourCells.size() + flaggedNeighbourCells.size() == cellValue)
								&& flaggedNeighbourCells.size() != cellValue;
		
		// Set the literals for mine cells.
		if (minesExist) {
			for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
				int row = unprobedNeighbourCell.getRow();
				int column = unprobedNeighbourCell.getColumn();
				int number = row * gameParameters.numOfColumns + column;
				String literalName = "X" + number;
				Literal Xk = new Literal(literalName, false);
				CNFSubClause subClause = new CNFSubClause();
				subClause.getLiterals().add(Xk);
				KB.getSubclauses().add(subClause);
				
				// Then, set the mine probabilities of the PROBED cell's UNRPOBED neighbour cells equal to: 1
				mineSweeperBoard.getMineProbabilities()[row][column] = 1;
			}
		} 
		// Set the literals for safe cells.
		else if (flaggedNeighbourCells.size() == cellValue) {
			for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
				int row = unprobedNeighbourCell.getRow();
				int column = unprobedNeighbourCell.getColumn();
				int number = row * gameParameters.numOfColumns + column;
				String literalName = "X" + number;
				Literal notXk = new Literal(literalName, true);
				CNFSubClause subClause = new CNFSubClause();
				subClause.getLiterals().add(notXk);
				KB.getSubclauses().add(subClause);
				
				// Then, set the mine probabilities of the PROBED cell's UNRPOBED neighbour cells equal to: 0
				mineSweeperBoard.getMineProbabilities()[row][column] = 0;
			}
		}
		// In the final case, we add in the KB a CNF subclause with all the UNPROBED neighbour cells.
		else if (gameParameters.playerType == PlayerType.SLOW_SAFE_AI) {
			CNFSubClause subClause = new CNFSubClause();
			for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
				int row = unprobedNeighbourCell.getRow();
				int column = unprobedNeighbourCell.getColumn();
				int number = row * gameParameters.numOfColumns + column;
				String literalName = "X" + number;
				Literal Xk = new Literal(literalName, false);
				subClause.getLiterals().add(Xk);
				
				// Then, set the mine probabilities of the PROBED cell's UNRPOBED neighbour cells equal to:
				// (cellValue - flaggedNeighbourCells.size()) / unprobedNeighbourCells.size()
				mineSweeperBoard.getMineProbabilities()[row][column] = (double) (cellValue - flaggedNeighbourCells.size())
						/ unprobedNeighbourCells.size();
			}
			KB.getSubclauses().add(subClause);
		}
	}
	
	
	private static void updateMineProbabilities() {
    	List<Cell> unprobedCells = mineSweeperBoard.getCellsOfGivenCellType(CellType.UNPROBED);
    	
		// Set the mine probability of all UNRPOBED cells equal to: "numOfRemainingFlags / unprobedCells.size()"
		// and the mine probability  of all FLAGGED cells equal to "1".
		for (int i=0; i<gameParameters.numOfRows; i++) {
	        for (int j=0; j<gameParameters.numOfColumns; j++) {
		    	Cell currentCell = mineSweeperBoard.getGameBoard()[i][j];
		    	if (currentCell.getCellType() == CellType.UNPROBED) {
		    		mineSweeperBoard.getMineProbabilities()[i][j] = (double) mineSweeperBoard.getNumOfRemainingFlags() 
		    				/ unprobedCells.size();
		    	} else if (currentCell.getCellType() == CellType.FLAGGED) {
		    		mineSweeperBoard.getMineProbabilities()[i][j] = 1;
		    	}
	        }
		}
		
	}
	
	
	// It probes and displays the cell with the given coordinates, on the MineSweeper board.
	public static void probeCell(int row, int column) {
		if (mineSweeperBoard.getGameBoard()[row][column].getCellType() != CellType.UNPROBED)
			return;

		// For debugging
		// System.out.println("row: " + row + ", column: " + column);
		
		if (gameParameters.enableSounds && gameParameters.playerType == PlayerType.HUMAN)
			Utilities.playSound("click.wav");
		
		previousMineSweeperBoards.push(new MineSweeperBoard(mineSweeperBoard));
		undoItem.setEnabled(true);

		Move move = new Move(row, column, CellType.PROBED);
		mineSweeperBoard.makeMove(move);
		
		setTurnMessage();
		
		JButton button = mineSweeperBoardSquares[gameParameters.numOfRows - 1 - row][column];
		
		button.setBackground(Constants.PROBED_CELL_COLOR);
		
		if (mineSweeperBoard.getGameBoard()[row][column].getCellContent() == CellContent.OPEN) {			
			mineSweeperBoard.probeOpenNeighborCells(row, column);
			drawProbedCells();
		} else if (mineSweeperBoard.getGameBoard()[row][column].getCellContent() == CellContent.NUMBER) {
			String imagePath = getNumberImagePath(mineSweeperBoard.getGameBoard()[row][column].getValue());
			drawImageOnButton(button, imagePath);
		} else if (mineSweeperBoard.getGameBoard()[row][column].getCellContent() == CellContent.MINE) {
			mineSweeperBoard.setLandedOnMine(true);
			drawImageOnButton(button, Constants.MINE_IMG_PATH);
			
			if (gameParameters.playerType != PlayerType.HUMAN) {
				frame.paint(frame.getGraphics());
			}
			
			probeAllCells();
			if (gameParameters.playerType == PlayerType.HUMAN) {
				gameOver(humanLandedOnMineMessage, "Game Over");
			} else {
				gameOver(aiLandedOnMineMessage, "Game Over");
			}
		}
		
		System.out.println("turn: " + mineSweeperBoard.getTurn());
		System.out.println(mineSweeperBoard);
		
		mineSweeperBoard.checkForWin();
		if (mineSweeperBoard.isWin()) {
			if (gameParameters.playerType == PlayerType.HUMAN) {
				gameOver(humanWinsMessage, "You Win");
			} else {
				gameOver(aiWinsMessage, "AI Wins");
			}
		}
		
	}


	// Places a flag on the cell.
	public static void placeFlag(int row, int column) {
		if (mineSweeperBoard.getGameBoard()[row][column].getCellType() == CellType.PROBED)
			return;
		
		// For debugging
		// System.out.println("row: " + row + ", column: " + column);
		
		if (gameParameters.enableSounds && gameParameters.playerType == PlayerType.HUMAN)
			Utilities.playSound("click.wav");
		
		previousMineSweeperBoards.push(new MineSweeperBoard(mineSweeperBoard));
		undoItem.setEnabled(true);
		
		JButton button = mineSweeperBoardSquares[gameParameters.numOfRows - 1 - row][column];
		
		button.setBackground(Constants.UNPROBED_CELL_COLOR);
		
		drawImageOnButton(button, Constants.FLAG_IMG_PATH);

		Move move = new Move(row, column, CellType.FLAGGED);
		mineSweeperBoard.makeMove(move);

		setNumOfRemainingFlagsMessage();
		setTurnMessage();
		
		mineSweeperBoard.checkForWin();
		if (mineSweeperBoard.isWin()) {
			if (gameParameters.playerType == PlayerType.HUMAN) {
				gameOver(humanWinsMessage, "You Win");
			} else {
				gameOver(aiWinsMessage, "AI Wins");
			}
		}
		
		System.out.println("turn: " + mineSweeperBoard.getTurn());
		System.out.println(mineSweeperBoard);

	}
	
	
	// Places a question mark on the cell.
	public static void placeQuestionMark(int row, int column) {
		if (mineSweeperBoard.getGameBoard()[row][column].getCellType() == CellType.PROBED)
			return;

		// For debugging
		// System.out.println("row: " + row + ", column: " + column);
		
		if (gameParameters.enableSounds && gameParameters.playerType == PlayerType.HUMAN)
			Utilities.playSound("click.wav");
		
		previousMineSweeperBoards.push(new MineSweeperBoard(mineSweeperBoard));
		undoItem.setEnabled(true);
		
		JButton button = mineSweeperBoardSquares[gameParameters.numOfRows - 1 - row][column];
		
		button.setBackground(Constants.UNPROBED_CELL_COLOR);
		

		drawImageOnButton(button, Constants.QUESTION_MARK_IMG_PATH);

		Move move = new Move(row, column, CellType.QUESTION_MARK);
		mineSweeperBoard.makeMove(move);

		setNumOfRemainingFlagsMessage();
		setTurnMessage();

		System.out.println("turn: " + mineSweeperBoard.getTurn());
		System.out.println(mineSweeperBoard);
		
	}
	
	
	// Makes the cell UNPROBED.
	public static void clearCell(int row, int column) {
		if (mineSweeperBoard.getGameBoard()[row][column].getCellType() == CellType.PROBED)
			return;
		
		// For debugging
		// System.out.println("row: " + row + ", column: " + column);
		
		if (gameParameters.enableSounds && gameParameters.playerType == PlayerType.HUMAN)
			Utilities.playSound("click.wav");
		
		previousMineSweeperBoards.push(new MineSweeperBoard(mineSweeperBoard));
		undoItem.setEnabled(true);
		
		JButton button = mineSweeperBoardSquares[gameParameters.numOfRows - 1 - row][column];
		
		button.setBackground(Constants.UNPROBED_CELL_COLOR);
		
		ImageIcon icon = new ImageIcon(new BufferedImage(
				gameParameters.cellSize, gameParameters.cellSize, BufferedImage.TYPE_INT_ARGB));
		button.setIcon(icon);
		
		Move move = new Move(row, column, CellType.UNPROBED);
		mineSweeperBoard.makeMove(move);
		
		setTurnMessage();

		System.out.println("turn: " + mineSweeperBoard.getTurn());
		System.out.println(mineSweeperBoard);
			
	}
	
	
	private static String getNumberImagePath(int value) {
		String imagePath = null;
		switch (value) {
			case 1:
				imagePath = Constants.ONE_IMG_PATH;
				break;
			case 2:
				imagePath = Constants.TWO_IMG_PATH;
				break;
			case 3:
				imagePath = Constants.THREE_IMG_PATH;
				break;
			case 4:
				imagePath = Constants.FOUR_IMG_PATH;
				break;
			case 5:
				imagePath = Constants.FIVE_IMG_PATH;
				break;
			case 6:
				imagePath = Constants.SIX_IMG_PATH;
				break;
			case 7:
				imagePath = Constants.SEVEN_IMG_PATH;
				break;
			case 8:
				imagePath = Constants.EIGHT_IMG_PATH;
				break;
			default:
				break;
		}
		
		return imagePath;
	}


	private static void drawProbedCells() {
		int numOfRows = gameParameters.numOfRows;
		int numOfColumns = gameParameters.numOfColumns;
		for (int i=0; i<numOfRows; i++) {
			for (int j=0; j<numOfColumns; j++) {
				JButton button = mineSweeperBoardSquares[numOfRows - 1 - i][j];
				
				if (mineSweeperBoard.getGameBoard()[i][j].getCellType() == CellType.PROBED) {
					button.setBackground(Constants.PROBED_CELL_COLOR);
				
					if (mineSweeperBoard.getGameBoard()[i][j].getCellContent() == CellContent.NUMBER) {
						String imagePath = getNumberImagePath(mineSweeperBoard.getGameBoard()[i][j].getValue());
						drawImageOnButton(button, imagePath);
					}
				}
			}
		}
	}
	
	
	private static void redrawCells() {
		int numOfRows = gameParameters.numOfRows;
		int numOfColumns = gameParameters.numOfColumns;
		for (int i=0; i<numOfRows; i++) {
			for (int j=0; j<numOfColumns; j++) {
				JButton button = mineSweeperBoardSquares[numOfRows - 1 - i][j];
				
				if (mineSweeperBoard.getGameBoard()[i][j].getCellType() == CellType.PROBED) {
					button.setBackground(Constants.PROBED_CELL_COLOR);
					
					if (mineSweeperBoard.getGameBoard()[i][j].getCellContent() == CellContent.MINE) {
						drawImageOnButton(button, Constants.MINE_IMG_PATH);
					} else if (mineSweeperBoard.getGameBoard()[i][j].getCellContent() == CellContent.NUMBER) {
						String imagePath = getNumberImagePath(mineSweeperBoard.getGameBoard()[i][j].getValue());
						drawImageOnButton(button, imagePath);
					}
					
				} else {
					button.setBackground(Constants.UNPROBED_CELL_COLOR);
					
					if (mineSweeperBoard.getGameBoard()[i][j].getCellType() == CellType.UNPROBED) {
						ImageIcon icon = new ImageIcon(new BufferedImage(
								gameParameters.cellSize, gameParameters.cellSize, BufferedImage.TYPE_INT_ARGB));
						button.setIcon(icon);
					} else if (mineSweeperBoard.getGameBoard()[i][j].getCellType() == CellType.FLAGGED) {
						drawImageOnButton(button, Constants.FLAG_IMG_PATH);
					} else if (mineSweeperBoard.getGameBoard()[i][j].getCellType() == CellType.QUESTION_MARK) {
						drawImageOnButton(button, Constants.QUESTION_MARK_IMG_PATH);
					}
				}
			}
		}
	}

	
	private static void drawImageOnButton(JButton button, String imagePath) {
		BufferedImage img = null; 
		try {
			img = ImageIO.read(ResourceLoader.load(imagePath));
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		ImageIcon icon = getScaledImage(img);
		button.setIcon(icon);
	}


	private static void probeAllCells() {
		int numOfRows = gameParameters.numOfRows;
		int numOfColumns = gameParameters.numOfColumns;
		for (int i=0; i<numOfRows; i++) {
			for (int j=0; j<numOfColumns; j++) {
				JButton button = mineSweeperBoardSquares[numOfRows - 1 - i][j];
					
				if (mineSweeperBoard.getGameBoard()[i][j].getCellType() != CellType.PROBED
						 || mineSweeperBoard.getGameBoard()[i][j].getCellContent() == CellContent.MINE) {
					
					mineSweeperBoard.getGameBoard()[i][j].setCellType(CellType.PROBED);
					button.setBackground(Constants.PROBED_CELL_COLOR);
					
					if (mineSweeperBoard.getGameBoard()[i][j].getCellContent() == CellContent.NUMBER) {
						String imagePath = getNumberImagePath(mineSweeperBoard.getGameBoard()[i][j].getValue());
						drawImageOnButton(button, imagePath);
					} else if (mineSweeperBoard.getGameBoard()[i][j].getCellContent() == CellContent.MINE) {
						drawImageOnButton(button, Constants.MINE_IMG_PATH);
					}
					
				}
				
			}
		}
	}

	
	private static ImageIcon getScaledImage(BufferedImage img) {
		double width = img.getWidth();
		double height = img.getHeight();
		
		Image dimg = img.getScaledInstance(
				(int) (width / (height / gameParameters.cellSize)), gameParameters.cellSize, Image.SCALE_SMOOTH);
		ImageIcon icon = new ImageIcon(dimg);
		
		return icon;
	}
	
	
	public static void enableMineSweeperBoardSquaresLeftClick() {
		for (int i=0; i<gameParameters.numOfRows; i++) {
			for (int j=0; j<gameParameters.numOfColumns; j++) {
				JButton button = mineSweeperBoardSquares[i][j];
				button.setEnabled(true);

				int row = gameParameters.numOfRows - 1 - i;
				int column = j;
				
				button.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						probeCell(row, column);
					}
				});
				
				mineSweeperBoardSquares[i][j] = button;
			}
		}
		buttonsEnabled = true;
	}
	
	public static void enableMineSweeperBoardSquares() {
		for (int i=0; i<gameParameters.numOfRows; i++) {
			for (int j=0; j<gameParameters.numOfColumns; j++) {
				JButton button = mineSweeperBoardSquares[i][j];
				button.setEnabled(true);

				int row = gameParameters.numOfRows - 1 - i;
				int column = j;
				
				button.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						probeCell(row, column);
					}
				});
				
				button.addMouseListener(new MouseAdapter() {
			        @Override
			        public void mouseClicked(MouseEvent e) {
			             rightClick(row, column, e);
			        }
			    });
				
				mineSweeperBoardSquares[i][j] = button;
			}
		}
		buttonsEnabled = true;
	}
	
	
	public static void disableMineSweeperBoardSquares() {
		for (int i=0; i<gameParameters.numOfRows; i++) {
			for (int j=0; j<gameParameters.numOfColumns; j++) {
				// mineSweeperBoardSquares[i][j].setEnabled(false);
				
				for (ActionListener actionListener: mineSweeperBoardSquares[i][j].getActionListeners()) {
					mineSweeperBoardSquares[i][j].removeActionListener(actionListener);
				}
				for (MouseListener mouseListener: mineSweeperBoardSquares[i][j].getMouseListeners()) {
					mineSweeperBoardSquares[i][j].removeMouseListener(mouseListener);
				}
			}
		}
		buttonsEnabled = false;
	}
	
	
	public final JComponent getGui() {
		return gui;
	}
	
	
	public static void main(String[] args) {
		@SuppressWarnings("unused")
		MineSweeperGUI cbg = new MineSweeperGUI(TITLE);
		
		System.out.println("MineSweeper game board\n");
		System.out.println(mineSweeperBoard);
	}

}
