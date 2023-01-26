package com.chriskormaris.myminesweeper.api.board;

import com.chriskormaris.myminesweeper.api.enumeration.SquareType;

/* A class describing a move in the board
 * Every produced child corresponds to a move
 * and we need to keep the moves as well as the states.
 */
public class Move {

	private int row;
	private int column;
	private SquareType squareType;

	public Move() {

	}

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

	public int getRow() {
		return row;
	}

	public void setRow(int row) {
		this.row = row;
	}

	public int getColumn() {
		return column;
	}

	public void setColumn(int column) {
		this.column = column;
	}

	public SquareType getSquareType() {
		return squareType;
	}

	public void setSquareType(SquareType squareType) {
		this.squareType = squareType;
	}

	@Override
	public String toString() {
		return "row: " + row + ", column: " + column + ", squareType: " + squareType;
	}

}
