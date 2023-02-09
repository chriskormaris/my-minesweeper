package com.chriskormaris.myminesweeper.api.ai;

import com.chriskormaris.myminesweeper.api.ai.cnf.CNFClause;
import com.chriskormaris.myminesweeper.api.ai.cnf.CNFSubClause;
import com.chriskormaris.myminesweeper.api.ai.cnf.Literal;
import com.chriskormaris.myminesweeper.api.board.MinesweeperBoard;
import com.chriskormaris.myminesweeper.api.board.Square;
import com.chriskormaris.myminesweeper.api.enumeration.SquareContent;
import com.chriskormaris.myminesweeper.api.enumeration.SquareType;
import com.chriskormaris.myminesweeper.api.util.Utilities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FastAI extends AI {

	// Check for mine squares or safe squares.
	@Override
	public Square getSquareToProbeOrFlag(MinesweeperBoard board, CNFClause KB) {
		int numOfRows = board.getNumOfRows();
		int numOfColumns = board.getNumOfColumns();

		// First, randomize the array indices.
		List<Integer> is = new ArrayList<>();
		for (int i = 0; i < numOfRows; i++) {
			is.add(i);
		}
		Collections.shuffle(is);

		List<Integer> js = new ArrayList<>();
		for (int j = 0; j < numOfColumns; j++) {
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
				Square currentSquare = board.getGameBoard()[i][j];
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

		return new Square();
	}

	// It constructs the CNF sub-clauses that are produced from the new PROBED squares
	// and add them to the Knowledge Base (KB) CNFClause.
	// "Xk" is a literal that means that a mine certainly exists in the k-th square.
	// "notXk" is a literal that means that the k-th square is certainly safe.
	@Override
	public void constructKnowledgeBase(MinesweeperBoard board, CNFClause KB) {
		int numOfRows = board.getNumOfRows();
		int numOfColumns = board.getNumOfColumns();

		/* Special cases. */

		// If the remaining number of flags is 0, then all the rest UNPROBED squares are safe to probe.
		if (board.getNumOfRemainingFlags() == 0) {
			List<Square> unprobedSquares = board.getAllSquaresOfGivenType(SquareType.UNPROBED);
			for (Square unprobedSafeSquare : unprobedSquares) {
				// System.out.println("Special Case (0 flags remaining)");
				addSquareLiteralToKB(board, KB, unprobedSafeSquare, true);
			}
			return;
		}
		// If the remaining number of flags is equal to the unprobed squares,
		// then all the rest UNPROBED squares certainly contain a mine.
		else if (board.getNumOfRemainingFlags() == board.countNumberOfSquaresOfGivenType(SquareType.UNPROBED)) {
			List<Square> unprobedSquares = board.getAllSquaresOfGivenType(SquareType.UNPROBED);
			for (Square unprobedMineSquare : unprobedSquares) {
				// System.out.println("Special Case (remaining flags are equal to the unprobed squares)");
				addSquareLiteralToKB(board, KB, unprobedMineSquare, false);
			}
			return;
		}

		// These variables are used when we have only 1 flag left, and we are not sure
		// which square to flag.
		Square commonNeighbor = null;
		List<Square> allUnprobedNeighborSquares = new ArrayList<>();
		List<Square> previousUnprobedNeighborSquares = new ArrayList<>();

		for (int i = 0; i < numOfRows; i++) {
			for (int j = 0; j < numOfColumns; j++) {
				// System.out.println("Setting literals for i: " + i + ", j: " + j);

				Square currentSquare = board.getGameBoard()[i][j];

				List<Square> unprobedNeighborSquares = board.getNeighborsOfGivenSquareType(
						currentSquare,
						SquareType.UNPROBED
				);
				List<Square> flaggedNeighborSquares = board.getNeighborsOfGivenSquareType(
						currentSquare,
						SquareType.FLAGGED
				);

				// Check only the RPOBED squares that contain a number and that have UNPROBED neighbor squares.
				if (unprobedNeighborSquares.size() != 0
						&& currentSquare.getSquareType() == SquareType.PROBED
						&& currentSquare.getSquareContent() == SquareContent.NUMBER) {

					// If the remaining number of flags is 1 and we can't find for sure the square to flag,
					// we search for a common UNPROBED neighbor between the squares
					// that have un-flagged mine neighbor squares.
					if (currentSquare.getSquareContent() == SquareContent.NUMBER
							&& board.getNumOfRemainingFlags() == 1) {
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
								addSquareLiteralToKB(board, KB, commonNeighbor, false);
								i = 1000;
								j = 1000;
							}
							previousUnprobedNeighborSquares = unprobedNeighborSquares;
						}
					} else {
						constructCNFSubClausesForNeighborSquares(
								board,
								KB,
								currentSquare,
								unprobedNeighborSquares,
								flaggedNeighborSquares
						);
					}
				}

			}
		}

		if (board.getNumOfRemainingFlags() == 1 && commonNeighbor != null) {
			for (Square unprobedNeighborSquare : allUnprobedNeighborSquares) {
				if (unprobedNeighborSquare.getSquareType() == SquareType.UNPROBED
						&& commonNeighbor.getRow() != unprobedNeighborSquare.getRow()
						&& commonNeighbor.getColumn() != unprobedNeighborSquare.getColumn()) {
					// System.out.println("Special Case (1 remaining flag and this is NOT the common neighbor)");
					// Add the UNPROBED square to the KB as a safe square.
					addSquareLiteralToKB(board, KB, unprobedNeighborSquare, true);
				}
			}
		}
	}

	// Here are the cases that determine if the neighbors of a square have a mine or not.
	private void constructCNFSubClausesForNeighborSquares(
			MinesweeperBoard board,
			CNFClause KB,
			Square currentSquare,
			List<Square> unprobedNeighborSquares,
			List<Square> flaggedNeighborSquares
	) {
		int squareValue = currentSquare.getValue();

		boolean minesExist = (unprobedNeighborSquares.size() + flaggedNeighborSquares.size() == squareValue)
				&& flaggedNeighborSquares.size() != squareValue;

		// Set the literals for the mine squares.
		if (minesExist) {
			for (Square unprobedNeighborSquare : unprobedNeighborSquares) {
				// It also sets the mine probabilities of the PROBED square's UNPROBED neighbor squares equal to: 1
				addSquareLiteralToKB(board, KB, unprobedNeighborSquare, false);
			}
		}

		// Set the literals for the safe squares.
		else if (flaggedNeighborSquares.size() == squareValue) {
			for (Square unprobedNeighborSquare : unprobedNeighborSquares) {
				// It also sets the mine probabilities of the PROBED square's UNPROBED neighbor squares equal to: 0
				addSquareLiteralToKB(board, KB, unprobedNeighborSquare, true);
			}
		}

		// If we are unsure about which unprobed neighbor squares contain a mine or not,
		// we add in the KB a CNF sub-clause with all the UNPROBED neighbor squares.
		else if (this instanceof PLResolutionAI) {
			CNFSubClause subClause = new CNFSubClause();
			for (Square unprobedNeighborSquare : unprobedNeighborSquares) {
				int row = unprobedNeighborSquare.getRow();
				int column = unprobedNeighborSquare.getColumn();
				int number = board.getSquareIndex(row, column);
				String literalName = "X" + number;
				Literal Xk = new Literal(literalName, false);
				subClause.getLiterals().add(Xk);

				// Then, set the mine probabilities of the PROBED square's UNPROBED neighbor squares equal to:
				// (squareValue - flaggedNeighborSquares.size()) / unprobedNeighborSquares.size()
				board.getMineProbabilities()[row][column] = (double) (squareValue - flaggedNeighborSquares.size())
						/ unprobedNeighborSquares.size();
			}
			KB.getSubClauses().add(subClause);
		}
	}

	private void addSquareLiteralToKB(MinesweeperBoard board, CNFClause KB, Square square, boolean negation) {
		int row = square.getRow();
		int column = square.getColumn();
		int number = board.getSquareIndex(row, column);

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
				board.getMineProbabilities()[row][column] = 0;
			} else {  // MINE
				board.getMineProbabilities()[row][column] = 1;
			}
		}
	}

}
