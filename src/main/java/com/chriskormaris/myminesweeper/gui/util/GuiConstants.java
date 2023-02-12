package com.chriskormaris.myminesweeper.gui.util;

import java.awt.*;

public class GuiConstants {

	public static final String TITLE = "My Minesweeper Game";

	public static final String VERSION = "3.7.0";

	public static final String HUMAN_LANDED_ON_MINE_MESSAGE = "You lose! You landed on a mine! Start a new game?";
	public static final String AI_LANDED_ON_MINE_MESSAGE = "AI loses! It landed on a mine! Start a new game?";
	public static final String OUT_OF_TIME_MESSAGE = "You lose! You are out of time! Start a new game?";
	public static final String HUMAN_WINS_MESSAGE = "You win! You have flagged all the correct mines! " +
			"Start a new game?";
	public static final String AI_WINS_MESSAGE = "AI wins! All the correct mines have been flagged! Start a new game?";

	public static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();

	public static final int DEFAULT_HEIGHT = (int) SCREEN_SIZE.getHeight() - 40;
	public static final int DEFAULT_WIDTH = DEFAULT_HEIGHT + 40;
	public static final int WIDE_WIDTH = (int) SCREEN_SIZE.getWidth() - (int) SCREEN_SIZE.getWidth() / 4;

	public static final int BIG_SCREEN_SQUARE_PIXEL_SIZE = 64;
	public static final int SMALL_SCREEN_SQUARE_PIXEL_SIZE = 48;
	public static final int SMALL_SQUARE_PIXEL_SIZE = 24;

	public static final Color UNPROBED_SQUARE_COLOR = Color.GRAY;
	public static final Color PROBED_SQUARE_COLOR = Color.WHITE;
	// public static final Color SQUARE_BORDER_COLOR = Color.BLACK;

	public static final String IMG_PATH = "images/";

	public static final String MINE_IMG_PATH = IMG_PATH + "mine.png";
	public static final String FLAG_IMG_PATH = IMG_PATH + "flag.png";

	public static final String ICON_PATH = FLAG_IMG_PATH;
	public static final String QUESTION_MARK_IMG_PATH = IMG_PATH + "question-mark.png";

	public static final String ONE_IMG_PATH = IMG_PATH + "number_1.png";
	public static final String TWO_IMG_PATH = IMG_PATH + "number_2.png";
	public static final String THREE_IMG_PATH = IMG_PATH + "number_3.png";
	public static final String FOUR_IMG_PATH = IMG_PATH + "number_4.png";
	public static final String FIVE_IMG_PATH = IMG_PATH + "number_5.png";
	public static final String SIX_IMG_PATH = IMG_PATH + "number_6.png";
	public static final String SEVEN_IMG_PATH = IMG_PATH + "number_7.png";
	public static final String EIGHT_IMG_PATH = IMG_PATH + "number_8.png";

	public static final String RULES = "Play the traditional Minesweeper game, on a 10x10 or 16x30 dimensions board (or with other dimensions of your choice).\n"
			+ "Your goal is to flag only the mine squares and probe all other squares, without making a mistake or running out of time!\n"
			+ "The option to play with a countdown timer is optional.\n"
			+ "To determine if a square contains a mine, you need to look at the open neighbor squares,\n"
			+ "which will either be empty or will contain a number, indicating the square's number of neighbor squares with a mine.\n"
			+ "Do a left click to probe a square. Do a right click to flag, un-flag or place a question mark on a square.";

	public static final String AI_DESCRIPTION = "I've implemented two AI algorithms that use Propositional Logic with sub-clauses in CNF,\n" +
			"to store the state of the unprobed neighbor squares, that exist next to probed squares.\n"
			+ "    1) The first AI is faster, but has lower probability to win. I've named it \"Fast AI\".\n"
			+ "The \"Fast AI\" searches the Knowledge Base (KB) for sub-clauses with a single literal, for all the squares of the board.\n"
			+ "    2) The second AI is slower in big boards, but has higher probability to win. I've named it \"PL Resolution AI\".\n"
			+ "The \"PL Resolution AI\" does the following process:\n"
			+ "First, just like the \"Fast AI\", it searches the Knowledge Base (KB) for sub-clauses with a single literal,\n"
			+ "for all the squares of the board.\n"
			+ "Then, if no such sub-clause is found, it applies PL resolution on all the squares of the board.";

	private GuiConstants() {
	}  // Prevents instantiation.

}
