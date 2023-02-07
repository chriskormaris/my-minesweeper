package com.chriskormaris.myminesweeper.api.ai;

import com.chriskormaris.myminesweeper.api.ai.cnf.CNFClause;
import com.chriskormaris.myminesweeper.api.board.MinesweeperBoard;
import com.chriskormaris.myminesweeper.api.board.Square;

public class FastAI extends AI {

	@Override
	public Square getSquareToProbeOrFlag(MinesweeperBoard board, CNFClause KB) {
		return super.getSquareToProbeOrFlag(board, KB);
	}

}
