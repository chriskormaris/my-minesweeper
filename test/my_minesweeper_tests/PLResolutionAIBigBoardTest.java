package my_minesweeper_tests;

import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import com.chriskormaris.myminesweeper.gui.utility.GuiConstants;
import org.junit.jupiter.api.Test;

import com.chriskormaris.myminesweeper.api.enumeration.PlayerType;
import com.chriskormaris.myminesweeper.gui.MinesweeperGUI;


class PLResolutionAIBigBoardTest {

    @Test
    public void testCustomMineSweeper() {
        String title = "PL Resolution AI Test (16x30 MineSweeper)";

        @SuppressWarnings("unused")
        MinesweeperGUI msg = new MinesweeperGUI(title);

        MinesweeperGUI.newGameParameters.setNumOfRows(16);
        MinesweeperGUI.newGameParameters.setNumOfColumns(30);
        MinesweeperGUI.newGameParameters.setCellPixelSize(GuiConstants.SMALL_CELL_PIXEL_SIZE);
        MinesweeperGUI.newGameParameters.setNumOfMines(50);
        MinesweeperGUI.newGameParameters.setPlayerType(PlayerType.CNF_AI);
        MinesweeperGUI.newGameParameters.setAiType(AiType.PL_RESOLUTION_AI);
        // MinesweeperGUI.newGameParameters.setAiType(AiType.FAST_AI);

        MinesweeperGUI.startNewGame();

        System.out.println("MineSweeper game board\n");
        System.out.println(MinesweeperGUI.minesweeperBoard);

        System.out.println("*****************************");
        System.out.println();

        while (true) ;
    }

}
