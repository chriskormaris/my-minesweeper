package com.chriskormaris.myminesweeper.api.ai;

import com.chriskormaris.myminesweeper.api.ai.cnf.CNFClause;
import com.chriskormaris.myminesweeper.api.board.MinesweeperBoard;
import com.chriskormaris.myminesweeper.api.board.Square;

public abstract class AI {

	public abstract Square getSquareToProbeOrFlag(MinesweeperBoard board, CNFClause KB);

	public abstract void constructKnowledgeBase(MinesweeperBoard board, CNFClause KB);

}
