package com.chriskormaris.myminesweeper.api.minesweeper;

import com.chriskormaris.myminesweeper.api.enumeration.CellContent;
import com.chriskormaris.myminesweeper.api.enumeration.CellType;

public class Cell {


    private int row;

    private int column;

    // MINE, OPEN, NUMBER
    private CellContent cellContent;

    // Values
    // -1: mine, 0: empty, 1-8: has neighbor mines
    private int value;

    // UNPROBED, PROBED, FLAGGED, QUESTION_MARK
    private CellType cellType;

    public Cell() {
        this(-1, -1, CellContent.OPEN, 0, CellType.NULL);
    }

    public Cell(int row, int column, CellContent cellContent, int value, CellType cellType) {
        this.row = row;
        this.column = column;
        this.cellContent = cellContent;
        this.value = value;
        this.cellType = cellType;
    }

    public Cell(Cell otherCell) {
        this.row = otherCell.getRow();
        this.column = otherCell.getColumn();
        this.cellContent = otherCell.getCellContent();
        this.value = otherCell.getValue();
        this.cellType = otherCell.getCellType();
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

    public CellContent getCellContent() {
        return cellContent;
    }

    public void setCellContent(CellContent cellType) {
        this.cellContent = cellType;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public CellType getCellType() {
        return cellType;
    }

    public void setCellType(CellType cellType) {
        this.cellType = cellType;
    }

    public String printCellContent() {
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

    public String printCellType() {
        switch (cellType) {
            case UNPROBED:
                return " ";
            case PROBED:
                // return "P";
                return printCellContent();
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
        return printCellType();
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((cellContent == null) ? 0 : cellContent.hashCode());
        result = prime * result + ((cellType == null) ? 0 : cellType.hashCode());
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
        Cell other = (Cell) obj;
        if (cellContent != other.cellContent)
            return false;
        if (cellType != other.cellType)
            return false;
        if (column != other.column)
            return false;
        if (row != other.row)
            return false;
        return value == other.value;
    }

}
