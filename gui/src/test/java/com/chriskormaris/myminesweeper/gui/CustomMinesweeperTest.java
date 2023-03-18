package com.chriskormaris.myminesweeper.gui;

import com.chriskormaris.myminesweeper.api.board.Square;
import com.chriskormaris.myminesweeper.api.enumeration.SquareContent;
import com.chriskormaris.myminesweeper.api.enumeration.SquareType;
import org.junit.jupiter.api.Test;


public class CustomMinesweeperTest {

	@Test
	public void testCustomMineSweeper() {
		String title = "Custom Minesweeper";

		GUI gui = new GUI(title);

		int n1 = gui.gameParameters.getNumOfRows();
		int n2 = gui.gameParameters.getNumOfColumns();
		for (int i = 0; i < n1; i++) {
			for (int j = 0; j < n2; j++) {
				gui.minesweeperBoard.getGameBoard()[i][j] = new Square(
						i,
						j,
						SquareContent.OPEN,
						0,
						SquareType.UNPROBED
				);
			}
		}

		/* This will be the custom MineSweeper:
		 *        0  1  2  3  4  5  6  7  8  9
		 *	   0| 0| 0| 1| 1| 1| 0| 0| 0| 0| 0| 0
		 *	   1| 1| 1| 2| *| 1| 0| 0| 0| 0| 0| 1
		 *	   2| 2| *| 2| 2| 2| 1| 0| 1| 1| 1| 2
		 *	   3| *| 2| 2| 2| *| 1| 0| 1| *| 1| 3
		 *	   4| 1| 1| 1| *| 2| 2| 1| 2| 1| 1| 4
		 *	   5| 0| 0| 1| 1| 1| 1| *| 2| 1| 0| 5
		 *	   6| 0| 0| 0| 0| 0| 1| 2| *| 1| 0| 6
		 *	   7| 0| 1| 1| 1| 0| 0| 1| 1| 1| 0| 7
		 *	   8| 0| 1| *| 2| 1| 0| 0| 0| 0| 0| 8
		 *	   9| 0| 1| 2| *| 1| 0| 0| 0| 0| 0| 9
		 *	      0  1  2  3  4  5  6  7  8  9
		 */
		gui.minesweeperBoard.getGameBoard()[1][3] = new Square(1, 3, SquareContent.MINE, -1, SquareType.UNPROBED);
		gui.minesweeperBoard.getGameBoard()[2][1] = new Square(2, 1, SquareContent.MINE, -1, SquareType.UNPROBED);
		gui.minesweeperBoard.getGameBoard()[3][0] = new Square(3, 0, SquareContent.MINE, -1, SquareType.UNPROBED);
		gui.minesweeperBoard.getGameBoard()[3][4] = new Square(3, 4, SquareContent.MINE, -1, SquareType.UNPROBED);
		gui.minesweeperBoard.getGameBoard()[3][8] = new Square(3, 8, SquareContent.MINE, -1, SquareType.UNPROBED);
		gui.minesweeperBoard.getGameBoard()[4][3] = new Square(4, 3, SquareContent.MINE, -1, SquareType.UNPROBED);
		gui.minesweeperBoard.getGameBoard()[5][6] = new Square(5, 6, SquareContent.MINE, -1, SquareType.UNPROBED);
		gui.minesweeperBoard.getGameBoard()[6][7] = new Square(6, 7, SquareContent.MINE, -1, SquareType.UNPROBED);
		gui.minesweeperBoard.getGameBoard()[8][2] = new Square(8, 2, SquareContent.MINE, -1, SquareType.UNPROBED);
		gui.minesweeperBoard.getGameBoard()[9][3] = new Square(9, 3, SquareContent.MINE, -1, SquareType.UNPROBED);

		gui.minesweeperBoard.addNumbers();

		System.out.println("MineSweeper game board\n");
		System.out.println(gui.minesweeperBoard);

		System.out.println("*****************************");
		System.out.println();

		while (true) ;
	}

}
