package utilities;

import enumerations.PlayerType;
import enumerations.GuiStyle;

public class GameParameters {
	
	
	// Default constructor
	public GameParameters() {
		if (Constants.SCREEN_SIZE.getHeight() < 1080) {
			cellPixelSize = Constants.SMALL_SCREEN_CELL_PIXEL_SIZE;
		}
	}
	
	// Copy constructor
	public GameParameters(GameParameters otherGameParameters) {
		this.guiStyle = otherGameParameters.guiStyle;
		this.enableSounds = otherGameParameters.enableSounds;
		this.playerType = otherGameParameters.playerType;
		// this.cellColor = otherGameParameters.cellColor;
		// this.probedCellColor = otherGameParameters.probedCellColor;
		this.numOfRows = otherGameParameters.numOfRows;
		this.numOfColumns = otherGameParameters.numOfColumns;
		this.numOfMines = otherGameParameters.numOfMines;
		this.enableTimeLimit = otherGameParameters.enableTimeLimit;
		this.gameOverSeconds = otherGameParameters.gameOverSeconds;
		this.cellPixelSize = otherGameParameters.cellPixelSize;
	}
	
	
	public GameParameters(GuiStyle guiStyle, boolean enableSounds, PlayerType playerType, int numOfRows,
						  int numOfColumns, int numOfMines, boolean timeLimit, int gameOverSeconds, int cellPixelSize) {
		this.guiStyle = guiStyle;
		this.enableSounds = enableSounds;
		this.playerType = playerType;
		// this.cellColor = cellColor;
		// this.probedCellColor = probedCellColor;
		this.numOfRows = numOfRows;
		this.numOfColumns = numOfColumns;
		this.numOfMines = numOfMines;
		this.enableTimeLimit = timeLimit;
		this.gameOverSeconds = gameOverSeconds;
		this.cellPixelSize = cellPixelSize;
	}


	/* Default values */
	public GuiStyle guiStyle = GuiStyle.CROSS_PLATFORM_STYLE;
	// public static GuiStyle guiStyle = GuiStyle.NIMBUS_STYLE;
	
	public boolean enableSounds = true;
		
	public PlayerType playerType = PlayerType.HUMAN;
	// public static PlayerType playerType = PlayerType.AI;
	
	
	// public Color cellColor = Constants.UNPROBED_CELL_COLOR;
	// public Color probedCellColor = Constants.PROBED_CELL_COLOR;
	
	
	public int numOfRows = Constants.DEFAULT_NUM_OF_ROWS;  // the number of rows
	public int numOfColumns = Constants.DEFAULT_NUM_OF_COLUMNS;  // the number of columns
	
	public int numOfMines = Constants.DEFAULT_NUM_OF_MINES;
	
	public boolean enableTimeLimit = false;
	
	public int gameOverSeconds = Constants.DEFAULT_GAMEOVER_SECONDS;
	
	public int cellPixelSize = Constants.BIG_SCREEN_CELL_PIXEL_SIZE;
	// public int cellSize = Constants.SMALL_CELL_PIXEL_SIZE;

}
