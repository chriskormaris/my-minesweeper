package com.chriskormaris.myminesweeper.gui;

import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import com.chriskormaris.myminesweeper.api.enumeration.PlayerType;
import com.chriskormaris.myminesweeper.gui.util.GuiConstants;
import org.junit.jupiter.api.Test;


public class PLResolutionAIBigBoardTest {

	@Test
	public void testCustomMineSweeper() {
		String title = "PL Resolution AI Test (16x30 Minesweeper)";

		GUI gui = new GUI(title);

		gui.newGameParameters.setNumOfRows(16);
		gui.newGameParameters.setNumOfColumns(30);
		gui.newGameParameters.setSquarePixelSize(GuiConstants.SMALL_SQUARE_PIXEL_SIZE);
		gui.newGameParameters.setNumOfMines(50);
		gui.newGameParameters.setPlayerType(PlayerType.CNF_AI);
		// gui.newGameParameters.setAiType(AiType.FAST_AI);
		gui.newGameParameters.setAiType(AiType.PL_RESOLUTION_AI);

		gui.startNewGame();

		System.out.println("MineSweeper game board\n");
		System.out.println(gui.minesweeperBoard);

		System.out.println("*****************************");
		System.out.println();

		while (true) ;
	}

}
