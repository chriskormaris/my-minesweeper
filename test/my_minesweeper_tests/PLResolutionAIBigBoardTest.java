package my_minesweeper_tests;

import org.junit.jupiter.api.Test;

import enumerations.PlayerType;
import minesweeper_gui.MinesweeperGUI;
import utilities.Constants;


class PLResolutionAIBigBoardTest {

	@Test
	public void testCustomMineSweeper() {
		String title = "PL Resolution AI Test (16x30 MineSweeper)";
		
		@SuppressWarnings("unused")
		MinesweeperGUI msg = new MinesweeperGUI(title);
		
		MinesweeperGUI.newGameParameters.numOfRows = 16;
		MinesweeperGUI.newGameParameters.numOfColumns = 30;
		MinesweeperGUI.newGameParameters.cellPixelSize = Constants.SMALL_CELL_PIXEL_SIZE;
		MinesweeperGUI.newGameParameters.numOfMines = 50;
		MinesweeperGUI.newGameParameters.playerType = PlayerType.PL_RESOLUTION_AI;
		// MinesweeperGUI.newGameParameters.playerType = PlayerType.FAST_AI;
		
		MinesweeperGUI.startNewGame();
		
		System.out.println("MineSweeper game board\n");
		System.out.println(MinesweeperGUI.minesweeperBoard);
		
		System.out.println("*****************************");
		System.out.println();
		
		while (true);

	}

}
