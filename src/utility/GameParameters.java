package utility;

import enumeration.GuiStyle;
import enumeration.PlayerType;

public class GameParameters {

	/* Default values */
	private GuiStyle guiStyle = GuiStyle.CROSS_PLATFORM_STYLE;
	// private static GuiStyle guiStyle = GuiStyle.NIMBUS_STYLE;

	private boolean enableSounds = true;

	private PlayerType playerType = PlayerType.HUMAN;
	// private static PlayerType playerType = PlayerType.AI;


	// private Color cellColor = Constants.UNPROBED_CELL_COLOR;
	// private Color probedCellColor = Constants.PROBED_CELL_COLOR;


	private int numOfRows = Constants.DEFAULT_NUM_OF_ROWS;  // the number of rows
	private int numOfColumns = Constants.DEFAULT_NUM_OF_COLUMNS;  // the number of columns

	private int numOfMines = Constants.DEFAULT_NUM_OF_MINES;

	private boolean enableTimeLimit = false;

	private int gameOverSeconds = Constants.DEFAULT_GAMEOVER_SECONDS;

	private int cellPixelSize = Constants.BIG_SCREEN_CELL_PIXEL_SIZE;
	// private int cellSize = Constants.SMALL_CELL_PIXEL_SIZE;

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

	public GuiStyle getGuiStyle() {
		return guiStyle;
	}

	public void setGuiStyle(GuiStyle guiStyle) {
		this.guiStyle = guiStyle;
	}

	public boolean isEnableSounds() {
		return enableSounds;
	}

	public void setEnableSounds(boolean enableSounds) {
		this.enableSounds = enableSounds;
	}

	public PlayerType getPlayerType() {
		return playerType;
	}

	public void setPlayerType(PlayerType playerType) {
		this.playerType = playerType;
	}

	public int getNumOfRows() {
		return numOfRows;
	}

	public void setNumOfRows(int numOfRows) {
		this.numOfRows = numOfRows;
	}

	public int getNumOfColumns() {
		return numOfColumns;
	}

	public void setNumOfColumns(int numOfColumns) {
		this.numOfColumns = numOfColumns;
	}

	public int getNumOfMines() {
		return numOfMines;
	}

	public void setNumOfMines(int numOfMines) {
		this.numOfMines = numOfMines;
	}

	public boolean isEnableTimeLimit() {
		return enableTimeLimit;
	}

	public void setEnableTimeLimit(boolean enableTimeLimit) {
		this.enableTimeLimit = enableTimeLimit;
	}

	public int getGameOverSeconds() {
		return gameOverSeconds;
	}

	public void setGameOverSeconds(int gameOverSeconds) {
		this.gameOverSeconds = gameOverSeconds;
	}

	public int getCellPixelSize() {
		return cellPixelSize;
	}

	public void setCellPixelSize(int cellPixelSize) {
		this.cellPixelSize = cellPixelSize;
	}

}
