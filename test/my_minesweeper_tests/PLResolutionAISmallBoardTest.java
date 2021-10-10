package my_minesweeper_tests;

import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import org.junit.jupiter.api.Test;

import com.chriskormaris.myminesweeper.api.enumeration.CellContent;
import com.chriskormaris.myminesweeper.api.enumeration.CellType;
import com.chriskormaris.myminesweeper.api.enumeration.PlayerType;
import com.chriskormaris.myminesweeper.api.minesweeper.Cell;
import com.chriskormaris.myminesweeper.gui.MinesweeperGUI;
// import utilities.Constants;


class PLResolutionAISmallBoardTest {

    @Test
    public void testCustomMineSweeper() {
        String title = "PL Resolution AI Test (10x10 MineSweeper)";

        @SuppressWarnings("unused")
        MinesweeperGUI msg = new MinesweeperGUI(title);

        int n1 = MinesweeperGUI.minesweeperBoard.getNumOfRows();
        int n2 = MinesweeperGUI.minesweeperBoard.getNumOfColumns();
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                MinesweeperGUI.minesweeperBoard.getGameBoard()[i][j] = new Cell(i, j, CellContent.OPEN, 0, CellType.UNPROBED);
            }
        }

        /* This will be the custom MineSweeper:
         *	     0  1  2  3  4  5  6  7  8  9
         *	  9| 0| 0| 1| *| 1| 0| 0| 1| 1| 1| 9
         *	  8| 0| 0| 1| 1| 1| 0| 1| 2| *| 2| 8
         *	  7| 0| 0| 0| 0| 0| 0| 2| *| 5| *| 7
         *	  6| 0| 0| 0| 0| 0| 1| 3| *| 4| *| 6
         *	  5| 0| 0| 1| 1| 1| 1| *| 2| 2| 1| 5
         *	  4| 0| 0| 1| *| 2| 2| 1| 1| 0| 0| 4
         *	  3| 1| 1| 2| 2| *| 1| 0| 0| 0| 0| 3
         *	  2| 1| *| 1| 1| 1| 1| 0| 0| 0| 0| 2
         *	  1| 1| 1| 1| 0| 0| 0| 0| 0| 0| 0| 1
         *	  0| 0| 0| 0| 0| 0| 0| 0| 0| 0| 0| 0
         *	     0  1  2  3  4  5  6  7  8  9
         */
        MinesweeperGUI.minesweeperBoard.getGameBoard()[2][1] = new Cell(2, 1, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[3][4] = new Cell(3, 4, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[4][3] = new Cell(4, 3, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[5][6] = new Cell(5, 6, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[6][7] = new Cell(6, 7, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[9][3] = new Cell(9, 3, CellContent.MINE, -1, CellType.UNPROBED);

        // If this is the last mine to be flagged, we will most likely use the common neighbor algorithm to find it.
        MinesweeperGUI.minesweeperBoard.getGameBoard()[8][8] = new Cell(8, 8, CellContent.MINE, -1, CellType.UNPROBED);

        MinesweeperGUI.minesweeperBoard.getGameBoard()[7][7] = new Cell(7, 7, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[7][9] = new Cell(7, 9, CellContent.MINE, -1, CellType.UNPROBED);
        MinesweeperGUI.minesweeperBoard.getGameBoard()[6][9] = new Cell(6, 9, CellContent.MINE, -1, CellType.UNPROBED);

        MinesweeperGUI.minesweeperBoard.addNumbers();

        MinesweeperGUI.gameParameters.setPlayerType(PlayerType.CNF_AI);
        MinesweeperGUI.gameParameters.setAiType(AiType.PL_RESOLUTION_AI);

        MinesweeperGUI.newGameParameters.setPlayerType(PlayerType.CNF_AI);
        MinesweeperGUI.newGameParameters.setAiType(AiType.PL_RESOLUTION_AI);

        MinesweeperGUI.playAsAi();

        System.out.println("MineSweeper game board\n");
        System.out.println(MinesweeperGUI.minesweeperBoard);

        System.out.println("*****************************");
        System.out.println();

        while (true) ;
    }

}
