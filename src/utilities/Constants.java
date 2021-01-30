package utilities;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;

public class Constants {
	
	private Constants() { }  // Prevents instantiation.
	
	public final static double VERSION = 2.0;

	public final static Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();

	public final static int DEFAULT_HEIGHT = (int) SCREEN_SIZE.getHeight() - 100;
	public final static int DEFAULT_WIDTH = DEFAULT_HEIGHT + 40;
	public final static int WIDE_WIDTH = (int) SCREEN_SIZE.getWidth() - (int) SCREEN_SIZE.getWidth() / 4;
	
	public final static int CELL_PIXEL_SIZE = 64;
	public final static int SMALL_CELL_PIXEL_SIZE = 24;
	
	public final static Color UNPROBED_CELL_COLOR = Color.GRAY;
	public final static Color PROBED_CELL_COLOR = Color.WHITE;
	
	public final static Color CELL_BORDER_COLOR = Color.BLACK;
	
	public final static int DEFAULT_NUM_OF_ROWS = 10;
	public final static int DEFAULT_NUM_OF_COLUMNS = 10;
	
	public final static int DEFAULT_NUM_OF_MINES = 10;
	public final static int DEFAULT_GAMEOVER_SECONDS = 100;
	
	public final static int AI_MOVE_MILLISECONDS = 250;
	
	public final static String MINE_IMG_PATH = "images/gui/mine.png";
	public final static String FLAG_IMG_PATH = "images/gui/flag.png";
	public final static String ICON_PATH = FLAG_IMG_PATH;
	public final static String QUESTION_MARK_IMG_PATH = "images/gui/question-mark.png";

	public final static String ONE_IMG_PATH = "images/gui/grunge-number-2-1-122x300.png";
	public final static String TWO_IMG_PATH = "images/gui/grunge-number-2-2-177x300.png";
	public final static String THREE_IMG_PATH = "images/gui/grunge-number-2-3-145x300.png";
	public final static String FOUR_IMG_PATH = "images/gui/grunge-number-2-4-167x300.png";
	public final static String FIVE_IMG_PATH = "images/gui/grunge-number-2-5-181x300.png";
	public final static String SIX_IMG_PATH = "images/gui/grunge-number-2-6-149x300.png";
	public final static String SEVEN_IMG_PATH = "images/gui/grunge-number-2-7-173x300.png";
	public final static String EIGHT_IMG_PATH = "images/gui/grunge-number-2-8-148x300.png";

}
