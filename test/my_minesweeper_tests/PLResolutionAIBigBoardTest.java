package my_minesweeper_tests;

import org.junit.jupiter.api.Test;

import enumeration.PlayerType;
import gui.MinesweeperGUI;
import utility.Constants;


class PLResolutionAIBigBoardTest {

    @Test
    public void testCustomMineSweeper() {
        String title = "PL Resolution AI Test (16x30 MineSweeper)";

        @SuppressWarnings("unused")
        MinesweeperGUI msg = new MinesweeperGUI(title);

        MinesweeperGUI.newGameParameters.setNumOfRows(16);
        MinesweeperGUI.newGameParameters.setNumOfColumns(30);
        MinesweeperGUI.newGameParameters.setCellPixelSize(Constants.SMALL_CELL_PIXEL_SIZE);
        MinesweeperGUI.newGameParameters.setNumOfMines(50);
        MinesweeperGUI.newGameParameters.setPlayerType(PlayerType.PL_RESOLUTION_AI);
        // MinesweeperGUI.newGameParameters.playerType = PlayerType.FAST_AI;

        MinesweeperGUI.startNewGame();

        System.out.println("MineSweeper game board\n");
        System.out.println(MinesweeperGUI.minesweeperBoard);

        System.out.println("*****************************");
        System.out.println();

        while (true) ;

    }

}
