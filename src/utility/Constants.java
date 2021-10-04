package utility;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;

public class Constants {

    public static final String VERSION = "3.1.1";

    public static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();

    public static final int DEFAULT_HEIGHT = (int) SCREEN_SIZE.getHeight() - 40;
    public static final int DEFAULT_WIDTH = DEFAULT_HEIGHT + 40;
    public static final int WIDE_WIDTH = (int) SCREEN_SIZE.getWidth() - (int) SCREEN_SIZE.getWidth() / 4;

    public static final int BIG_SCREEN_CELL_PIXEL_SIZE = 64;
    public static final int SMALL_SCREEN_CELL_PIXEL_SIZE = 48;
    public static final int SMALL_CELL_PIXEL_SIZE = 24;

    public static final Color UNPROBED_CELL_COLOR = Color.GRAY;
    public static final Color PROBED_CELL_COLOR = Color.WHITE;
    public static final Color CELL_BORDER_COLOR = Color.BLACK;

    public static final int DEFAULT_NUM_OF_ROWS = 10;
    public static final int DEFAULT_NUM_OF_COLUMNS = 10;
    public static final int DEFAULT_NUM_OF_MINES = 10;
    public static final int DEFAULT_GAME_OVER_SECONDS = 100;

    public static final long AI_MOVE_MILLISECONDS = 200;

    public static final String MINE_IMG_PATH = "images/gui/mine.png";
    public static final String FLAG_IMG_PATH = "images/gui/flag.png";

    public static final String ICON_PATH = FLAG_IMG_PATH;
    public static final String QUESTION_MARK_IMG_PATH = "images/gui/question-mark.png";

    public static final String ONE_IMG_PATH = "images/gui/grunge-number-2-1-122x300.png";
    public static final String TWO_IMG_PATH = "images/gui/grunge-number-2-2-177x300.png";
    public static final String THREE_IMG_PATH = "images/gui/grunge-number-2-3-145x300.png";
    public static final String FOUR_IMG_PATH = "images/gui/grunge-number-2-4-167x300.png";
    public static final String FIVE_IMG_PATH = "images/gui/grunge-number-2-5-181x300.png";
    public static final String SIX_IMG_PATH = "images/gui/grunge-number-2-6-149x300.png";
    public static final String SEVEN_IMG_PATH = "images/gui/grunge-number-2-7-173x300.png";
    public static final String EIGHT_IMG_PATH = "images/gui/grunge-number-2-8-148x300.png";

    private Constants() {
    }  // Prevents instantiation.

}
