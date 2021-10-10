package com.chriskormaris.myminesweeper.api.minesweeper;

import com.chriskormaris.myminesweeper.api.enumeration.CellType;

/* A class describing a move in the board
 * Every produced child corresponds to a move
 * and we need to keep the moves as well as the states.
 */
public class Move {

    private int row;
    private int column;
    private CellType cellType;

    public Move() {

    }

    public Move(int row, int column, CellType cellType) {
        this.row = row;
        this.column = column;
        this.cellType = cellType;
    }

    public Move(Move otherMove) {
        this.row = otherMove.getRow();
        this.column = otherMove.getColumn();
        this.cellType = otherMove.getCellType();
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

    public CellType getCellType() {
        return cellType;
    }

    public void setCellType(CellType cellType) {
        this.cellType = cellType;
    }

    @Override
    public String toString() {
        return "row: " + row + ", column: " + column + ", cellType: " + cellType;
    }

}
