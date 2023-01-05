package my_minesweeper_tests;

import com.chriskormaris.myminesweeper.api.board.Square;
import com.chriskormaris.myminesweeper.api.enumeration.SquareContent;
import com.chriskormaris.myminesweeper.api.enumeration.SquareType;
import com.chriskormaris.myminesweeper.gui.MinesweeperGUI;
import org.junit.Test;


public class CustomMinesweeperTest {

	@Test
	public void testCustomMineSweeper() {
		String title = "Custom MineSweeper";

		@SuppressWarnings("unused")
		MinesweeperGUI msg = new MinesweeperGUI(title);

		int n1 = MinesweeperGUI.gameParameters.getNumOfRows();
		int n2 = MinesweeperGUI.gameParameters.getNumOfColumns();
		for (int i = 0; i < n1; i++) {
			for (int j = 0; j < n2; j++) {
				MinesweeperGUI.minesweeperBoard.getGameBoard()[i][j] = new Square(i, j, SquareContent.OPEN, 0, SquareType.UNPROBED);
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
		MinesweeperGUI.minesweeperBoard.getGameBoard()[1][3] = new Square(1, 3, SquareContent.MINE, -1, SquareType.UNPROBED);
		MinesweeperGUI.minesweeperBoard.getGameBoard()[2][1] = new Square(2, 1, SquareContent.MINE, -1, SquareType.UNPROBED);
		MinesweeperGUI.minesweeperBoard.getGameBoard()[3][0] = new Square(3, 0, SquareContent.MINE, -1, SquareType.UNPROBED);
		MinesweeperGUI.minesweeperBoard.getGameBoard()[3][4] = new Square(3, 4, SquareContent.MINE, -1, SquareType.UNPROBED);
		MinesweeperGUI.minesweeperBoard.getGameBoard()[3][8] = new Square(3, 8, SquareContent.MINE, -1, SquareType.UNPROBED);
		MinesweeperGUI.minesweeperBoard.getGameBoard()[4][3] = new Square(4, 3, SquareContent.MINE, -1, SquareType.UNPROBED);
		MinesweeperGUI.minesweeperBoard.getGameBoard()[5][6] = new Square(5, 6, SquareContent.MINE, -1, SquareType.UNPROBED);
		MinesweeperGUI.minesweeperBoard.getGameBoard()[6][7] = new Square(6, 7, SquareContent.MINE, -1, SquareType.UNPROBED);
		MinesweeperGUI.minesweeperBoard.getGameBoard()[8][2] = new Square(8, 2, SquareContent.MINE, -1, SquareType.UNPROBED);
		MinesweeperGUI.minesweeperBoard.getGameBoard()[9][3] = new Square(9, 3, SquareContent.MINE, -1, SquareType.UNPROBED);

		MinesweeperGUI.minesweeperBoard.addNumbers();

		System.out.println("MineSweeper game board\n");
		System.out.println(MinesweeperGUI.minesweeperBoard);

		System.out.println("*****************************");
		System.out.println();

		while (true) ;
	}

}
