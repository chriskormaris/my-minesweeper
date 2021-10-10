package my_minesweeper_tests;

import org.junit.jupiter.api.Test;

import com.chriskormaris.myminesweeper.api.enumeration.CellContent;
import com.chriskormaris.myminesweeper.api.enumeration.CellType;
import com.chriskormaris.myminesweeper.api.minesweeper.Cell;
import com.chriskormaris.myminesweeper.gui.MinesweeperGUI;


class CustomMinesweeperTest {

    @Test
    public void testCustomMineSweeper() {
        String title = "Custom MineSweeper";

        @SuppressWarnings("unused")
        MinesweeperGUI msg = new MinesweeperGUI(title);

        int n1 = MinesweeperGUI.gameParameters.getNumOfRows();
        int n2 = MinesweeperGUI.gameParameters.getNumOfColumns();
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                MinesweeperGUI.minesweeperBoard.getGameBoard()[i][j] = new Cell(i, j, CellContent.OPEN, 0, CellType.UNPROBED);
            }
        }

        /* This will be the custom MineSweeper:
         *        0  1  2  3  4  5  6  7  8  9
         *	   9| 0| 1| 2| *| 1| 0| 0| 0| 0| 0| 9
         *	   8| 0| 1| *| 2| 1| 0| 0| 0| 0| 0| 8
         *	   7| 0| 1| 1| 1| 0| 0| 1| 1| 1| 0| 7
         *	   6| 0| 0| 0| 0| 0| 1| 2| *| 1| 0| 6
         *	   5| 0| 0| 1| 1| 1| 1| *| 2| 1| 0| 5
         *	   4| 1| 1| 1| *| 2| 2| 1| 2| 1| 1| 4
         *	   3| *| 2| 2| 2| *| 1| 0| 1| *| 1| 3
         *	   2| 2| *| 2| 2| 2| 1| 0| 1| 1| 1| 2
         *	   1| 1| 1| 2| *| 1| 0| 0| 0| 0| 0| 1
         *	   0| 0| 0| 1| 1| 1| 0| 0| 0| 0| 0| 0
         *	      0  1  2  3  4  5  6  7  8  9
         */
        MinesweeperGUI.minesweeperBoard.getGameBoard()[1][3] = new Cell(1, 3, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[2][1] = new Cell(2, 1, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[3][0] = new Cell(3, 0, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[3][4] = new Cell(3, 4, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[3][8] = new Cell(3, 8, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[4][3] = new Cell(4, 3, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[5][6] = new Cell(5, 6, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[6][7] = new Cell(6, 7, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[8][2] = new Cell(8, 2, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[9][3] = new Cell(9, 3, CellContent.MINE, -1, CellType.UNPROBED);

        MinesweeperGUI.minesweeperBoard.addNumbers();

        System.out.println("MineSweeper game board\n");
        System.out.println(MinesweeperGUI.minesweeperBoard);

        System.out.println("*****************************");
        System.out.println();

        while (true) ;
    }

}
