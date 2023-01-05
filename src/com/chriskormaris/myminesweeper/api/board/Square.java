package com.chriskormaris.myminesweeper.api.board;

import com.chriskormaris.myminesweeper.api.enumeration.SquareContent;
import com.chriskormaris.myminesweeper.api.enumeration.SquareType;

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

	public SquareContent getSquareContent() {
		return squareContent;
	}

	public void setSquareContent(SquareContent squareType) {
		this.squareContent = squareType;
	}

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}

	public SquareType getSquareType() {
		return squareType;
	}

	public void setSquareType(SquareType squareType) {
		this.squareType = squareType;
	}

	public String printSquareContent() {
		switch (value) {
			case -1:
				return "*";
			case 0:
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
			default:
				return "0";
		}
	}

	public String printSquareType() {
		switch (squareType) {
			case UNPROBED:
				return " ";
			case PROBED:
				// return "P";
				return printSquareContent();
			case FLAGGED:
				return "F";
			case QUESTION_MARK:
				return "?";
			default:
				return " ";
		}
	}

	@Override
	public String toString() {
		return printSquareType();
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((squareContent == null) ? 0 : squareContent.hashCode());
		result = prime * result + ((squareType == null) ? 0 : squareType.hashCode());
		result = prime * result + column;
		result = prime * result + row;
		result = prime * result + value;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Square other = (Square) obj;
		if (squareContent != other.squareContent)
			return false;
		if (squareType != other.squareType)
			return false;
		if (column != other.column)
			return false;
		if (row != other.row)
			return false;
		return value == other.value;
	}

}
