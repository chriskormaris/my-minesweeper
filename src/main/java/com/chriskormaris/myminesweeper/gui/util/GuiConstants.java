package com.chriskormaris.myminesweeper.gui.util;

import java.awt.*;

public class GuiConstants {

	public static final String TITLE = "My Minesweeper Game";

	public static final String VERSION = "3.6.4";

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

	private GuiConstants() {
	}  // Prevents instantiation.

}
