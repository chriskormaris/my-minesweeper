package com.chriskormaris.myminesweeper.api.ai;

import com.chriskormaris.myminesweeper.api.ai.cnf.CNFClause;
import com.chriskormaris.myminesweeper.api.ai.cnf.Literal;
import com.chriskormaris.myminesweeper.api.ai.cnf.PLResolution;
import com.chriskormaris.myminesweeper.api.board.MinesweeperBoard;
import com.chriskormaris.myminesweeper.api.board.Square;
import com.chriskormaris.myminesweeper.api.enumeration.ResolutionResult;
import com.chriskormaris.myminesweeper.api.enumeration.SquareType;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PLResolutionAI extends FastAI {

	@Override
	public Square getSquareToProbeOrFlag(MinesweeperBoard board, CNFClause KB) {
		Square squareToProbeOrFlag = super.getSquareToProbeOrFlag(board, KB);
		if (squareToProbeOrFlag.getSquareType() != SquareType.NULL) {
			return squareToProbeOrFlag;
		}

		int numOfRows = board.getNumOfRows();
		int numOfColumns = board.getNumOfColumns();

		// Return an unprobed square which is neighbour to a probed square
		Set<Square> candidateSquares = new HashSet<>();
		for (int i = 0; i < numOfRows; i++) {
			for (int j = 0; j < numOfColumns; j++) {
				Square currentSquare = board.getGameBoard()[i][j];
				if (currentSquare.getSquareType() == SquareType.PROBED) {
					List<Square> unprobedNeighborSquares = board.getNeighborsOfGivenSquareType(
							currentSquare,
							SquareType.UNPROBED
					);
					candidateSquares.addAll(unprobedNeighborSquares);
				}
			}
		}

		for (Square candidateSquare : candidateSquares) {
			int row = candidateSquare.getRow();
			int column = candidateSquare.getColumn();
			int number = board.getSquareIndex(row, column);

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
							? ResolutionResult.LITERAL_X
							: ResolutionResult.NONE;
				} else if (KB.containsLiteral(Xk)) {
					resolutionResult = PLResolution.resolution(KB, notXk)
							? ResolutionResult.LITERAL_NOT_X
							: ResolutionResult.NONE;
				}

				if (resolutionResult == ResolutionResult.LITERAL_X) {
					System.out.println("Extracted literal with PL resolution: X" + number);
					Square square = new Square(board.getGameBoard()[row][column]);
					square.setSquareType(SquareType.FLAGGED);
					return square;
				} else if (resolutionResult == ResolutionResult.LITERAL_NOT_X) {
					System.out.println("Extracted literal with PL resolution: notX" + number);
					Square square = new Square(board.getGameBoard()[row][column]);
					square.setSquareType(SquareType.PROBED);
					return square;
				}

			}
		}
		return new Square();
	}

}
