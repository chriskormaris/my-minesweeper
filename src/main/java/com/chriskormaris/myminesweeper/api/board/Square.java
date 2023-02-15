package com.chriskormaris.myminesweeper.api.board;

import com.chriskormaris.myminesweeper.api.enumeration.SquareContent;
import com.chriskormaris.myminesweeper.api.enumeration.SquareType;
import lombok.Data;

@Data
public class Square {

	private int row;

	private int column;

	// MINE, OPEN, NUMBER
	private SquareContent squareContent;

	// Values
	// -1: mine, 0: empty, 1-8: has neighbor mines
	private int value;

	// UNPROBED, PROBED, FLAGGED, QUESTION_MARK
	private SquareType squareType;

	public Square() {
		this(-1, -1, SquareContent.OPEN, 0, SquareType.NULL);
	}

	public Square(int row, int column, SquareContent squareContent, int value, SquareType squareType) {
		this.row = row;
		this.column = column;
		this.squareContent = squareContent;
		this.value = value;
		this.squareType = squareType;
	}

	public Square(Square otherSquare) {
		this.row = otherSquare.getRow();
		this.column = otherSquare.getColumn();
		this.squareContent = otherSquare.getSquareContent();
		this.value = otherSquare.getValue();
		this.squareType = otherSquare.getSquareType();
	}

	public String printSquareContent() {
		switch (value) {
			case -1:
				return "*";
			case 0:
			default:
				return "0";
			case 1:
				return "1";
			case 2:
				return "2";
			case 3:
				return "3";
			case 4:
				return "4";
			case 5:
				return "5";
			case 6:
				return "6";
			case 7:
				return "7";
			case 8:
				return "8";
		}
	}

	public String printSquareType() {
		switch (squareType) {
			case UNPROBED:
			default:
				return " ";
			case PROBED:
				// return "P";
				return printSquareContent();
			case FLAGGED:
				return "F";
			case QUESTION_MARK:
				return "?";
		}
	}

	@Override
	public String toString() {
		return printSquareType();
	}

}
