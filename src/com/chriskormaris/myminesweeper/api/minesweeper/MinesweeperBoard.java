package com.chriskormaris.myminesweeper.api.minesweeper;

import com.chriskormaris.myminesweeper.api.ai.CNFClause;
import com.chriskormaris.myminesweeper.api.ai.CNFSubClause;
import com.chriskormaris.myminesweeper.api.ai.Literal;
import com.chriskormaris.myminesweeper.api.ai.PLResolution;
import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import com.chriskormaris.myminesweeper.api.enumeration.CellContent;
import com.chriskormaris.myminesweeper.api.enumeration.CellType;
import com.chriskormaris.myminesweeper.api.enumeration.PLResolutionResult;
import com.chriskormaris.myminesweeper.api.utility.Constants;
import com.chriskormaris.myminesweeper.api.utility.Utilities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class MinesweeperBoard {

    private final int numOfRows;
    private final int numOfColumns;

    private final int numOfMines;

    /* Immediate move that led to this board. */
    private Move lastMove;


    /*
     * The initial Minesweeper's 10x10 gameBoard:
     *
     *      0     1     2     3     4     5     6     7     8     9
     *   _____________________________________________________________
     * 9 |(9,0)|(9,1)|(9,2)|(9,3)|(9,4)|(9,5)|(9,6)|(9,7)|(9,8)|(9,9)| 9
     * 8 |(8,0)|(8,1)|(8,2)|(8,3)|(8,4)|(8,5)|(8,6)|(8,7)|(8,8)|(8,9)| 8
     * 7 |(7,0)|(7,1)|(7,2)|(7,3)|(7,4)|(7,5)|(7,6)|(7,7)|(7,8)|(7,9)| 7
     * 6 |(6,0)|(6,1)|(6,2)|(6,3)|(6,4)|(6,5)|(6,6)|(6,7)|(6,8)|(6,9)| 6
     * 5 |(5,0)|(5,1)|(5,2)|(5,3)|(5,4)|(5,5)|(5,6)|(5,7)|(5,8)|(5,9)| 5
     * 4 |(4,0)|(4,1)|(4,2)|(4,3)|(4,4)|(4,5)|(4,6)|(4,7)|(4,8)|(4,9)| 4
     * 3 |(3,0)|(3,1)|(3,2)|(3,3)|(3,4)|(3,5)|(3,6)|(3,7)|(3,8)|(3,9)| 3
     * 2 |(2,0)|(2,1)|(2,2)|(2,3)|(2,4)|(2,5)|(2,6)|(2,7)|(2,8)|(2,9)| 2
     * 1 |(1,0)|(1,1)|(1,2)|(1,3)|(1,4)|(1,5)|(1,6)|(1,7)|(1,8)|(1,9)| 1
     * 0 |(0,0)|(0,1)|(0,2)|(0,3)|(0,4)|(0,5)|(0,6)|(0,7)|(0,8)|(0,9)| 0
     *   -------------------------------------------------------------
     *      0     1     2     3     4     5     6     7     8     9
     *
     */
    /*
     * The Minesweeper's cell numbers for a 10x10 gameBoard:
     *
     *     0   1   2   3   4   5   6   7   8     9
     *   _________________________________________
     * 9 |90 |91 |92 |93 |94 |95 |96 |97 |98 |99 | 9
     * 8 |80 |81 |82 |83 |84 |85 |86 |87 |88 |89 | 8
     * 7 |70 |71 |72 |73 |74 |75 |76 |77 |78 |79 | 7
     * 6 |60 |61 |62 |63 |64 |65 |66 |67 |68 |69 | 6
     * 5 |50 |51 |52 |53 |54 |55 |56 |57 |58 |59 | 5
     * 4 |40 |41 |42 |43 |44 |45 |46 |47 |48 |49 | 4
     * 3 |30 |31 |32 |33 |34 |35 |36 |37 |38 |39 | 3
     * 2 |20 |21 |22 |23 |24 |25 |26 |27 |28 |29 | 2
     * 1 |10 |11 |12 |13 |14 |15 |16 |17 |18 |19 | 1
     * 0 | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 0
     *   -----------------------------------------
     *     0   1   2   3   4   5   6   7     8     9
     *
     */
    private Cell[][] gameBoard;

    private int numOfRemainingFlags;

    private int turn;

    private boolean landedOnMine;

    private boolean timeUp;

    private boolean win;

    private double[][] mineProbabilities;

    public MinesweeperBoard() {
        this(Constants.DEFAULT_NUM_OF_ROWS, Constants.DEFAULT_NUM_OF_COLUMNS, Constants.DEFAULT_NUM_OF_MINES);
    }

    public MinesweeperBoard(int numOfRows, int numOfColumns, int numOfMines) {
        this.numOfRows = numOfRows;
        this.numOfColumns = numOfColumns;
        this.numOfMines = numOfMines;

        // System.out.println("numOfRows: " + numOfRows);
        // System.out.println("numOfColumns: " + numOfColumns);
        // System.out.println("numOfMines: " + numOfMines);

        lastMove = new Move();

        gameBoard = new Cell[numOfRows][numOfColumns];
        mineProbabilities = new double[numOfRows][numOfColumns];

        for (int i = 0; i < numOfRows; i++) {
            for (int j = 0; j < numOfColumns; j++) {
                gameBoard[i][j] = new Cell(i, j, CellContent.OPEN, 0, CellType.UNPROBED);
                mineProbabilities[i][j] = (double) numOfMines / (numOfRows * numOfColumns);
            }
        }

        // fill the board with N mines in random places
        List<Integer> indices = new ArrayList<Integer>();
        for (int i = 0; i < numOfRows * numOfColumns; i++) {
            indices.add(i);
        }
        Collections.shuffle(indices);
        for (int i = 0; i < numOfMines; i++) {
            try {
                int mineIndex = indices.get(i);
                int row = mineIndex / numOfColumns;
                int column = mineIndex % numOfColumns;
                gameBoard[row][column] = new Cell(row, column, CellContent.MINE, -1, CellType.UNPROBED);
            } catch (ArrayIndexOutOfBoundsException e) {
                e.printStackTrace();
            }
        }

        // Make the Cell (1,1) have 8 neighbor mines.
        /*
    	gameBoard[0][0] = new Cell(0, 0, CellContent.MINE, -1, CellType.UNPROBED);
    	gameBoard[0][1] = new Cell(0, 1, CellContent.MINE, -1, CellType.UNPROBED);
    	gameBoard[0][2] = new Cell(0, 2, CellContent.MINE, -1, CellType.UNPROBED);
    	gameBoard[1][0] = new Cell(1, 0, CellContent.MINE, -1, CellType.UNPROBED);
    	gameBoard[1][2] = new Cell(1, 2, CellContent.MINE, -1, CellType.UNPROBED);
    	gameBoard[2][0] = new Cell(2, 0, CellContent.MINE, -1, CellType.UNPROBED);
    	gameBoard[2][1] = new Cell(2, 1, CellContent.MINE, -1, CellType.UNPROBED);
    	gameBoard[2][2] = new Cell(2, 2, CellContent.MINE, -1, CellType.UNPROBED);
		*/

        // Add numbers to the cells that have neighbor mines.
        addNumbers();

        numOfRemainingFlags = numOfMines;

        turn = 1;

        landedOnMine = false;
        win = false;
    }


    // Copy constructor
    public MinesweeperBoard(MinesweeperBoard otherBoard) {
        this.numOfRows = otherBoard.numOfRows;
        this.numOfColumns = otherBoard.numOfColumns;
        this.numOfMines = otherBoard.numOfMines;

        this.lastMove = new Move(otherBoard.lastMove);

        int n1 = otherBoard.getGameBoard().length;
        int n2 = otherBoard.getGameBoard()[0].length;

        gameBoard = new Cell[n1][n2];
        mineProbabilities = new double[n1][n2];

        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                this.gameBoard[i][j] = new Cell(otherBoard.getGameBoard()[i][j]);
                this.mineProbabilities[i][j] = otherBoard.getMineProbabilities()[i][j];
            }
        }

        this.numOfRemainingFlags = otherBoard.getNumOfRemainingFlags();
        this.turn = otherBoard.getTurn();
        this.landedOnMine = otherBoard.hasLandedOnMine();
        this.timeUp = otherBoard.isTimeUp();
        this.win = otherBoard.isWin();
    }

    // It prints the Minesweeper board on the console.
    public static void printMinesweeperBoard(Cell[][] gameBoard) {
        System.out.println(getMinesweeperBoardString(gameBoard));
    }

    public static String getMinesweeperBoardString(Cell[][] gameBoard) {
        int n1 = gameBoard.length;
        int n2 = gameBoard[0].length;

        String output = "";

        String header = "  ";
        for (int j = 0; j < n2; j++) {
            String column = String.format("%2d", j);
            if (j < n2 - 1) {
                header += " " + column;
            } else {
                header += " " + column + "\n";
            }
        }
        output += header;

        for (int i = 0; i < n1; i++) {
            String row = String.format("%2d", n1 - i - 1);
            output += row + "|";
            for (int j = 0; j < n2; j++) {
                output += " " + gameBoard[n1 - 1 - i][j] + "|";
            }
            output += row + "\n";
        }

        output += header;

        return output;
    }

    public void addNumbers() {
        for (int i = 0; i < numOfRows; i++) {
            for (int j = 0; j < numOfColumns; j++) {
                List<Cell> neighborMineCell = getNeighborsOfGivenCellContent(gameBoard[i][j], CellContent.MINE);
                int numOfNeighborMines = neighborMineCell.size();
                if (numOfNeighborMines > 0 && gameBoard[i][j].getCellContent() != CellContent.MINE) {
                    gameBoard[i][j].setCellContent(CellContent.NUMBER);
                    gameBoard[i][j].setValue(numOfNeighborMines);
                }
            }
        }
    }

    // Make a move; it places a letter in the board
    public void makeMove(Move move) {
        lastMove = new Move(move);

        gameBoard[move.getRow()][move.getColumn()].setCellType(move.getCellType());

        if (move.getCellType() == CellType.FLAGGED || move.getCellType() == CellType.QUESTION_MARK) {
            numOfRemainingFlags = numOfMines - countNumberOfCellsOfGivenType(CellType.FLAGGED);
        }

        turn++;
    }

    // It gets called after the "probeCell" method, of the class "MinesweeperGUI".
    public void probeOpenNeighborCells(int row, int column) {
        if (gameBoard[row][column].getCellContent() != CellContent.OPEN
                && gameBoard[row][column].getCellType() == CellType.PROBED)
            return;

        int n1 = gameBoard.length;
        int n2 = gameBoard[0].length;

        int i = row;
        int j = column;
        while (j > 0 && gameBoard[i][j].getCellContent() == CellContent.OPEN) {
            j--;
            if (gameBoard[i][j].getCellType() == CellType.UNPROBED) {
                gameBoard[i][j].setCellType(CellType.PROBED);
                probeOpenNeighborCells(i, j);
            } else {
                break;
            }
        }

        i = row;
        j = column;
        while (j < n2 - 1 && gameBoard[i][j].getCellContent() == CellContent.OPEN) {
            j++;
            if (gameBoard[i][j].getCellType() == CellType.UNPROBED) {
                gameBoard[i][j].setCellType(CellType.PROBED);
                probeOpenNeighborCells(i, j);
            } else {
                break;
            }
        }

        i = row;
        j = column;
        while (i > 0 && gameBoard[i][j].getCellContent() == CellContent.OPEN) {
            i--;
            if (gameBoard[i][j].getCellType() == CellType.UNPROBED) {
                gameBoard[i][j].setCellType(CellType.PROBED);
                probeOpenNeighborCells(i, j);
            } else {
                break;
            }
        }

        i = row;
        j = column;
        while (i < n1 - 1 && gameBoard[i][j].getCellContent() == CellContent.OPEN) {
            i++;
            if (gameBoard[i][j].getCellType() == CellType.UNPROBED) {
                gameBoard[i][j].setCellType(CellType.PROBED);
                probeOpenNeighborCells(i, j);
            } else {
                break;
            }
        }

        i = row;
        j = column;
        while (i > 0 && j > 0 && gameBoard[i][j].getCellContent() == CellContent.OPEN) {
            i--;
            j--;
            if (gameBoard[i][j].getCellType() == CellType.UNPROBED) {
                gameBoard[i][j].setCellType(CellType.PROBED);
                probeOpenNeighborCells(i, j);
            } else {
                break;
            }
        }

        i = row;
        j = column;
        while (i < n1 - 1 && j > 0 && gameBoard[i][j].getCellContent() == CellContent.OPEN) {
            i++;
            j--;
            if (gameBoard[i][j].getCellType() == CellType.UNPROBED) {
                gameBoard[i][j].setCellType(CellType.PROBED);
                probeOpenNeighborCells(i, j);
            } else {
                break;
            }
        }

        i = row;
        j = column;
        while (i > 0 && j < n2 - 1 && gameBoard[i][j].getCellContent() == CellContent.OPEN) {
            i--;
            j++;
            if (gameBoard[i][j].getCellType() == CellType.UNPROBED) {
                gameBoard[i][j].setCellType(CellType.PROBED);
                probeOpenNeighborCells(i, j);
            } else {
                break;
            }
        }

        i = row;
        j = column;
        while (i < n1 - 1 && j < n2 - 1 && gameBoard[i][j].getCellContent() == CellContent.OPEN) {
            i++;
            j++;
            if (gameBoard[i][j].getCellType() == CellType.UNPROBED) {
                gameBoard[i][j].setCellType(CellType.PROBED);
                probeOpenNeighborCells(i, j);
            } else {
                break;
            }
        }

    }

    // Check for mine cells or safe cells.
    public Cell getCellToProbeOrFlag(CNFClause KB, AiType aiType) {
        // First, randomize the array indices.
        List<Integer> is = new ArrayList<>();
        for (int i = 0; i < this.getNumOfRows(); i++) {
            is.add(i);
        }
        Collections.shuffle(is);

        List<Integer> js = new ArrayList<>();
        for (int j = 0; j < this.getNumOfColumns(); j++) {
            js.add(j);
        }
        Collections.shuffle(js);

        // Iterate the array randomly.
        for (int i : is) {
            for (int j : js) {
                Cell currentCell = this.getGameBoard()[i][j];
                if (currentCell.getCellType() == CellType.UNPROBED) {
                    int number = i * this.getNumOfColumns() + j;

                    // A mine certainly exists on (i, j).
                    Literal Xk = new Literal("X" + number, false);

                    // A mine certainly does not exist on (i, j).
                    Literal notXk = new Literal("X" + number, true);

                    if (KB.containsLiteral(Xk)) {
                        // System.out.println("Extracted literal: X" + number);
                        Cell cell = new Cell(currentCell);
                        cell.setCellType(CellType.FLAGGED);
                        return cell;
                    } else if (KB.containsLiteral(notXk)) {
                        // System.out.println("Extracted literal: notX" + number);
                        Cell cell = new Cell(currentCell);
                        cell.setCellType(CellType.PROBED);
                        return cell;
                    }
                }
            }
        }

        if (aiType == AiType.PL_RESOLUTION_AI) {
            // Iterate the array randomly.
            Collections.shuffle(is);
            Collections.shuffle(js);
            for (int i : is) {
                for (int j : js) {
                    Cell currentCell = this.getGameBoard()[i][j];
                    List<Cell> probedNeighborCells = this.getNeighborsOfGivenCellType(currentCell, CellType.PROBED);
                    // Check only the UNRPOBED cells that have at least one PROBED neighbor cell.
                    if (currentCell.getCellType() == CellType.UNPROBED
                            && probedNeighborCells.size() > 0) {
                        int number = i * this.getNumOfColumns() + j;

                        // A mine certainly exists on (i, j).
                        Literal Xk = new Literal("X" + number, false);

                        // A mine certainly does not exist on (i, j).
                        // Literal notXk = new Literal("X" + number, true);

                        // We run the PL resolution algorithm to determine if the literal
                        // "Xk" or "notXk" can be inferred from our Knowledge Base.
                        // System.out.println("Running parallel PL Resolution for " + Xk + " and " + notXk + "...");
                        PLResolutionResult plResolutionResult = PLResolution.PL_Resolution_Parallel(KB, Xk);

                        // if (PLResolution.PL_Resolution(KB, Xk)) {  // Comment this. It is slow!
                        if (plResolutionResult == PLResolutionResult.LITERAL_A) {
                            System.out.println("Extracted literal with PL resolution: X" + number);
                            Cell cell = new Cell(this.getGameBoard()[i][j]);
                            cell.setCellType(CellType.FLAGGED);
                            return cell;
                            // } else if (PLResolution.PL_Resolution(KB, notXk)) {  // Comment this. It is slow!
                        } else if (plResolutionResult == PLResolutionResult.LITERAL_NOT_A) {
                            System.out.println("Extracted literal with PL resolution: notX" + number);
                            Cell cell = new Cell(this.getGameBoard()[i][j]);
                            cell.setCellType(CellType.PROBED);
                            return cell;
                        }

                    }
                }
            }

        }

        return null;
    }


    // It constructs the CNF sub clauses that are produced from the new PROBED cells
    // and add them to the Knowledge Base (KB) CNFClause.
    // "Xk" is a literal that means that a mine certainly exists in the k-th cell.
    // "notXk" is a literal that means that the k-th cell is certainly safe.
    public void constructKnowledgeBase(CNFClause KB, AiType aiType) {

        /* Special cases. */

        // If the remaining number of flags is 0, then all the rest UNPROBED cells are safe to probe.
        if (this.getNumOfRemainingFlags() == 0) {
            List<Cell> unprobedCells = this.getAllCellsOfGivenType(CellType.UNPROBED);
            for (Cell unprobedSafeCell : unprobedCells) {
                // System.out.println("Special Case (0 flags remaining)");
                addCellLiteralToKB(KB, unprobedSafeCell, true);
            }
            return;
        }
        // If the remaining number of flags is equal to the unprobed cells, then all the rest UNPROBED cells certainly contain a mine.
        else if (this.getNumOfRemainingFlags() == this.countNumberOfCellsOfGivenType(CellType.UNPROBED)) {
            List<Cell> unprobedCells = this.getAllCellsOfGivenType(CellType.UNPROBED);
            for (Cell unprobedMineCell : unprobedCells) {
                // System.out.println("Special Case (remaining flags are equal to the unprobed cells)");
                addCellLiteralToKB(KB, unprobedMineCell, false);
            }
            return;
        }

        // These variables are used when we have only 1 flag left, and we are not sure
        // which cell to flag.
        Cell commonNeighbor = null;
        List<Cell> allUnprobedNeighborCells = new ArrayList<>();
        List<Cell> previousUnprobedNeighborCells = new ArrayList<>();

        for (int i = 0; i < this.getNumOfRows(); i++) {
            for (int j = 0; j < this.getNumOfColumns(); j++) {
                // System.out.println("Setting literals for i: " + i + ", j: " + j);

                Cell currentCell = this.getGameBoard()[i][j];

                List<Cell> unprobedNeighborCells = this.getNeighborsOfGivenCellType(currentCell, CellType.UNPROBED);
                List<Cell> flaggedNeighborCells = this.getNeighborsOfGivenCellType(currentCell, CellType.FLAGGED);

                // Check only the RPOBED cells that contain a number and that have UNRPOBED neighbor cells.
                if (unprobedNeighborCells.size() != 0
                        && currentCell.getCellType() == CellType.PROBED
                        && currentCell.getCellContent() == CellContent.NUMBER) {

                    // If the remaining number of flags is 1 and we can't find for sure the cell to flag,
                    // we search for a common UNPROBED neighbor between the cells that have un-flagged mine neighbor cells.
                    if (currentCell.getCellContent() == CellContent.NUMBER && this.getNumOfRemainingFlags() == 1) {
                        /* Special case. */
                        if (currentCell.getValue() != flaggedNeighborCells.size()) {
                            allUnprobedNeighborCells = Utilities.union(allUnprobedNeighborCells, unprobedNeighborCells);
                            // Find the common elements.
                            previousUnprobedNeighborCells.retainAll(unprobedNeighborCells);
                            if (previousUnprobedNeighborCells.size() == 1) {
                                // Return the common neighbor.
                                commonNeighbor = unprobedNeighborCells.get(0);
                                // System.out.println("Special Case (1 remaining flag and this is the common neighbor)");
                                // Add the common mine neighbor to KB.
                                addCellLiteralToKB(KB, commonNeighbor, false);
                                i = 1000;
                                j = 1000;
                            }
                            previousUnprobedNeighborCells = unprobedNeighborCells;
                        }
                    } else {
                        constructCNFSubClausesForNeighborCells(KB, currentCell, unprobedNeighborCells,
                                flaggedNeighborCells, aiType);
                    }
                }

            }
        }

        if (this.getNumOfRemainingFlags() == 1 && commonNeighbor != null) {
            for (Cell unprobedNeighborCell : allUnprobedNeighborCells) {
                if (unprobedNeighborCell.getCellType() == CellType.UNPROBED
                        && commonNeighbor.getRow() != unprobedNeighborCell.getRow()
                        && commonNeighbor.getColumn() != unprobedNeighborCell.getColumn()) {
                    // System.out.println("Special Case (1 remaining flag and this is NOT the common neighbor)");
                    // Add the UNPROBED cell to the KB as a safe cell.
                    addCellLiteralToKB(KB, unprobedNeighborCell, true);
                }
            }
        }

    }


    // Here are the cases that determine if the neighbors of a cell have a mine or not.
    public void constructCNFSubClausesForNeighborCells(CNFClause KB, Cell currentCell, List<Cell> unprobedNeighborCells,
                                                       List<Cell> flaggedNeighborCells, AiType aiType) {
        int cellValue = currentCell.getValue();

        boolean minesExist = (unprobedNeighborCells.size() + flaggedNeighborCells.size() == cellValue)
                && flaggedNeighborCells.size() != cellValue;

        // Set the literals for the mine cells.
        if (minesExist) {
            for (Cell unprobedNeighborCell : unprobedNeighborCells) {
                // It also sets the mine probabilities of the PROBED cell's UNRPOBED neighbor cells equal to: 1
                addCellLiteralToKB(KB, unprobedNeighborCell, false);
            }
        }

        // Set the literals for the safe cells.
        else if (flaggedNeighborCells.size() == cellValue) {
            for (Cell unprobedNeighborCell : unprobedNeighborCells) {
                // It also sets the mine probabilities of the PROBED cell's UNRPOBED neighbor cells equal to: 0
                addCellLiteralToKB(KB, unprobedNeighborCell, true);
            }
        }

        // If we are unsure about which unprobed neighbor cells contain a mine or not,
        // we add in the KB a CNF sub-clause with all the UNPROBED neighbor cells.
        else if (aiType == AiType.PL_RESOLUTION_AI) {
            CNFSubClause subClause = new CNFSubClause();
            for (Cell unprobedNeighborCell : unprobedNeighborCells) {
                int row = unprobedNeighborCell.getRow();
                int column = unprobedNeighborCell.getColumn();
                int number = row * this.getNumOfColumns() + column;
                String literalName = "X" + number;
                Literal Xk = new Literal(literalName, false);
                subClause.getLiterals().add(Xk);

                // Then, set the mine probabilities of the PROBED cell's UNRPOBED neighbor cells equal to:
                // (cellValue - flaggedNeighborCells.size()) / unprobedNeighborCells.size()
                this.getMineProbabilities()[row][column] = (double) (cellValue - flaggedNeighborCells.size())
                        / unprobedNeighborCells.size();
            }
            KB.getSubclauses().add(subClause);
        }
    }

    public void addCellLiteralToKB(CNFClause KB, Cell cell, boolean negation) {
        int row = cell.getRow();
        int column = cell.getColumn();
        int number = row * this.getNumOfColumns() + column;
        String literalName = "X" + number;
        Literal Xk = new Literal(literalName, negation);

        if (!KB.containsLiteral(Xk)) {
			/*
			if (negation) {
				System.out.println("Adding cell to KB as a safe cell to probe...");
			} else {
				System.out.println("Adding cell to KB as a mine cell...");
			}
			*/

            CNFSubClause subClause = new CNFSubClause();
            subClause.getLiterals().add(Xk);
            KB.getSubclauses().add(subClause);

            if (negation) {  // NO MINE
                this.getMineProbabilities()[row][column] = 0;
            } else {  // MINE
                this.getMineProbabilities()[row][column] = 1;
            }
        }
    }

    public void updateMineProbabilities() {
        List<Cell> unprobedCells = this.getCellsOfGivenCellType(CellType.UNPROBED);

        // Set the mine probability of all UNRPOBED cells equal to: "numOfRemainingFlags / unprobedCells.size()"
        // and the mine probability  of all FLAGGED cells equal to "1".
        for (int i = 0; i < this.getNumOfRows(); i++) {
            for (int j = 0; j < this.getNumOfColumns(); j++) {
                Cell currentCell = this.getGameBoard()[i][j];
                if (currentCell.getCellType() == CellType.UNPROBED) {
                    this.getMineProbabilities()[i][j] = (double) this.getNumOfRemainingFlags() / unprobedCells.size();
                } else if (currentCell.getCellType() == CellType.FLAGGED) {
                    this.getMineProbabilities()[i][j] = 1;
                }
            }
        }

    }

    public boolean checkForWin() {
        win = false;

        if (landedOnMine || timeUp || numOfRemainingFlags != 0)
            return false;

        for (int i = 0; i < numOfRows; i++) {
            for (int j = 0; j < numOfColumns; j++) {
                if (gameBoard[i][j].getCellType() != CellType.PROBED
                        && gameBoard[i][j].getCellType() != CellType.FLAGGED) {
                    return false;
                }
            }
        }
        win = true;

        return true;
    }

    /*
     * A state is terminal if there is a win or lose condition.
     */
    public boolean isTerminalState() {
        return landedOnMine || timeUp || win;
    }

    public List<Cell> getCellsOfGivenCellType(CellType cellType) {
        List<Cell> unprobedCells = new ArrayList<>();
        for (int i = 0; i < numOfRows; i++) {
            for (int j = 0; j < numOfColumns; j++) {
                if (gameBoard[i][j].getCellType() == cellType) {
                    unprobedCells.add(gameBoard[i][j]);
                }
            }
        }
        return unprobedCells;
    }

    public List<Cell> getUnprobedCellsWithLowestMineProbs() {
        List<Cell> unprobedCellsWithLowestMineProbs = new ArrayList<>();
        double lowestMineProbability = 1;

        for (int i = 0; i < numOfRows; i++) {
            for (int j = 0; j < numOfColumns; j++) {
                Cell currentCell = gameBoard[i][j];
                if (currentCell.getCellType() == CellType.UNPROBED) {
                    double cellMineProb = mineProbabilities[i][j];
                    if (cellMineProb <= lowestMineProbability) {
                        unprobedCellsWithLowestMineProbs.add(currentCell);
                        lowestMineProbability = cellMineProb;
                    }
                }
            }
        }
        return unprobedCellsWithLowestMineProbs;
    }

    public List<Cell> getAllCellsOfGivenType(CellType cellType) {
        List<Cell> cellsOfGivenType = new ArrayList<>();

        for (int i = 0; i < numOfRows; i++) {
            for (int j = 0; j < numOfColumns; j++) {
                Cell currentCell = gameBoard[i][j];
                if (currentCell.getCellType() == cellType) {
                    cellsOfGivenType.add(currentCell);
                }
            }
        }
        return cellsOfGivenType;
    }

    public int countNumberOfCellsOfGivenType(CellType cellType) {
        int numOfFlags = 0;

        for (int i = 0; i < numOfRows; i++) {
            for (int j = 0; j < numOfColumns; j++) {
                if (gameBoard[i][j].getCellType() == cellType) {
                    numOfFlags++;
                }
            }
        }
        return numOfFlags;
    }

    public List<Cell> getNeighborsOfGivenCellType(Cell cell, CellType cellType) {
        List<Cell> neighborCells = new ArrayList<>();

        int row = cell.getRow();
        int column = cell.getColumn();

        /* |-|-|-|
         * |*|x|-|
         * |-|-|-| */
        if (column > 0 && gameBoard[row][column - 1].getCellType() == cellType) {
            neighborCells.add(gameBoard[row][column - 1]);
        }

        /* |-|-|-|
         * |-|x|*|
         * |-|-|-| */
        if (column < numOfColumns - 1 && gameBoard[row][column + 1].getCellType() == cellType) {
            neighborCells.add(gameBoard[row][column + 1]);
        }

        /* |-|-|-|
         * |-|x|-|
         * |-|*|-| */
        if (row > 0 && gameBoard[row - 1][column].getCellType() == cellType) {
            neighborCells.add(gameBoard[row - 1][column]);
        }

        /* |-|*|-|
         * |-|x|-|
         * |-|-|-| */
        if (row < numOfRows - 1 && gameBoard[row + 1][column].getCellType() == cellType) {
            neighborCells.add(gameBoard[row + 1][column]);
        }

        /* |-|-|-|
         * |-|x|-|
         * |*|-|-| */
        if (row > 0 && column > 0 && gameBoard[row - 1][column - 1].getCellType() == cellType) {
            neighborCells.add(gameBoard[row - 1][column - 1]);
        }

        /* |*|-|-|
         * |-|x|-|
         * |-|-|-| */
        if (row < numOfRows - 1 && column > 0 && gameBoard[row + 1][column - 1].getCellType() == cellType) {
            neighborCells.add(gameBoard[row + 1][column - 1]);
        }

        /* |-|-|-|
         * |-|x|-|
         * |-|-|*| */
        if (row > 0 && column < numOfColumns - 1 && gameBoard[row - 1][column + 1].getCellType() == cellType) {
            neighborCells.add(gameBoard[row - 1][column + 1]);
        }

        /* |-|-|*|
         * |-|x|-|
         * |-|-|-| */
        if (row < numOfRows - 1 && column < numOfColumns - 1 && gameBoard[row + 1][column + 1].getCellType() == cellType) {
            neighborCells.add(gameBoard[row + 1][column + 1]);
        }

        return neighborCells;
    }

    public List<Cell> getNeighborsOfGivenCellContent(Cell cell, CellContent cellContent) {
        List<Cell> neighborCells = new ArrayList<>();

        int row = cell.getRow();
        int column = cell.getColumn();

        /* |-|-|-|
         * |*|x|-|
         * |-|-|-| */
        if (column > 0 && gameBoard[row][column - 1].getCellContent() == cellContent) {
            neighborCells.add(gameBoard[row][column - 1]);
        }

        /* |-|-|-|
         * |-|x|*|
         * |-|-|-| */
        if (column < numOfColumns - 1 && gameBoard[row][column + 1].getCellContent() == cellContent) {
            neighborCells.add(gameBoard[row][column + 1]);
        }

        /* |-|-|-|
         * |-|x|-|
         * |-|*|-| */
        if (row > 0 && gameBoard[row - 1][column].getCellContent() == cellContent) {
            neighborCells.add(gameBoard[row - 1][column]);
        }

        /* |-|*|-|
         * |-|x|-|
         * |-|-|-| */
        if (row < numOfRows - 1 && gameBoard[row + 1][column].getCellContent() == cellContent) {
            neighborCells.add(gameBoard[row + 1][column]);
        }

        /* |-|-|-|
         * |-|x|-|
         * |*|-|-| */
        if (row > 0 && column > 0 && gameBoard[row - 1][column - 1].getCellContent() == cellContent) {
            neighborCells.add(gameBoard[row - 1][column - 1]);
        }

        /* |*|-|-|
         * |-|x|-|
         * |-|-|-| */
        if (row < numOfRows - 1 && column > 0 && gameBoard[row + 1][column - 1].getCellContent() == cellContent) {
            neighborCells.add(gameBoard[row + 1][column - 1]);
        }

        /* |-|-|-|
         * |-|x|-|
         * |-|-|*| */
        if (row > 0 && column < numOfColumns - 1 && gameBoard[row - 1][column + 1].getCellContent() == cellContent) {
            neighborCells.add(gameBoard[row - 1][column + 1]);
        }

        /* |-|-|*|
         * |-|x|-|
         * |-|-|-| */
        if (row < numOfRows - 1 && column < numOfColumns - 1 && gameBoard[row + 1][column + 1].getCellContent() == cellContent) {
            neighborCells.add(gameBoard[row + 1][column + 1]);
        }

        return neighborCells;
    }

    public Move getLastMove() {
        return lastMove;
    }

    public void setLastMove(Move move) {
        this.lastMove.setRow(move.getRow());
        this.lastMove.setColumn(move.getColumn());
    }

    public Cell[][] getGameBoard() {
        return gameBoard;
    }

    public void setGameBoard(Cell[][] otherGameBoard) {
        int n1 = otherGameBoard.length;
        int n2 = otherGameBoard[0].length;
        this.gameBoard = new Cell[n1][n2];
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                this.gameBoard[i][j] = new Cell(otherGameBoard[i][j]);
            }
        }
    }

    public int getNumOfRows() {
        return numOfRows;
    }

    public int getNumOfColumns() {
        return numOfColumns;
    }

    public int getNumOfMines() {
        return numOfMines;
    }

    public int getNumOfRemainingFlags() {
        return numOfRemainingFlags;
    }

    public void setNumOfRemainingFlags(int numOfRemainingFlags) {
        this.numOfRemainingFlags = numOfRemainingFlags;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }

    public boolean hasLandedOnMine() {
        return landedOnMine;
    }

    public void setLandedOnMine(boolean landedOnMine) {
        this.landedOnMine = landedOnMine;
    }

    public boolean isTimeUp() {
        return timeUp;
    }

    public void setTimeUp(boolean timeUp) {
        this.timeUp = timeUp;
    }

    public boolean isWin() {
        return win;
    }

    public void setWin(boolean win) {
        this.win = win;
    }

    public double[][] getMineProbabilities() {
        return mineProbabilities;
    }

    public void setMineProbabilities(double[][] mineProbabilities) {
        this.mineProbabilities = mineProbabilities;
    }

    @Override
    public String toString() {
        return getMinesweeperBoardString(gameBoard);
    }

}
