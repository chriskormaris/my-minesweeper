package utilities;

import enumerations.AiType;
import enumerations.GameMode;
import enumerations.GuiStyle;

public class GameParameters {
	
	
	// Default constructor
	public GameParameters() {
		
	}
	
	// Copy constructor
	// TODO: Add cellColor and probedCell colors parameters.
	public GameParameters(GameParameters otherGameParameters) {
		this.guiStyle = otherGameParameters.guiStyle;
		this.enableSounds = otherGameParameters.enableSounds;
		this.gameMode = otherGameParameters.gameMode;
		this.aiType = otherGameParameters.aiType;
		this.numOfRows = otherGameParameters.numOfRows;
		this.numOfColumns = otherGameParameters.numOfColumns;
		this.numOfMines = otherGameParameters.numOfMines;
	}
	
	
	public GameParameters(GuiStyle guiStyle, boolean enableSounds, GameMode gameMode,
			AiType aiMode, int numOfRows, int numOfColumns, int numOfMines) {
		this.guiStyle = guiStyle;
		this.enableSounds = enableSounds;
		this.gameMode = gameMode;
		this.aiType = aiMode;
		this.numOfRows = numOfRows;
		this.numOfColumns = numOfColumns;
		this.numOfMines = numOfMines;
	}


	/* Default values */
	public GuiStyle guiStyle = GuiStyle.CROSS_PLATFORM_STYLE;
	// public static GuiStyle guiStyle = GuiStyle.NIMBUS_STYLE;
	
	public boolean enableSounds = true;
		
	public GameMode gameMode = GameMode.SOLO;
	// public static GameMode gameMode = GameMode.AI;
	
	public AiType aiType = AiType.CNF_AI;
	// public static AiType aiType = AiType.RANDOM_AI;
	
	public int numOfRows = Constants.DEFAULT_NUM_OF_ROWS;  // the number of rows
	public int numOfColumns = Constants.DEFAULT_NUM_OF_COLUMNS;  // the number of columns
	
	public int numOfMines = Constants.DEFAULT_NUM_OF_MINES;

}
