package com.chriskormaris.myminesweeper.gui;

import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import com.chriskormaris.myminesweeper.api.enumeration.PlayerType;
import com.chriskormaris.myminesweeper.gui.util.GuiConstants;
import org.junit.jupiter.api.Test;


public class PLResolutionAIBigBoardTest {

	@Test
	public void testCustomMineSweeper() {
		String title = "PL Resolution AI Test (16x30 MineSweeper)";

		@SuppressWarnings("unused")
		GUI msg = new GUI(title);

		GUI.newGameParameters.setNumOfRows(16);
		GUI.newGameParameters.setNumOfColumns(30);
		GUI.newGameParameters.setSquarePixelSize(GuiConstants.SMALL_SQUARE_PIXEL_SIZE);
		GUI.newGameParameters.setNumOfMines(50);
		GUI.newGameParameters.setPlayerType(PlayerType.CNF_AI);
		// MinesweeperGUI.newGameParameters.setAiType(AiType.FAST_AI);
		GUI.newGameParameters.setAiType(AiType.PL_RESOLUTION_AI);

		GUI.startNewGame();

		System.out.println("MineSweeper game board\n");
		System.out.println(GUI.minesweeperBoard);

		System.out.println("*****************************");
		System.out.println();

		while (true) ;
	}

}
