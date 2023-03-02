package com.chriskormaris.myminesweeper.api.board;

import com.chriskormaris.myminesweeper.api.enumeration.SquareType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/* A class describing a move in the board
 * Every produced child corresponds to a move
 * and we need to keep the moves as well as the states.
 */
@Getter
@Setter
@ToString
@NoArgsConstructor
public class Move {

	private int row;
	private int column;
	private SquareType squareType;

	public Move(int row, int column, SquareType squareType) {
		this.row = row;
		this.column = column;
		this.squareType = squareType;
	}

	public Move(Move otherMove) {
		this.row = otherMove.getRow();
		this.column = otherMove.getColumn();
		this.squareType = otherMove.getSquareType();
	}

}
