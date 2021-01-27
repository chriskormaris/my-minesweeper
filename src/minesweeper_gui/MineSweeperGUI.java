package minesweeper_gui;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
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
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import ai.CNFClause;
import ai.CNFSubClause;
import ai.Literal;
import enumerations.CellContent;
import enumerations.CellType;
import enumerations.GameMode;
import enumerations.GuiStyle;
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
	
	private final static Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
	
	private final static int HEIGHT = (int) SCREEN_SIZE.getHeight() - 60;
	private final static int WIDTH = HEIGHT + 40;
	
	public static JFrame frame = new JFrame(TITLE);
	public static JPanel gui = new JPanel();
	
	public static JPanel mineSweeperBoardPanel;
	
	public static JToolBar northTools = new JToolBar();
	public static String startingRemainingFlagsText = "Remaining flags: " + Constants.DEFAULT_NUM_OF_MINES;
	public static JLabel remainingFlagsLabel = new JLabel(startingRemainingFlagsText);
	
	public static JToolBar southTools = new JToolBar();
	public static String remainingSecondsText = "Remaining seconds: " + Constants.GAMEOVER_SECONDS;
	public static JLabel remainingSecondsLabel = new JLabel(remainingSecondsText);
	
	public static String zeroScoreText = "Score: 0";
	
	// The position (0, 0) of the gameBoardSquares,
	// corresponds to the position (numOfRows-1, 0) of the ChessBoard's gameBoard. 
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
	private static JMenuItem aboutItem;
	private static JMenuItem exitItem;
	
	// The position (0, 0) of the "gameBoard.getGameBoard()" is the lower left button 
	// of the JButton array "chessBoardSquares".
	// The position (numOfRows-1, 0) of the "gameBoard.getGameBoard()" is the upper left button 
	// of the JButton array "chessBoardSquares".
	public static MineSweeperBoard mineSweeperBoard = new MineSweeperBoard();
	
	// These stacks of "MineSweeperBoard" objects are used to handle the "undo" and "redo" functionality.
	public static Stack<MineSweeperBoard> previousMineSweeperBoards = new Stack<MineSweeperBoard>();
	public static Stack<MineSweeperBoard> redoMineSweeperBoards = new Stack<MineSweeperBoard>();
	
	public static boolean buttonsEnabled = true;
	
	// This variable is used for the implementation of MiniMax AI Vs MiniMax AI.
	public static boolean isGameOver;
	
	public static MineSweeperBoard savedGameBoard;
	
	// This board is used to check for a threefold repetition of a chess board position.
	// public static ChessPiece[][] halfmoveGameBoard = new ChessPiece[gameParameters.numOfRows][NUM_OF_COLUMNS];
	
	
	public MineSweeperGUI(String title) {
				
		// Change JDialog style.
		// JDialog.setDefaultLookAndFeelDecorated(true);
		
		configureGuiStyle();
		
		initializeGui();
		
		frame.add(getGui());
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setLocationByPlatform(true);
		
		// ensures the frame is the minimum size it needs to be
		// in order display the components within it
		frame.pack();

		frame.setSize(new Dimension(WIDTH, HEIGHT));
		
		// ensures the minimum size is enforced.
		frame.setMinimumSize(frame.getSize());
		
		frame.setLocation((int) (SCREEN_SIZE.getWidth() - frame.getWidth()) / 2, 5);
		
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
		//		Constants.CELL_PIXEL_SIZE, Constants.CELL_PIXEL_SIZE, BufferedImage.TYPE_INT_ARGB);
		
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
		aboutItem = new JMenuItem("About");
		exitItem = new JMenuItem("Exit");
		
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
				}
			}

		});
		
		aboutItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JLabel label = new JLabel("<html>A traditional minesweeper game implementation.<br>"
						+ "© Created by: Christos Kormaris, Athens 2021<br>"
						+ "Version " + Constants.VERSION + "</html>");
				
				BufferedImage img = null;
				try {
					img = ImageIO.read(ResourceLoader.load(Constants.ICON_PATH));
				} catch (IOException e1) {
					e1.printStackTrace();
				}
				
				// ALTERNATIVELY, use an empty transparent icon as an image
				// BufferedImage img = new BufferedImage(
				//		Constants.CELL_PIXEL_SIZE, Constants.CELL_PIXEL_SIZE, BufferedImage.TYPE_INT_ARGB);
				
				Image dimg = img.getScaledInstance(
						Constants.CELL_PIXEL_SIZE, Constants.CELL_PIXEL_SIZE, Image.SCALE_SMOOTH);
				ImageIcon icon = new ImageIcon(dimg);
				
				JOptionPane.showMessageDialog(frame, label, "About", JOptionPane.PLAIN_MESSAGE, icon);
			}
		});
		
		exitItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		
		fileMenu.add(newGameItem);
		fileMenu.add(undoItem);
		fileMenu.add(redoItem);
		fileMenu.add(exportToGifItem);
		fileMenu.add(settingsItem);
		fileMenu.add(saveCheckpointItem);
		fileMenu.add(loadCheckpointItem);
		fileMenu.add(aboutItem);
		fileMenu.add(exitItem);
		
		menuBar.add(fileMenu);
		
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
		if (mineSweeperBoard.getTurn() == 1) {
			remainingFlagsLabel.setText(startingRemainingFlagsText);
        } else {
        	remainingFlagsLabel.setText("Remaining flags: " + mineSweeperBoard.getNumOfRemainingFlags());
        }
	}
	
	
	private static void undoLastMove() {
		if (!previousMineSweeperBoards.isEmpty()) {
			System.out.println("Undo is pressed!");
			
			redoMineSweeperBoards.push(new MineSweeperBoard(mineSweeperBoard));

			mineSweeperBoard = previousMineSweeperBoards.pop();
						
			// This is true if any terminal state has occurred.
			// The terminal states are: "draw", "stalemate draw" & "checkmate"
			if (!buttonsEnabled) {
				enableMineSweeperBoardButtons();
			}
			
			redrawCells();
			
			System.out.println();
			System.out.println(mineSweeperBoard);
			
			setNumOfRemainingFlagsMessage();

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
				gameOver();
			} else if (mineSweeperBoard.isWin()) {
				win();
			}
			
			System.out.println();
			System.out.println(mineSweeperBoard);
			
			setNumOfRemainingFlagsMessage();
			
			if (undoItem != null)
				undoItem.setEnabled(true);
		}
	}
	
	
	public static void exportToGif() {
		String gifName = JOptionPane.showInputDialog("Please type the exported \".gif\" file name:", "chess_board.gif");
		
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
	
	
	public final void initializeGui() {
		
		// Set up the main GUI.
		gui.setBorder(new EmptyBorder(5, 5, 5, 5));
		gui.setLayout(new BoxLayout(gui, BoxLayout.Y_AXIS));
		
		initializeRemainingFlagsLabel();

		initializeMineSweeperBoardPanel();
		initializeMineSweeperBoardSquareButtons();
		
		initializeRemainingSecondsLabel();
	}
	
	
	private static void initializeRemainingFlagsLabel() {
		if (northTools != null)
			gui.remove(northTools);
		northTools = new JToolBar();
		northTools.setFloatable(false);
		gui.add(northTools, BorderLayout.NORTH);
		northTools.add(remainingFlagsLabel);
	}

	
	private static void initializeRemainingSecondsLabel() {
		if (southTools != null)
			gui.remove(southTools);
		southTools = new JToolBar();
		southTools.setFloatable(false);
		gui.add(southTools, BorderLayout.SOUTH);
		southTools.add(remainingSecondsLabel);
	}
	
	
	public static void initializeMineSweeperBoardPanel() {
		if (mineSweeperBoardPanel != null)
			gui.remove(mineSweeperBoardPanel);
		mineSweeperBoardPanel = new JPanel(new GridLayout(gameParameters.numOfRows, gameParameters.numOfColumns));
		mineSweeperBoardPanel.setBorder(new LineBorder(Color.BLACK));
		mineSweeperBoardPanel.setPreferredSize(new Dimension(WIDTH, HEIGHT - 100));
		gui.add(mineSweeperBoardPanel, BorderLayout.CENTER);
	}
	
	
	public static void initializeMineSweeperBoardSquareButtons() {

		mineSweeperBoardSquares = new JButton[gameParameters.numOfRows][gameParameters.numOfColumns];
		
		// Create the chess board square buttons.
		Insets buttonMargin = new Insets(0, 0, 0, 0);
		for (int i=0; i<gameParameters.numOfRows; i++) {
			for (int j=0; j<gameParameters.numOfColumns; j++) {
				JButton button = new JButton();
				button.setMargin(buttonMargin);
				
				// Our chess pieces are 64x64 px in size, so we'll
				// "fill this in" using a transparent icon...
				ImageIcon icon = new ImageIcon(new BufferedImage(
						Constants.CELL_PIXEL_SIZE, Constants.CELL_PIXEL_SIZE, BufferedImage.TYPE_INT_ARGB));
				button.setIcon(icon);
								
				button.setBackground(Constants.UNPROBED_CELL_COLOR);
				
				// button.setBorderPainted(false);
				button.setFocusPainted(false);
				// button.setRolloverEnabled(true);
				// button.setOpaque(false);
				
				button.setBorder(BorderFactory.createLineBorder(Constants.CELL_BORDER_COLOR));
				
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

	
	public static void startNewGame() {
		System.out.println("Starting new game!");
		
		gameParameters = new GameParameters(newGameParameters);
		
		if (undoItem != null)
			undoItem.setEnabled(false);
		if (redoItem != null)
			redoItem.setEnabled(false);
		
		configureGuiStyle();
		
		/* If running "ChessGUI.java", you must use this! */
		mineSweeperBoardPanel.removeAll();

		initializeRemainingFlagsLabel();
		initializeMineSweeperBoardPanel();
		initializeMineSweeperBoardSquareButtons();
		initializeRemainingSecondsLabel();
		
		//* If running "ChessGui2.java", you must use this! */
		mineSweeperBoardPanel.revalidate();
		mineSweeperBoardPanel.repaint();
		
		// if (!buttonsEnabled)
		//	enableChessBoardButtons();
		
		restoreDefaultValues();
		
		System.out.println();
		System.out.println("Initial MineSweeper game board!\n");
		System.out.println(mineSweeperBoard);
		
		if (gameParameters.gameMode == GameMode.AI) {
			// This is our Knowledge Base (KB).
	        CNFClause KB = new CNFClause();
	        
			while (!mineSweeperBoard.isTerminalState()
					&& mineSweeperBoard.getAllUnprobedCells().size() != 0) {  // TODO: Remove this!
				aiMove(KB);
				
				try {
					Thread.sleep(1000);
					// TODO: We need to redraw the GUI. The paint commands does nothing.
					/*
					frame.paint(frame.getGraphics());
					gui.paint(gui.getGraphics());
					mineSweeperBoardPanel.paint(mineSweeperBoardPanel.getGraphics());
					frame.repaint();
					gui.repaint();
					mineSweeperBoardPanel.repaint();
					*/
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
		
		isGameOver = false;

		String remainingFlagsMessage = startingRemainingFlagsText;
		remainingFlagsLabel.setText(remainingFlagsMessage);
	}
	
	
	public static void gameOver() {
		int dialogResult = JOptionPane.showConfirmDialog(gui, 
				"You lose! You landed on a mine! Start a new game?", "GameOver", JOptionPane.YES_NO_OPTION);
		// System.out.println("dialogResult:" + dialogResult);
		if (dialogResult == JOptionPane.YES_OPTION) {
			startNewGame();
		} else {
			if (undoItem != null)
				undoItem.setEnabled(true);
			if (redoItem != null)
				redoItem.setEnabled(false);
			if (saveCheckpointItem != null)
				saveCheckpointItem.setEnabled(false);
			disableMineSweeperBoardSquares();
		}
		
	}
	
	
	public static void win() {
		int dialogResult = JOptionPane.showConfirmDialog(gui, 
				"You win! You have flagged all the correct mines! Start a new game?",
				"GameOver", JOptionPane.YES_NO_OPTION);
		// System.out.println("dialogResult:" + dialogResult);
		if (dialogResult == JOptionPane.YES_OPTION) {
			startNewGame();
		} else {
			if (undoItem != null)
				undoItem.setEnabled(true);
			if (redoItem != null)
				redoItem.setEnabled(false);
			if (saveCheckpointItem != null)
				saveCheckpointItem.setEnabled(false);
			disableMineSweeperBoardSquares();
		}
		
	}
	
	
	// TODO
	// Gets called after the human player makes a move.
	// It makes a random or logical AI move, depending on the knowledge base.
	public static void aiMove(CNFClause KB) {
        Literal literalForCellToProbeOrFlag = getLiteralForCellToProbeOrFlag(KB);
        
        int row = -1, column = -1;
        if (literalForCellToProbeOrFlag != null) {
        	row = Character.getNumericValue(literalForCellToProbeOrFlag.getName().charAt(1));
        	column = Character.getNumericValue(literalForCellToProbeOrFlag.getName().charAt(2));        	
        }
        
        if (literalForCellToProbeOrFlag == null) {
        	List<Cell> unprobedCells = mineSweeperBoard.getAllUnprobedCells();
        	
        	Random r = new Random();
        	int randomNumber = r.nextInt(unprobedCells.size());
        	
        	Cell cellToProbe = unprobedCells.get(randomNumber);
        	row = cellToProbe.getRow();
        	column = cellToProbe.getColumn();
        	
        	System.out.println("Probing a random cell, row: " + row + ", column: " + column);
        	probeCell(cellToProbe.getRow(), cellToProbe.getColumn());
    	} else if (literalForCellToProbeOrFlag.getNeg() == true) {
    		System.out.println("Probing a safe cell, row: " + row + ", column: " + column);
    		if (mineSweeperBoard.getGameBoard()[row][column].getCellType() == CellType.QUESTION_MARK) {
    			clearCell(row, column);
    		}
        	probeCell(row, column);
    	} else if (literalForCellToProbeOrFlag.getNeg() == false) {
    		System.out.println("Flagging a cell, row: " + row + ", column: " + column);
        	placeFlag(row, column);
    	}
                

        constructCNFSubClauses(KB);
        
        // DO NOT USE THIS
        // placeQuestionMarks(KB);
        
        /*
		mineSweeperBoardSquares[row][column].paint(mineSweeperBoardSquares[row][column].getGraphics());
		frame.paint(frame.getGraphics());
		gui.paint(gui.getGraphics());
		mineSweeperBoardPanel.paint(mineSweeperBoardPanel.getGraphics());
		frame.repaint();
		gui.repaint();
		mineSweeperBoardPanel.repaint();
		*/
		
        // Print the Knowledge Base (KB).
        /*
        System.out.println("KB.getSubclauses().size(): " + KB.getSubclauses().size());
    	for (int i = 0; i < KB.getSubclauses().size(); i++) {
    		KB.getSubclauses().get(i).print();
        }
        */
        		
	}
	

	// Check for mine cells or safe cells.
	private static Literal getLiteralForCellToProbeOrFlag(CNFClause KB) {
		for (int i=0; i<gameParameters.numOfRows; i++) {
			for (int j=0; j<gameParameters.numOfColumns; j++) {
				
				if (mineSweeperBoard.getGameBoard()[i][j].getCellType() == CellType.UNPROBED) {
					
					// A mine certainly exists on (i, j).
					Literal Xij = new Literal("X" + i + j, false);
					
					// A mine certainly does not exist on (i, j).
					Literal notXij = new Literal("X" + i + j, true);
					
					if (KB.containsLiteral(Xij)) {
						return Xij;
					} else if (KB.containsLiteral(notXij)) {
						return notXij;
					}
					
				}
				
			}
		}
		
		return null;
	}
	

	// Check for candidate mine cells and place question marks.
	@SuppressWarnings("unused")
	private static void placeQuestionMarks(CNFClause KB) {
		for (CNFSubClause cnfSubClause: KB.getSubclauses()) {
			if (cnfSubClause.getLiterals().size() == 1) {
				for (Literal literal: cnfSubClause.getLiterals()) {
					if (literal.getName().charAt(0) == ('Q') && literal.getNeg() == false) {
						int row = Character.getNumericValue(literal.getName().charAt(1));
			        	int column = Character.getNumericValue(literal.getName().charAt(2));  
						placeQuestionMark(row, column);
					}
				}
			}
		}
	}
	

	// TODO
	// Find the CNF clauses I must make to make the AI work.
	// It checks only the new cells.
	// "Xij" is a literal that means that a mine certainly exists in row "i" and column "j".
	// "Qij" is a literal that means that a mine may exist in row "i" and column "j".
	private static void constructCNFSubClauses(CNFClause KB) {		

		for (int i=0; i<gameParameters.numOfRows; i++) {
			for (int j=0; j<gameParameters.numOfColumns; j++) {
				
				if (mineSweeperBoard.getGameBoard()[i][j].getCellType() 
						!= previousMineSweeperBoards.lastElement().getGameBoard()[i][j].getCellType()) {
					
					if (mineSweeperBoard.getGameBoard()[i][j].getCellType() == CellType.PROBED
		    			&& mineSweeperBoard.getGameBoard()[i][j].getCellContent() == CellContent.NUMBER) {
						
						// System.out.println("Setting literals for i: " + i + ", j: " + j);
						
						/*
						// |-|-|-|
		            	// |*|x|-|
		            	// |-|-|-|
		            	if (j > 0 && mineSweeperBoard.getGameBoard()[i][j-1].getCellType() == CellType.UNPROBED) {
							CNFSubClause subClause = new CNFSubClause();
		            		subClause.getLiterals().add(new Literal("Q" + i + (j-1), false));
		            		
		            		KB.getSubclauses().add(subClause);
		            	}
		            	
		            	// |-|-|-|
		            	// |-|x|*|
		            	// |-|-|-|
		            	if (j < gameParameters.numOfColumns-1 
		            			&& mineSweeperBoard.getGameBoard()[i][j+1].getCellType() == CellType.UNPROBED) {
							CNFSubClause subClause = new CNFSubClause();
		            		subClause.getLiterals().add(new Literal("Q" + i + (j+1), false));
		            		
		            		KB.getSubclauses().add(subClause);
		            	}
		            	
		            	// |-|-|-|
		            	// |-|x|-|
		            	// |-|*|-|
		            	if (i > 0 && mineSweeperBoard.getGameBoard()[i-1][j].getCellType() == CellType.UNPROBED) {
							CNFSubClause subClause = new CNFSubClause();
		            		subClause.getLiterals().add(new Literal("Q" + (i-1) + j, false));
		            		
		            		KB.getSubclauses().add(subClause);
		            	}
		            	
		            	// |-|*|-|
		            	// |-|x|-|
		            	// |-|-|-|
		            	if (i < gameParameters.numOfRows-1 
		            			&& mineSweeperBoard.getGameBoard()[i+1][j].getCellType() == CellType.UNPROBED) {
							CNFSubClause subClause = new CNFSubClause();
		            		subClause.getLiterals().add(new Literal("Q" + (i+1) + j, false));
		            		
		            		KB.getSubclauses().add(subClause);
		            	}
		            	
		            	// |-|-|-|
		            	// |-|x|-|
		            	// |*|-|-|
		            	if (i > 0 && j > 0 
		            			&& mineSweeperBoard.getGameBoard()[i-1][j-1].getCellType() == CellType.UNPROBED) {
							CNFSubClause subClause = new CNFSubClause();
		            		subClause.getLiterals().add(new Literal("Q" + (i-1) + (j-1), false));
		            		
		            		KB.getSubclauses().add(subClause);
		            	}
		            	
		            	// |*|-|-|
		            	// |-|x|-|
		            	// |-|-|-|
		            	if (i < gameParameters.numOfRows-1 && j > 0 
		            			&& mineSweeperBoard.getGameBoard()[i+1][j-1].getCellType() == CellType.UNPROBED) {
							CNFSubClause subClause = new CNFSubClause();
		            		subClause.getLiterals().add(new Literal("Q" + (i+1) + (j-1), false));
		            		
		            		KB.getSubclauses().add(subClause);
		            	}
		            	
		            	// |-|-|-|
		            	// |-|x|-|
		            	// |-|-|*|
		            	if (i > 0 && j < gameParameters.numOfColumns-1 
		            			&& mineSweeperBoard.getGameBoard()[i-1][j+1].getCellType() == CellType.UNPROBED) {
							CNFSubClause subClause = new CNFSubClause();
		            		subClause.getLiterals().add(new Literal("Q" + (i-1) + (j+1), false));
		            		
		            		KB.getSubclauses().add(subClause);
		            	}
		            	
		            	// |-|-|*|
		            	// |-|x|-|
		            	// |-|-|-|
		            	if (i < gameParameters.numOfRows-1 && j < gameParameters.numOfColumns-1 
		            			&& mineSweeperBoard.getGameBoard()[i+1][j+1].getCellType() == CellType.UNPROBED) {
							CNFSubClause subClause = new CNFSubClause();
		            		subClause.getLiterals().add(new Literal("Q" + (i+1) + (j+1), false));
		            		
		            		KB.getSubclauses().add(subClause);
		            	}
		            	*/
		            	
		            	Cell currentCell = mineSweeperBoard.getGameBoard()[i][j];
		            	
		            	// Here are the cases that determine that a mines exists or not.
	    				List<Cell> unprobedNeighbourCells = mineSweeperBoard.getNeighbourCellsForGivenCellType(currentCell, CellType.UNPROBED);
	    				List<Cell> flaggedNeighbourCells = mineSweeperBoard.getNeighbourCellsForGivenCellType(currentCell, CellType.FLAGGED);
	    				
		    			if (currentCell.getValue() == 1) {
		    				if (unprobedNeighbourCells.size() == 1 && flaggedNeighbourCells.size() == 0) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, false);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				} if (flaggedNeighbourCells.size() == 1) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, true);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				}
		    			}
		    			
		    			else if (currentCell.getValue() == 2) {
		    				if (unprobedNeighbourCells.size() == 2 && flaggedNeighbourCells.size() == 0
		    						|| unprobedNeighbourCells.size() == 1 && flaggedNeighbourCells.size() == 1) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, false);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				} if (flaggedNeighbourCells.size() == 2) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, true);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				}
		    			}
		    			
		    			else if (currentCell.getValue() == 3) {
		    				if (unprobedNeighbourCells.size() == 3 && flaggedNeighbourCells.size() == 0
		    						|| unprobedNeighbourCells.size() == 2 && flaggedNeighbourCells.size() == 1
		    						|| unprobedNeighbourCells.size() == 1 && flaggedNeighbourCells.size() == 2) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, false);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				} if (flaggedNeighbourCells.size() == 3) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, true);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				}
		    			}
		    			
		    			else if (currentCell.getValue() == 4) {
		    				if (unprobedNeighbourCells.size() == 4 && flaggedNeighbourCells.size() == 0
		    						|| unprobedNeighbourCells.size() == 3 && flaggedNeighbourCells.size() == 1
		    						|| unprobedNeighbourCells.size() == 2 && flaggedNeighbourCells.size() == 2
		    						|| unprobedNeighbourCells.size() == 1 && flaggedNeighbourCells.size() == 3) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, false);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				} if (flaggedNeighbourCells.size() == 4) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, true);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				}
		    			}
		    			
		    			else if (currentCell.getValue() == 5) {
		    				if (unprobedNeighbourCells.size() == 5 && flaggedNeighbourCells.size() == 0
		    						|| unprobedNeighbourCells.size() == 4 && flaggedNeighbourCells.size() == 1
		    						|| unprobedNeighbourCells.size() == 3 && flaggedNeighbourCells.size() == 2
		    						|| unprobedNeighbourCells.size() == 2 && flaggedNeighbourCells.size() == 3
		    						|| unprobedNeighbourCells.size() == 1 && flaggedNeighbourCells.size() == 4) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, false);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				} if (flaggedNeighbourCells.size() == 5) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, true);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				}
		    			}
		    			
		    			else if (currentCell.getValue() == 6) {
		    				if (unprobedNeighbourCells.size() == 6 && flaggedNeighbourCells.size() == 0
		    						|| unprobedNeighbourCells.size() == 5 && flaggedNeighbourCells.size() == 1
		    						|| unprobedNeighbourCells.size() == 4 && flaggedNeighbourCells.size() == 2
		    						|| unprobedNeighbourCells.size() == 3 && flaggedNeighbourCells.size() == 3
		    						|| unprobedNeighbourCells.size() == 2 && flaggedNeighbourCells.size() == 4
		    						|| unprobedNeighbourCells.size() == 1 && flaggedNeighbourCells.size() == 5) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, false);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				} if (flaggedNeighbourCells.size() == 6) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, true);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				}
		    			}
		    			
		    			else if (currentCell.getValue() == 7) {
		    				if (unprobedNeighbourCells.size() == 7 && flaggedNeighbourCells.size() == 0
		    						|| unprobedNeighbourCells.size() == 6 && flaggedNeighbourCells.size() == 1
		    						|| unprobedNeighbourCells.size() == 5 && flaggedNeighbourCells.size() == 2
		    						|| unprobedNeighbourCells.size() == 4 && flaggedNeighbourCells.size() == 3
		    						|| unprobedNeighbourCells.size() == 3 && flaggedNeighbourCells.size() == 4
		    						|| unprobedNeighbourCells.size() == 2 && flaggedNeighbourCells.size() == 5
		    						|| unprobedNeighbourCells.size() == 1 && flaggedNeighbourCells.size() == 6) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, false);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				} if (flaggedNeighbourCells.size() == 7) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, true);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				}
		    			}
		    			
		    			
		    			else if (currentCell.getValue() == 8) {
		    				if (unprobedNeighbourCells.size() == 8 && flaggedNeighbourCells.size() == 0
		    						|| unprobedNeighbourCells.size() == 7 && flaggedNeighbourCells.size() == 1
		    						|| unprobedNeighbourCells.size() == 6 && flaggedNeighbourCells.size() == 2
		    						|| unprobedNeighbourCells.size() == 5 && flaggedNeighbourCells.size() == 3
		    						|| unprobedNeighbourCells.size() == 4 && flaggedNeighbourCells.size() == 4
		    						|| unprobedNeighbourCells.size() == 3 && flaggedNeighbourCells.size() == 5
		    						|| unprobedNeighbourCells.size() == 2 && flaggedNeighbourCells.size() == 6
		    						|| unprobedNeighbourCells.size() == 1 && flaggedNeighbourCells.size() == 7) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, false);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				} if (flaggedNeighbourCells.size() == 8) {
		    					for (Cell unprobedNeighbourCell: unprobedNeighbourCells) {
		    						String literalName = "X" + unprobedNeighbourCell.getRow() + "" + unprobedNeighbourCell.getColumn();
		    						Literal literal = new Literal(literalName, true);
		    						CNFSubClause subClause = new CNFSubClause();
		    						subClause.getLiterals().add(literal);
		    						KB.getSubclauses().add(subClause);
		    					}
		    				}
		    			}
		    			
					}
				}
			}
			
		}
		
	}


	@SuppressWarnings("unused")
	private static void changeTileColor(JButton button, Color color) {
		button.setBackground(color);
	}
	
	
	public static ImageIcon preparePieceIcon(String imagepath, int size) {
		ImageIcon pieceIcon = new ImageIcon(ResourceLoader.load(imagepath));
		Image image = pieceIcon.getImage(); // transform it 
		 // scale it the smooth way
		Image newimg = image.getScaledInstance(size, size, java.awt.Image.SCALE_SMOOTH);  
		pieceIcon = new ImageIcon(newimg);  // transform it back
		return pieceIcon; 
	}
	
	
	// It inserts the given chessPiece to the given position on the board
	// (both the data structure and the GUI)
	public static void probeCell(int row, int column) {
		if (mineSweeperBoard.getGameBoard()[row][column].getCellType() != CellType.UNPROBED)
			return;

		// For debugging
		// System.out.println("row: " + row + ", column: " + column);
		
		if (gameParameters.enableSounds)
			Utilities.playSound("click.wav");
		
		previousMineSweeperBoards.push(new MineSweeperBoard(mineSweeperBoard));
		undoItem.setEnabled(true);

		Move move = new Move(row, column, CellType.PROBED);
		mineSweeperBoard.makeMove(move);
		
		JButton button = mineSweeperBoardSquares[gameParameters.numOfRows - 1 - row][column];
		
		button.setBackground(Constants.PROBED_CELL_COLOR);
		
		if (mineSweeperBoard.getGameBoard()[row][column].getCellContent() == CellContent.OPEN) {			
			mineSweeperBoard.probeOpenNeighborCells(row, column);
			drawProbedCells();
		} else if (mineSweeperBoard.getGameBoard()[row][column].getCellContent() == CellContent.MINE) {
			mineSweeperBoard.setLandedOnMine(true);
			probeAllCells();
			gameOver();
		} else if (mineSweeperBoard.getGameBoard()[row][column].getCellContent() == CellContent.NUMBER) {
			ImageIcon icon = getNumberImage(mineSweeperBoard.getGameBoard()[row][column].getValue());
			button.setIcon(icon);
		}
		
		System.out.println();
		System.out.println(mineSweeperBoard);
		
		mineSweeperBoard.checkForWin();
		if (mineSweeperBoard.isWin()) {
			win();
		}
		
	}


	// Places a flag on the cell.
	public static void placeFlag(int row, int column) {
		if (mineSweeperBoard.getGameBoard()[row][column].getCellType() == CellType.PROBED)
			return;

		// For debugging
		// System.out.println("row: " + row + ", column: " + column);
		
		if (gameParameters.enableSounds)
			Utilities.playSound("click.wav");
		
		previousMineSweeperBoards.push(new MineSweeperBoard(mineSweeperBoard));
		undoItem.setEnabled(true);
		
		JButton button = mineSweeperBoardSquares[gameParameters.numOfRows - 1 - row][column];
		
		button.setBackground(Constants.UNPROBED_CELL_COLOR);
		
		try {
			
			BufferedImage img = ImageIO.read(ResourceLoader.load(Constants.FLAG_IMG_PATH));
			ImageIcon icon = getScaledImage(img);
			button.setIcon(icon);

			Move move = new Move(row, column, CellType.FLAGGED);
			mineSweeperBoard.makeMove(move);

			setNumOfRemainingFlagsMessage();
			
			mineSweeperBoard.checkForWin();
			if (mineSweeperBoard.isWin()) {
				win();
			}
			
			System.out.println();
			System.out.println(mineSweeperBoard);
			
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		
	}
	
	
	// Places a question mark on the cell.
	public static void placeQuestionMark(int row, int column) {
		if (mineSweeperBoard.getGameBoard()[row][column].getCellType() == CellType.PROBED)
			return;

		// For debugging
		// System.out.println("row: " + row + ", column: " + column);
		
		if (gameParameters.enableSounds && gameParameters.gameMode != GameMode.AI)
			Utilities.playSound("click.wav");
		
		previousMineSweeperBoards.push(new MineSweeperBoard(mineSweeperBoard));
		undoItem.setEnabled(true);
		
		JButton button = mineSweeperBoardSquares[gameParameters.numOfRows - 1 - row][column];
		
		button.setBackground(Constants.UNPROBED_CELL_COLOR);
		
		try {
			
			BufferedImage img = ImageIO.read(ResourceLoader.load(Constants.QUESTION_MARK_IMG_PATH));
			ImageIcon icon = getScaledImage(img);
			button.setIcon(icon);
			
			Move move = new Move(row, column, CellType.QUESTION_MARK);
			mineSweeperBoard.makeMove(move);

			setNumOfRemainingFlagsMessage();
				
			
			System.out.println();
			System.out.println(mineSweeperBoard);
			
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		
	}
	
	
	// Makes the cell unprobed.
	public static void clearCell(int row, int column) {
		if (mineSweeperBoard.getGameBoard()[row][column].getCellType() == CellType.PROBED)
			return;
		
		// For debugging
		// System.out.println("row: " + row + ", column: " + column);
		
		if (gameParameters.enableSounds)
			Utilities.playSound("click.wav");
		
		previousMineSweeperBoards.push(new MineSweeperBoard(mineSweeperBoard));
		undoItem.setEnabled(true);
		
		JButton button = mineSweeperBoardSquares[gameParameters.numOfRows - 1 - row][column];
		
		button.setBackground(Constants.UNPROBED_CELL_COLOR);
		
					
		BufferedImage img = new BufferedImage(
				Constants.CELL_PIXEL_SIZE, Constants.CELL_PIXEL_SIZE, BufferedImage.TYPE_INT_ARGB);
		ImageIcon icon = getScaledImage(img);
		button.setIcon(icon);
		
		Move move = new Move(row, column, CellType.UNPROBED);
		mineSweeperBoard.makeMove(move);
		
		
		System.out.println();
		System.out.println(mineSweeperBoard);
			
	}
	
	
	private static ImageIcon getNumberImage(int value) {
		BufferedImage img = null;
		try {
			switch (value) {
				case 1:
					img = ImageIO.read(ResourceLoader.load(Constants.ONE_IMG_PATH));
					break;
				case 2:
					img = ImageIO.read(ResourceLoader.load(Constants.TWO_IMG_PATH));
					break;
				case 3:
					img = ImageIO.read(ResourceLoader.load(Constants.THREE_IMG_PATH));
					break;
				case 4:
					img = ImageIO.read(ResourceLoader.load(Constants.FOUR_IMG_PATH));
					break;
				case 5:
					img = ImageIO.read(ResourceLoader.load(Constants.FIVE_IMG_PATH));
					break;
				case 6:
					img = ImageIO.read(ResourceLoader.load(Constants.SIX_IMG_PATH));
					break;
				case 7:
					img = ImageIO.read(ResourceLoader.load(Constants.SEVEN_IMG_PATH));
					break;
				case 8:
					img = ImageIO.read(ResourceLoader.load(Constants.EIGHT_IMG_PATH));
					break;
				default:
					img = new BufferedImage(
							Constants.CELL_PIXEL_SIZE, Constants.CELL_PIXEL_SIZE, BufferedImage.TYPE_INT_ARGB);
					break;
			}
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		
		ImageIcon icon = getScaledImage(img);
		
		return icon;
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
						ImageIcon icon = getNumberImage(mineSweeperBoard.getGameBoard()[i][j].getValue());
						button.setIcon(icon);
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
						BufferedImage img = null; 
						try {
							img = ImageIO.read(ResourceLoader.load(Constants.MINE_IMG_PATH));
						} catch (IOException e1) {
							e1.printStackTrace();
						}
						ImageIcon icon = getScaledImage(img);
						button.setIcon(icon);
					} else if (mineSweeperBoard.getGameBoard()[i][j].getCellContent() == CellContent.NUMBER) {
						ImageIcon icon = getNumberImage(mineSweeperBoard.getGameBoard()[i][j].getValue());
						button.setIcon(icon);
					}
					
				} else {
					button.setBackground(Constants.UNPROBED_CELL_COLOR);
					
					if (mineSweeperBoard.getGameBoard()[i][j].getCellType() == CellType.UNPROBED) {
						BufferedImage img = new BufferedImage(
								Constants.CELL_PIXEL_SIZE, Constants.CELL_PIXEL_SIZE, BufferedImage.TYPE_INT_ARGB);
						ImageIcon icon = getScaledImage(img);
						button.setIcon(icon);
					} else if (mineSweeperBoard.getGameBoard()[i][j].getCellType() == CellType.FLAGGED) {
						BufferedImage img = null; 
						try {
							img = ImageIO.read(ResourceLoader.load(Constants.FLAG_IMG_PATH));
						} catch (IOException e1) {
							e1.printStackTrace();
						}
						ImageIcon icon = getScaledImage(img);
						button.setIcon(icon);
					} else if (mineSweeperBoard.getGameBoard()[i][j].getCellType() == CellType.QUESTION_MARK) {
						BufferedImage img = null; 
						try {
							img = ImageIO.read(ResourceLoader.load(Constants.QUESTION_MARK_IMG_PATH));
						} catch (IOException e1) {
							e1.printStackTrace();
						}
						ImageIcon icon = getScaledImage(img);
						button.setIcon(icon);
					}
				}
			}
		}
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
						ImageIcon icon = getNumberImage(mineSweeperBoard.getGameBoard()[i][j].getValue());
						button.setIcon(icon);
					} else if (mineSweeperBoard.getGameBoard()[i][j].getCellContent() == CellContent.MINE) {
						BufferedImage img = null; 
						try {
							img = ImageIO.read(ResourceLoader.load(Constants.MINE_IMG_PATH));
						} catch (IOException e1) {
							e1.printStackTrace();
						}
						ImageIcon icon = getScaledImage(img);
						button.setIcon(icon);
					}
					
				 }
				
			}
		}
	}

	
	private static ImageIcon getScaledImage(BufferedImage img) {
		double width = img.getWidth();
		double height = img.getHeight();
		
		Image dimg = img.getScaledInstance(
				(int) (width / (height / Constants.CELL_PIXEL_SIZE)), Constants.CELL_PIXEL_SIZE, Image.SCALE_SMOOTH);
		ImageIcon icon = new ImageIcon(dimg);
		
		return icon;
	}
	
	
	public static void enableMineSweeperBoardButtons() {
		for (int i=0; i<mineSweeperBoard.getNumOfRows(); i++) {
			for (int j=0; j<mineSweeperBoard.getNumOfColumns(); j++) {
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
			             if (SwingUtilities.isRightMouseButton(e) && e.getClickCount() == 1) {
							placeFlag(row, column);
			            }
			        }
			    });
				
				mineSweeperBoardSquares[i][j] = button;
			}
		}
		buttonsEnabled = true;
	}
	
	
	public static void disableMineSweeperBoardSquares() {
		for (int i=0; i<mineSweeperBoard.getNumOfRows(); i++) {
			for (int j=0; j<mineSweeperBoard.getNumOfColumns(); j++) {
				// mineSweeperBoardSquares[i][j].setEnabled(false);
				
				mineSweeperBoardSquares[i][j].removeActionListener(mineSweeperBoardSquares[i][j].getActionListeners()[0]);
			}
		}
		buttonsEnabled = false;
	}
	
	
	public final JComponent getChessBoardPanel() {
		return mineSweeperBoardPanel;
	}
	
	
	public final JComponent getGui() {
		return gui;
	}
	
	
	public static void main(String[] args) {
		@SuppressWarnings("unused")
		MineSweeperGUI cbg = new MineSweeperGUI(TITLE);
		// MineSweeperGUI.placePiecesToChessBoard();
		
		System.out.println("MineSweeper game board\n");
		System.out.println(mineSweeperBoard);
	}

}
