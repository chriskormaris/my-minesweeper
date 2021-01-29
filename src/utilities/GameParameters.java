package utilities;

import enumerations.GameMode;
import enumerations.GuiStyle;

public class GameParameters {
	
	
	// Default constructor
	public GameParameters() {
		
	}
	
	// Copy constructor
	public GameParameters(GameParameters otherGameParameters) {
		this.guiStyle = otherGameParameters.guiStyle;
		this.enableSounds = otherGameParameters.enableSounds;
		this.gameMode = otherGameParameters.gameMode;
		// this.cellColor = otherGameParameters.cellColor;
		// this.probedCellColor = otherGameParameters.probedCellColor;
		this.numOfRows = otherGameParameters.numOfRows;
		this.numOfColumns = otherGameParameters.numOfColumns;
		this.numOfMines = otherGameParameters.numOfMines;
		this.gameOverSeconds = otherGameParameters.gameOverSeconds;
		this.cellSize = otherGameParameters.cellSize;
	}
	
	
	public GameParameters(GuiStyle guiStyle, boolean enableSounds, GameMode gameMode, int numOfRows,
						  int numOfColumns, int numOfMines, int gameOverSeconds, int cellSize) {
		this.guiStyle = guiStyle;
		this.enableSounds = enableSounds;
		this.gameMode = gameMode;
		// this.cellColor = cellColor;
		// this.probedCellColor = probedCellColor;
		this.numOfRows = numOfRows;
		this.numOfColumns = numOfColumns;
		this.numOfMines = numOfMines;
		this.gameOverSeconds = gameOverSeconds;
		this.cellSize = cellSize;
	}


	/* Default values */
	public GuiStyle guiStyle = GuiStyle.CROSS_PLATFORM_STYLE;
	// public static GuiStyle guiStyle = GuiStyle.NIMBUS_STYLE;
	
	public boolean enableSounds = true;
		
	public GameMode gameMode = GameMode.HUMAN;
	// public static GameMode gameMode = GameMode.AI;
	
	
	// public Color cellColor = Constants.UNPROBED_CELL_COLOR;
	// public Color probedCellColor = Constants.PROBED_CELL_COLOR;
	
	
	public int numOfRows = Constants.DEFAULT_NUM_OF_ROWS;  // the number of rows
	public int numOfColumns = Constants.DEFAULT_NUM_OF_COLUMNS;  // the number of columns
	
	public int numOfMines = Constants.DEFAULT_NUM_OF_MINES;
	
	public int gameOverSeconds = Constants.DEFAULT_GAMEOVER_SECONDS;
	
	public int cellSize = Constants.CELL_PIXEL_SIZE;
	// public int cellSize = Constants.SMALL_CELL_PIXEL_SIZE;

}
