package com.chriskormaris.myminesweeper.api.board;

import com.chriskormaris.myminesweeper.api.ai.CNFClause;
import com.chriskormaris.myminesweeper.api.ai.CNFSubClause;
import com.chriskormaris.myminesweeper.api.ai.Literal;
import com.chriskormaris.myminesweeper.api.ai.PLResolution;
import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import com.chriskormaris.myminesweeper.api.enumeration.ResolutionResult;
import com.chriskormaris.myminesweeper.api.enumeration.SquareContent;
import com.chriskormaris.myminesweeper.api.enumeration.SquareType;
import com.chriskormaris.myminesweeper.api.util.Constants;
import com.chriskormaris.myminesweeper.api.util.Utilities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class MinesweeperBoard {

	private final int numOfRows;
	private final int numOfColumns;

	private final int numOfMines;

	/* Immediate move that led to this board. */
	private Move lastMove;


	/* The initial Minesweeper's 10x10 gameBoard:
	 *      0     1     2     3     4     5     6     7     8     9
	 *   _____________________________________________________________
	 * 0 |(0,0)|(0,1)|(0,2)|(0,3)|(0,4)|(0,5)|(0,6)|(0,7)|(0,8)|(0,9)| 0
	 * 1 |(1,0)|(1,1)|(1,2)|(1,3)|(1,4)|(1,5)|(1,6)|(1,7)|(1,8)|(1,9)| 1
	 * 2 |(2,0)|(2,1)|(2,2)|(2,3)|(2,4)|(2,5)|(2,6)|(2,7)|(2,8)|(2,9)| 2
	 * 3 |(3,0)|(3,1)|(3,2)|(3,3)|(3,4)|(3,5)|(3,6)|(3,7)|(3,8)|(3,9)| 3
	 * 4 |(4,0)|(4,1)|(4,2)|(4,3)|(4,4)|(4,5)|(4,6)|(4,7)|(4,8)|(4,9)| 4
	 * 5 |(5,0)|(5,1)|(5,2)|(5,3)|(5,4)|(5,5)|(5,6)|(5,7)|(5,8)|(5,9)| 5
	 * 6 |(6,0)|(6,1)|(6,2)|(6,3)|(6,4)|(6,5)|(6,6)|(6,7)|(6,8)|(6,9)| 6
	 * 7 |(7,0)|(7,1)|(7,2)|(7,3)|(7,4)|(7,5)|(7,6)|(7,7)|(7,8)|(7,9)| 7
	 * 8 |(8,0)|(8,1)|(8,2)|(8,3)|(8,4)|(8,5)|(8,6)|(8,7)|(8,8)|(8,9)| 8
	 * 9 |(9,0)|(9,1)|(9,2)|(9,3)|(9,4)|(9,5)|(9,6)|(9,7)|(9,8)|(9,9)| 9
	 *   -------------------------------------------------------------
	 *      0     1     2     3     4     5     6     7     8     9 */
	/* The Minesweeper's square numbers for a 10x10 gameBoard:
	 *     0   1   2   3   4   5   6   7   8     9
	 *   _________________________________________
	 * 0 | 0| 1| 2| 3| 4| 5| 6| 7| 8| 9| 0
	 * 1 |10|11|12|13|14|15|16|17|18|19| 1
	 * 2 |20|21|22|23|24|25|26|27|28|29| 2
	 * 3 |30|31|32|33|34|35|36|37|38|39| 3
	 * 4 |40|41|42|43|44|45|46|47|48|49| 4
	 * 5 |50|51|52|53|54|55|56|57|58|59| 5
	 * 6 |60|61|62|63|64|65|66|67|68|69| 6
	 * 7 |70|71|72|73|74|75|76|77|78|79| 7
	 * 8 |80|81|82|83|84|85|86|87|88|89| 8
	 * 9 |90|91|92|93|94|95|96|97|98|99| 9
	 *   -----------------------------------------
	 *     0   1   2   3   4   5   6   7   8   9 */
	private Square[][] gameBoard;

	private int numOfRemainingFlags;

	private int turn;

	private boolean landedOnMine;

	private boolean timeUp;

	private boolean win;

	private double[][] mineProbabilities;

	public MinesweeperBoard() {
		this(Constants.DEFAULT_NUM_OF_ROWS, Constants.DEFAULT_NUM_OF_COLUMNS, Constants.DEFAULT_NUM_OF_MINES);
	}

	public MinesweeperBoard(int numOfRows, int numOfColumns, int numOfMines) {
		this.numOfRows = numOfRows;
		this.numOfColumns = numOfColumns;
		this.numOfMines = numOfMines;

		// System.out.println("numOfRows: " + numOfRows);
		// System.out.println("numOfColumns: " + numOfColumns);
		// System.out.println("numOfMines: " + numOfMines);

		lastMove = new Move();

		gameBoard = new Square[numOfRows][numOfColumns];
		mineProbabilities = new double[numOfRows][numOfColumns];

		for (int i = 0; i < numOfRows; i++) {
			for (int j = 0; j < numOfColumns; j++) {
				gameBoard[i][j] = new Square(i, j, SquareContent.OPEN, 0, SquareType.UNPROBED);
				mineProbabilities[i][j] = (double) numOfMines / (numOfRows * numOfColumns);
			}
		}

		// Fill the board with N mines in random places.
		List<Integer> indices = new ArrayList<>();
		for (int i = 0; i < numOfRows * numOfColumns; i++) {
			indices.add(i);
		}
		Collections.shuffle(indices);
		for (int i = 0; i < numOfMines; i++) {
			try {
				int mineIndex = indices.get(i);
				int row = mineIndex / numOfColumns;
				int column = mineIndex % numOfColumns;
				gameBoard[row][column] = new Square(row, column, SquareContent.MINE, -1, SquareType.UNPROBED);
			} catch (ArrayIndexOutOfBoundsException e) {
				e.printStackTrace();
			}
		}

		// Make the Square (1,1) have 8 neighbor mines.
        /*
    	gameBoard[0][0] = new Square(0, 0, SquareContent.MINE, -1, SquareType.UNPROBED);
    	gameBoard[0][1] = new Square(0, 1, SquareContent.MINE, -1, SquareType.UNPROBED);
    	gameBoard[0][2] = new Square(0, 2, SquareContent.MINE, -1, SquareType.UNPROBED);
    	gameBoard[1][0] = new Square(1, 0, SquareContent.MINE, -1, SquareType.UNPROBED);
    	gameBoard[1][2] = new Square(1, 2, SquareContent.MINE, -1, SquareType.UNPROBED);
    	gameBoard[2][0] = new Square(2, 0, SquareContent.MINE, -1, SquareType.UNPROBED);
    	gameBoard[2][1] = new Square(2, 1, SquareContent.MINE, -1, SquareType.UNPROBED);
    	gameBoard[2][2] = new Square(2, 2, SquareContent.MINE, -1, SquareType.UNPROBED);
		*/

		// Add numbers to the squares that have neighbor mines.
		addNumbers();

		numOfRemainingFlags = numOfMines;

		turn = 1;

		landedOnMine = false;
		win = false;
	}


	// Copy constructor
	public MinesweeperBoard(MinesweeperBoard otherBoard) {
		this.numOfRows = otherBoard.numOfRows;
		this.numOfColumns = otherBoard.numOfColumns;
		this.numOfMines = otherBoard.numOfMines;

		this.lastMove = new Move(otherBoard.lastMove);

		int n1 = otherBoard.getGameBoard().length;
		int n2 = otherBoard.getGameBoard()[0].length;

		gameBoard = new Square[n1][n2];
		mineProbabilities = new double[n1][n2];

		for (int i = 0; i < n1; i++) {
			for (int j = 0; j < n2; j++) {
				this.gameBoard[i][j] = new Square(otherBoard.getGameBoard()[i][j]);
				this.mineProbabilities[i][j] = otherBoard.getMineProbabilities()[i][j];
			}
		}

		this.numOfRemainingFlags = otherBoard.getNumOfRemainingFlags();
		this.turn = otherBoard.getTurn();
		this.landedOnMine = otherBoard.hasLandedOnMine();
		this.timeUp = otherBoard.isTimeUp();
		this.win = otherBoard.isWin();
	}

	// It prints the Minesweeper board on the console.
	public static void printMinesweeperBoard(Square[][] gameBoard) {
		System.out.println(getMinesweeperBoardString(gameBoard));
	}

	public static String getMinesweeperBoardString(Square[][] gameBoard) {
		int n1 = gameBoard.length;
		int n2 = gameBoard[0].length;

		StringBuilder output = new StringBuilder();

		StringBuilder header = new StringBuilder("  ");
		for (int j = 0; j < n2; j++) {
			String column = String.format("%2d", j);
			if (j < n2 - 1) {
				header.append(" ").append(column);
			} else {
				header.append(" ").append(column).append("\n");
			}
		}
		output.append(header);

		for (int i = 0; i < n1; i++) {
			String row = String.format("%2d", i);
			output.append(row).append("|");
			for (int j = 0; j < n2; j++) {
				output.append(" ").append(gameBoard[i][j]).append("|");
			}
			output.append(row).append("\n");
		}

		output.append(header);

		return output.toString();
	}

	public void addNumbers() {
		for (int i = 0; i < numOfRows; i++) {
			for (int j = 0; j < numOfColumns; j++) {
				List<Square> neighborMineSquare = getNeighborsOfGivenSquareContent(gameBoard[i][j], SquareContent.MINE);
				int numOfNeighborMines = neighborMineSquare.size();
				if (numOfNeighborMines > 0 && gameBoard[i][j].getSquareContent() != SquareContent.MINE) {
					gameBoard[i][j].setSquareContent(SquareContent.NUMBER);
					gameBoard[i][j].setValue(numOfNeighborMines);
				}
			}
		}
	}

	// Make a move; it places a letter in the board
	public void makeMove(Move move) {
		lastMove = new Move(move);

		gameBoard[move.getRow()][move.getColumn()].setSquareType(move.getSquareType());

		if (move.getSquareType() == SquareType.FLAGGED || move.getSquareType() == SquareType.QUESTION_MARK) {
			numOfRemainingFlags = numOfMines - countNumberOfSquaresOfGivenType(SquareType.FLAGGED);
		}

		turn++;
	}

	// It gets called after the "probeSquare" method, of the class "MinesweeperGUI".
	public void probeOpenNeighborSquares(int row, int column) {
		if (gameBoard[row][column].getSquareContent() != SquareContent.OPEN
				&& gameBoard[row][column].getSquareType() == SquareType.PROBED) {
			return;
		}

		int n1 = gameBoard.length;
		int n2 = gameBoard[0].length;

		int i = row;
		int j = column;
		while (j > 0 && gameBoard[i][j].getSquareContent() == SquareContent.OPEN) {
			j--;
			if (gameBoard[i][j].getSquareType() == SquareType.UNPROBED) {
				gameBoard[i][j].setSquareType(SquareType.PROBED);
				probeOpenNeighborSquares(i, j);
			} else {
				break;
			}
		}

		i = row;
		j = column;
		while (j < n2 - 1 && gameBoard[i][j].getSquareContent() == SquareContent.OPEN) {
			j++;
			if (gameBoard[i][j].getSquareType() == SquareType.UNPROBED) {
				gameBoard[i][j].setSquareType(SquareType.PROBED);
				probeOpenNeighborSquares(i, j);
			} else {
				break;
			}
		}

		i = row;
		j = column;
		while (i > 0 && gameBoard[i][j].getSquareContent() == SquareContent.OPEN) {
			i--;
			if (gameBoard[i][j].getSquareType() == SquareType.UNPROBED) {
				gameBoard[i][j].setSquareType(SquareType.PROBED);
				probeOpenNeighborSquares(i, j);
			} else {
				break;
			}
		}

		i = row;
		j = column;
		while (i < n1 - 1 && gameBoard[i][j].getSquareContent() == SquareContent.OPEN) {
			i++;
			if (gameBoard[i][j].getSquareType() == SquareType.UNPROBED) {
				gameBoard[i][j].setSquareType(SquareType.PROBED);
				probeOpenNeighborSquares(i, j);
			} else {
				break;
			}
		}

		i = row;
		j = column;
		while (i > 0 && j > 0 && gameBoard[i][j].getSquareContent() == SquareContent.OPEN) {
			i--;
			j--;
			if (gameBoard[i][j].getSquareType() == SquareType.UNPROBED) {
				gameBoard[i][j].setSquareType(SquareType.PROBED);
				probeOpenNeighborSquares(i, j);
			} else {
				break;
			}
		}

		i = row;
		j = column;
		while (i < n1 - 1 && j > 0 && gameBoard[i][j].getSquareContent() == SquareContent.OPEN) {
			i++;
			j--;
			if (gameBoard[i][j].getSquareType() == SquareType.UNPROBED) {
				gameBoard[i][j].setSquareType(SquareType.PROBED);
				probeOpenNeighborSquares(i, j);
			} else {
				break;
			}
		}

		i = row;
		j = column;
		while (i > 0 && j < n2 - 1 && gameBoard[i][j].getSquareContent() == SquareContent.OPEN) {
			i--;
			j++;
			if (gameBoard[i][j].getSquareType() == SquareType.UNPROBED) {
				gameBoard[i][j].setSquareType(SquareType.PROBED);
				probeOpenNeighborSquares(i, j);
			} else {
				break;
			}
		}

		i = row;
		j = column;
		while (i < n1 - 1 && j < n2 - 1 && gameBoard[i][j].getSquareContent() == SquareContent.OPEN) {
			i++;
			j++;
			if (gameBoard[i][j].getSquareType() == SquareType.UNPROBED) {
				gameBoard[i][j].setSquareType(SquareType.PROBED);
				probeOpenNeighborSquares(i, j);
			} else {
				break;
			}
		}

	}

	// Check for mine squares or safe squares.
	public Square getSquareToProbeOrFlag(CNFClause KB, AiType aiType) {
		// First, randomize the array indices.
		List<Integer> is = new ArrayList<>();
		for (int i = 0; i < getNumOfRows(); i++) {
			is.add(i);
		}
		Collections.shuffle(is);

		List<Integer> js = new ArrayList<>();
		for (int j = 0; j < getNumOfColumns(); j++) {
			js.add(j);
		}
		Collections.shuffle(js);

		// Iterate the array randomly.
		for (CNFSubClause cnfSubClause : KB.getSubClauses()) {
			if (cnfSubClause.getLiterals().size() == 1) {
				Literal Xk = cnfSubClause.getLiterals().iterator().next();
				int number = Integer.parseInt(Xk.getName().replace("X", ""));
				int i = number / numOfColumns;
				int j = number % numOfColumns;
				Square currentSquare = getGameBoard()[i][j];
				if (currentSquare.getSquareType() == SquareType.UNPROBED) {
					// A mine certainly does not exist on (i, j).
					if (Xk.isNegated()) {
						// System.out.println("Extracted literal: notX" + number);
						Square square = new Square(currentSquare);
						square.setSquareType(SquareType.PROBED);
						return square;
						// A mine certainly exists on (i, j).
					} else {
						// System.out.println("Extracted literal: X" + number);
						Square square = new Square(currentSquare);
						square.setSquareType(SquareType.FLAGGED);
						return square;
					}
				}
			}
		}

		if (aiType == AiType.PL_RESOLUTION_AI) {
			// Return an unprobed square which is neighbour to a probed square
			Set<Square> candidateSquares = new HashSet<>();
			for (int i = 0; i < getNumOfRows(); i++) {
				for (int j = 0; j < getNumOfColumns(); j++) {
					Square currentSquare = getGameBoard()[i][j];
					if (currentSquare.getSquareType() == SquareType.PROBED) {
						List<Square> unprobedNeighborSquares = getNeighborsOfGivenSquareType(currentSquare, SquareType.UNPROBED);
						candidateSquares.addAll(unprobedNeighborSquares);
					}
				}
			}

			for (Square candidateSquare : candidateSquares) {
				int row = candidateSquare.getRow();
				int column = candidateSquare.getColumn();
				int number = row * getNumOfColumns() + column;

				// A mine certainly exists on (i, j).
				Literal Xk = new Literal("X" + number, false);

				// A mine certainly does not exist on (i, j).
				Literal notXk = new Literal("X" + number, true);

				if ((!KB.containsLiteral(Xk) || !KB.containsLiteral(notXk))) {

					ResolutionResult resolutionResult = ResolutionResult.NONE;
					if (!KB.containsLiteral(Xk) && !KB.containsLiteral(notXk)) {
						// We run the PL resolution algorithm to determine if the literal
						// "Xk" or "notXk" can be inferred from our Knowledge Base.
						resolutionResult = PLResolution.resolutionParallel(KB, Xk);
					} else if (KB.containsLiteral(notXk)) {
						resolutionResult = PLResolution.resolution(KB, Xk)
								? ResolutionResult.LITERAL_X : ResolutionResult.NONE;
					} else if (KB.containsLiteral(Xk)) {
						resolutionResult = PLResolution.resolution(KB, notXk)
								? ResolutionResult.LITERAL_NOT_X : ResolutionResult.NONE;
					}

					if (resolutionResult == ResolutionResult.LITERAL_X) {
						System.out.println("Extracted literal with PL resolution: X" + number);
						Square square = new Square(getGameBoard()[row][column]);
						square.setSquareType(SquareType.FLAGGED);
						return square;
					} else if (resolutionResult == ResolutionResult.LITERAL_NOT_X) {
						System.out.println("Extracted literal with PL resolution: notX" + number);
						Square square = new Square(getGameBoard()[row][column]);
						square.setSquareType(SquareType.PROBED);
						return square;
					}

				}
			}

		}

		return new Square();
	}


	// It constructs the CNF sub clauses that are produced from the new PROBED squares
	// and add them to the Knowledge Base (KB) CNFClause.
	// "Xk" is a literal that means that a mine certainly exists in the k-th square.
	// "notXk" is a literal that means that the k-th square is certainly safe.
	public void constructKnowledgeBase(CNFClause KB, AiType aiType) {

		/* Special cases. */

		// If the remaining number of flags is 0, then all the rest UNPROBED squares are safe to probe.
		if (getNumOfRemainingFlags() == 0) {
			List<Square> unprobedSquares = getAllSquaresOfGivenType(SquareType.UNPROBED);
			for (Square unprobedSafeSquare : unprobedSquares) {
				// System.out.println("Special Case (0 flags remaining)");
				addSquareLiteralToKB(KB, unprobedSafeSquare, true);
			}
			return;
		}
		// If the remaining number of flags is equal to the unprobed squares, then all the rest UNPROBED squares certainly contain a mine.
		else if (getNumOfRemainingFlags() == countNumberOfSquaresOfGivenType(SquareType.UNPROBED)) {
			List<Square> unprobedSquares = getAllSquaresOfGivenType(SquareType.UNPROBED);
			for (Square unprobedMineSquare : unprobedSquares) {
				// System.out.println("Special Case (remaining flags are equal to the unprobed squares)");
				addSquareLiteralToKB(KB, unprobedMineSquare, false);
			}
			return;
		}

		// These variables are used when we have only 1 flag left, and we are not sure
		// which square to flag.
		Square commonNeighbor = null;
		List<Square> allUnprobedNeighborSquares = new ArrayList<>();
		List<Square> previousUnprobedNeighborSquares = new ArrayList<>();

		for (int i = 0; i < getNumOfRows(); i++) {
			for (int j = 0; j < getNumOfColumns(); j++) {
				// System.out.println("Setting literals for i: " + i + ", j: " + j);

				Square currentSquare = getGameBoard()[i][j];

				List<Square> unprobedNeighborSquares = getNeighborsOfGivenSquareType(currentSquare, SquareType.UNPROBED);
				List<Square> flaggedNeighborSquares = getNeighborsOfGivenSquareType(currentSquare, SquareType.FLAGGED);

				// Check only the RPOBED squares that contain a number and that have UNPROBED neighbor squares.
				if (unprobedNeighborSquares.size() != 0
						&& currentSquare.getSquareType() == SquareType.PROBED
						&& currentSquare.getSquareContent() == SquareContent.NUMBER) {

					// If the remaining number of flags is 1 and we can't find for sure the square to flag,
					// we search for a common UNPROBED neighbor between the squares that have un-flagged mine neighbor squares.
					if (currentSquare.getSquareContent() == SquareContent.NUMBER && getNumOfRemainingFlags() == 1) {
						/* Special case. */
						if (currentSquare.getValue() != flaggedNeighborSquares.size()) {
							allUnprobedNeighborSquares = Utilities.union(allUnprobedNeighborSquares, unprobedNeighborSquares);
							// Find the common elements.
							previousUnprobedNeighborSquares.retainAll(unprobedNeighborSquares);
							if (previousUnprobedNeighborSquares.size() == 1) {
								// Return the common neighbor.
								commonNeighbor = unprobedNeighborSquares.get(0);
								// System.out.println("Special Case (1 remaining flag and this is the common neighbor)");
								// Add the common mine neighbor to KB.
								addSquareLiteralToKB(KB, commonNeighbor, false);
								i = 1000;
								j = 1000;
							}
							previousUnprobedNeighborSquares = unprobedNeighborSquares;
						}
					} else {
						constructCNFSubClausesForNeighborSquares(KB, currentSquare, unprobedNeighborSquares,
								flaggedNeighborSquares, aiType);
					}
				}

			}
		}

		if (getNumOfRemainingFlags() == 1 && commonNeighbor != null) {
			for (Square unprobedNeighborSquare : allUnprobedNeighborSquares) {
				if (unprobedNeighborSquare.getSquareType() == SquareType.UNPROBED
						&& commonNeighbor.getRow() != unprobedNeighborSquare.getRow()
						&& commonNeighbor.getColumn() != unprobedNeighborSquare.getColumn()) {
					// System.out.println("Special Case (1 remaining flag and this is NOT the common neighbor)");
					// Add the UNPROBED square to the KB as a safe square.
					addSquareLiteralToKB(KB, unprobedNeighborSquare, true);
				}
			}
		}

	}


	// Here are the cases that determine if the neighbors of a square have a mine or not.
	public void constructCNFSubClausesForNeighborSquares(CNFClause KB, Square currentSquare, List<Square> unprobedNeighborSquares,
														 List<Square> flaggedNeighborSquares, AiType aiType) {
		int squareValue = currentSquare.getValue();

		boolean minesExist = (unprobedNeighborSquares.size() + flaggedNeighborSquares.size() == squareValue)
				&& flaggedNeighborSquares.size() != squareValue;

		// Set the literals for the mine squares.
		if (minesExist) {
			for (Square unprobedNeighborSquare : unprobedNeighborSquares) {
				// It also sets the mine probabilities of the PROBED square's UNPROBED neighbor squares equal to: 1
				addSquareLiteralToKB(KB, unprobedNeighborSquare, false);
			}
		}

		// Set the literals for the safe squares.
		else if (flaggedNeighborSquares.size() == squareValue) {
			for (Square unprobedNeighborSquare : unprobedNeighborSquares) {
				// It also sets the mine probabilities of the PROBED square's UNPROBED neighbor squares equal to: 0
				addSquareLiteralToKB(KB, unprobedNeighborSquare, true);
			}
		}

		// If we are unsure about which unprobed neighbor squares contain a mine or not,
		// we add in the KB a CNF sub-clause with all the UNPROBED neighbor squares.
		else if (aiType == AiType.PL_RESOLUTION_AI) {
			CNFSubClause subClause = new CNFSubClause();
			for (Square unprobedNeighborSquare : unprobedNeighborSquares) {
				int row = unprobedNeighborSquare.getRow();
				int column = unprobedNeighborSquare.getColumn();
				int number = row * getNumOfColumns() + column;
				String literalName = "X" + number;
				Literal Xk = new Literal(literalName, false);
				subClause.getLiterals().add(Xk);

				// Then, set the mine probabilities of the PROBED square's UNPROBED neighbor squares equal to:
				// (squareValue - flaggedNeighborSquares.size()) / unprobedNeighborSquares.size()
				getMineProbabilities()[row][column] = (double) (squareValue - flaggedNeighborSquares.size())
						/ unprobedNeighborSquares.size();
			}
			KB.getSubClauses().add(subClause);
		}
	}

	public void addSquareLiteralToKB(CNFClause KB, Square square, boolean negation) {
		int row = square.getRow();
		int column = square.getColumn();
		int number = row * getNumOfColumns() + column;
		String literalName = "X" + number;
		Literal Xk = new Literal(literalName, negation);

		if (!KB.containsLiteral(Xk)) {
			/*
			if (negation) {
				System.out.println("Adding square to KB as a safe square to probe...");
			} else {
				System.out.println("Adding square to KB as a mine square...");
			}
			*/

			CNFSubClause subClause = new CNFSubClause();
			subClause.getLiterals().add(Xk);
			KB.getSubClauses().add(subClause);

			if (negation) {  // NO MINE
				getMineProbabilities()[row][column] = 0;
			} else {  // MINE
				getMineProbabilities()[row][column] = 1;
			}
		}
	}

	public void updateMineProbabilities() {
		List<Square> unprobedSquares = getSquaresOfGivenSquareType(SquareType.UNPROBED);

		// Set the mine probability of all UNPROBED squares equal to: "numOfRemainingFlags / unprobedSquares.size()"
		// and the mine probability  of all FLAGGED squares equal to "1".
		for (int i = 0; i < getNumOfRows(); i++) {
			for (int j = 0; j < getNumOfColumns(); j++) {
				Square currentSquare = getGameBoard()[i][j];
				if (currentSquare.getSquareType() == SquareType.UNPROBED) {
					getMineProbabilities()[i][j] = (double) getNumOfRemainingFlags() / unprobedSquares.size();
				} else if (currentSquare.getSquareType() == SquareType.FLAGGED) {
					getMineProbabilities()[i][j] = 1;
				}
			}
		}

	}

	public boolean checkForWin() {
		win = false;

		if (landedOnMine || timeUp || numOfRemainingFlags != 0)
			return false;

		for (int i = 0; i < numOfRows; i++) {
			for (int j = 0; j < numOfColumns; j++) {
				if (gameBoard[i][j].getSquareType() != SquareType.PROBED
						&& gameBoard[i][j].getSquareType() != SquareType.FLAGGED) {
					return false;
				}
			}
		}
		win = true;

		return true;
	}

	/*
	 * A state is terminal if there is a win or lose condition.
	 */
	public boolean isTerminalState() {
		return landedOnMine || timeUp || win;
	}

	public List<Square> getSquaresOfGivenSquareType(SquareType squareType) {
		List<Square> unprobedSquares = new ArrayList<>();
		for (int i = 0; i < numOfRows; i++) {
			for (int j = 0; j < numOfColumns; j++) {
				if (gameBoard[i][j].getSquareType() == squareType) {
					unprobedSquares.add(gameBoard[i][j]);
				}
			}
		}
		return unprobedSquares;
	}

	public List<Square> getUnprobedSquaresWithLowestMineProbs() {
		List<Square> unprobedSquaresWithLowestMineProbs = new ArrayList<>();
		double lowestMineProbability = 1;

		for (int i = 0; i < numOfRows; i++) {
			for (int j = 0; j < numOfColumns; j++) {
				Square currentSquare = gameBoard[i][j];
				if (currentSquare.getSquareType() == SquareType.UNPROBED) {
					double squareMineProb = mineProbabilities[i][j];
					if (squareMineProb <= lowestMineProbability) {
						unprobedSquaresWithLowestMineProbs.add(currentSquare);
						lowestMineProbability = squareMineProb;
					}
				}
			}
		}
		return unprobedSquaresWithLowestMineProbs;
	}

	public List<Square> getAllSquaresOfGivenType(SquareType squareType) {
		List<Square> squaresOfGivenType = new ArrayList<>();

		for (int i = 0; i < numOfRows; i++) {
			for (int j = 0; j < numOfColumns; j++) {
				Square currentSquare = gameBoard[i][j];
				if (currentSquare.getSquareType() == squareType) {
					squaresOfGivenType.add(currentSquare);
				}
			}
		}
		return squaresOfGivenType;
	}

	public int countNumberOfSquaresOfGivenType(SquareType squareType) {
		int numOfFlags = 0;

		for (int i = 0; i < numOfRows; i++) {
			for (int j = 0; j < numOfColumns; j++) {
				if (gameBoard[i][j].getSquareType() == squareType) {
					numOfFlags++;
				}
			}
		}
		return numOfFlags;
	}

	public List<Square> getNeighborsOfGivenSquareType(Square square, SquareType squareType) {
		List<Square> neighborSquares = new ArrayList<>();

		int row = square.getRow();
		int column = square.getColumn();

		/* |-|-|-|
		 * |*|x|-|
		 * |-|-|-| */
		if (column > 0 && gameBoard[row][column - 1].getSquareType() == squareType) {
			neighborSquares.add(gameBoard[row][column - 1]);
		}

		/* |-|-|-|
		 * |-|x|*|
		 * |-|-|-| */
		if (column < numOfColumns - 1 && gameBoard[row][column + 1].getSquareType() == squareType) {
			neighborSquares.add(gameBoard[row][column + 1]);
		}

		/* |-|-|-|
		 * |-|x|-|
		 * |-|*|-| */
		if (row < numOfRows - 1 && gameBoard[row + 1][column].getSquareType() == squareType) {
			neighborSquares.add(gameBoard[row + 1][column]);
		}

		/* |-|*|-|
		 * |-|x|-|
		 * |-|-|-| */
		if (row > 0 && gameBoard[row - 1][column].getSquareType() == squareType) {
			neighborSquares.add(gameBoard[row - 1][column]);
		}

		/* |-|-|-|
		 * |-|x|-|
		 * |*|-|-| */
		if (row > 0 && column > 0 && gameBoard[row - 1][column - 1].getSquareType() == squareType) {
			neighborSquares.add(gameBoard[row - 1][column - 1]);
		}

		/* |*|-|-|
		 * |-|x|-|
		 * |-|-|-| */
		if (row < numOfRows - 1 && column > 0 && gameBoard[row + 1][column - 1].getSquareType() == squareType) {
			neighborSquares.add(gameBoard[row + 1][column - 1]);
		}

		/* |-|-|-|
		 * |-|x|-|
		 * |-|-|*| */
		if (row > 0 && column < numOfColumns - 1 && gameBoard[row - 1][column + 1].getSquareType() == squareType) {
			neighborSquares.add(gameBoard[row - 1][column + 1]);
		}

		/* |-|-|*|
		 * |-|x|-|
		 * |-|-|-| */
		if (row < numOfRows - 1 && column < numOfColumns - 1 && gameBoard[row + 1][column + 1].getSquareType() == squareType) {
			neighborSquares.add(gameBoard[row + 1][column + 1]);
		}

		return neighborSquares;
	}

	public List<Square> getNeighborsOfGivenSquareContent(Square square, SquareContent squareContent) {
		List<Square> neighborSquares = new ArrayList<>();

		int row = square.getRow();
		int column = square.getColumn();

		/* |-|-|-|
		 * |*|x|-|
		 * |-|-|-| */
		if (column > 0 && gameBoard[row][column - 1].getSquareContent() == squareContent) {
			neighborSquares.add(gameBoard[row][column - 1]);
		}

		/* |-|-|-|
		 * |-|x|*|
		 * |-|-|-| */
		if (column < numOfColumns - 1 && gameBoard[row][column + 1].getSquareContent() == squareContent) {
			neighborSquares.add(gameBoard[row][column + 1]);
		}

		/* |-|-|-|
		 * |-|x|-|
		 * |-|*|-| */
		if (row < numOfRows - 1 && gameBoard[row + 1][column].getSquareContent() == squareContent) {
			neighborSquares.add(gameBoard[row + 1][column]);
		}

		/* |-|*|-|
		 * |-|x|-|
		 * |-|-|-| */
		if (row > 0 && gameBoard[row - 1][column].getSquareContent() == squareContent) {
			neighborSquares.add(gameBoard[row - 1][column]);
		}

		/* |-|-|-|
		 * |-|x|-|
		 * |*|-|-| */
		if (row > 0 && column > 0 && gameBoard[row - 1][column - 1].getSquareContent() == squareContent) {
			neighborSquares.add(gameBoard[row - 1][column - 1]);
		}

		/* |*|-|-|
		 * |-|x|-|
		 * |-|-|-| */
		if (row < numOfRows - 1 && column > 0 && gameBoard[row + 1][column - 1].getSquareContent() == squareContent) {
			neighborSquares.add(gameBoard[row + 1][column - 1]);
		}

		/* |-|-|-|
		 * |-|x|-|
		 * |-|-|*| */
		if (row > 0 && column < numOfColumns - 1 && gameBoard[row - 1][column + 1].getSquareContent() == squareContent) {
			neighborSquares.add(gameBoard[row - 1][column + 1]);
		}

		/* |-|-|*|
		 * |-|x|-|
		 * |-|-|-| */
		if (row < numOfRows - 1 && column < numOfColumns - 1 && gameBoard[row + 1][column + 1].getSquareContent() == squareContent) {
			neighborSquares.add(gameBoard[row + 1][column + 1]);
		}

		return neighborSquares;
	}

	public Move getLastMove() {
		return lastMove;
	}

	public void setLastMove(Move move) {
		this.lastMove.setRow(move.getRow());
		this.lastMove.setColumn(move.getColumn());
	}

	public Square[][] getGameBoard() {
		return gameBoard;
	}

	public void setGameBoard(Square[][] otherGameBoard) {
		int n1 = otherGameBoard.length;
		int n2 = otherGameBoard[0].length;
		this.gameBoard = new Square[n1][n2];
		for (int i = 0; i < n1; i++) {
			for (int j = 0; j < n2; j++) {
				this.gameBoard[i][j] = new Square(otherGameBoard[i][j]);
			}
		}
	}

	public int getNumOfRows() {
		return numOfRows;
	}

	public int getNumOfColumns() {
		return numOfColumns;
	}

	public int getNumOfMines() {
		return numOfMines;
	}

	public int getNumOfRemainingFlags() {
		return numOfRemainingFlags;
	}

	public void setNumOfRemainingFlags(int numOfRemainingFlags) {
		this.numOfRemainingFlags = numOfRemainingFlags;
	}

	public int getTurn() {
		return turn;
	}

	public void setTurn(int turn) {
		this.turn = turn;
	}

	public boolean hasLandedOnMine() {
		return landedOnMine;
	}

	public void setLandedOnMine(boolean landedOnMine) {
		this.landedOnMine = landedOnMine;
	}

	public boolean isTimeUp() {
		return timeUp;
	}

	public void setTimeUp(boolean timeUp) {
		this.timeUp = timeUp;
	}

	public boolean isWin() {
		return win;
	}

	public void setWin(boolean win) {
		this.win = win;
	}

	public double[][] getMineProbabilities() {
		return mineProbabilities;
	}

	public void setMineProbabilities(double[][] mineProbabilities) {
		this.mineProbabilities = mineProbabilities;
	}

	@Override
	public String toString() {
		return getMinesweeperBoardString(gameBoard);
	}

}
