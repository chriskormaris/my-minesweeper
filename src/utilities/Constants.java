package utilities;

import java.awt.Color;

public class Constants {
	
	private Constants() { }  // Prevents instantiation.
	
	public final static double VERSION = 1.6;
	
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
	
	// NOT USED
	/*
	public static String[][] chessPositions = new String[][]{
		{"A8", "B8", "C8", "D8", "E8", "F8", "G8", "H8"},
		{"A7", "B7", "C7", "D7", "E7", "F7", "G7", "H7"},
		{"A6", "B6", "C6", "D6", "E6", "F6", "G6", "H6"},
		{"A5", "B5", "C5", "D5", "E5", "F5", "G5", "H5"},
		{"A4", "B4", "C4", "D4", "E4", "F4", "G4", "H4"},
		{"A3", "B3", "C3", "D3", "E3", "F3", "G3", "H3"},
		{"A2", "B2", "C2", "D2", "E2", "F2", "G2", "H2"},
		{"A1", "B1", "C1", "D1", "E1", "F1", "G1", "H1"}
    };
    */
		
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
