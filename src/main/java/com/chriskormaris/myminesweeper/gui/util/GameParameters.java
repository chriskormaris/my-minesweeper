package com.chriskormaris.myminesweeper.gui.util;

import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import com.chriskormaris.myminesweeper.api.enumeration.GuiStyle;
import com.chriskormaris.myminesweeper.api.enumeration.PlayerType;
import com.chriskormaris.myminesweeper.api.util.Constants;

import java.awt.*;

public class GameParameters {

	private GuiStyle guiStyle;

	private boolean enableSounds;

	private PlayerType playerType;

	private AiType aiType;

	// private Color squareColor;
	// private Color probedSquareColor;

	private int numOfRows;
	private int numOfColumns;

	private int numOfMines;

	private boolean enableTimeLimit;

	private int gameOverSeconds;

	private int squarePixelSize;

	// Default constructor
	public GameParameters() {
		/* Default values */
		this.guiStyle = GuiStyle.CROSS_PLATFORM_STYLE;
		// this.guiStyle = GuiStyle.NIMBUS_STYLE;

		this.enableSounds = true;

		this.playerType = PlayerType.HUMAN;
		// this.playerType = PlayerType.AI;

		// this.squareColor = Constants.UNPROBED_SQUARE_COLOR;
		// this.probedSquareColor = Constants.PROBED_SQUARE_COLOR;

		this.numOfRows = Constants.DEFAULT_NUM_OF_ROWS;
		this.numOfColumns = Constants.DEFAULT_NUM_OF_COLUMNS;

		this.numOfMines = Constants.DEFAULT_NUM_OF_MINES;

		this.enableTimeLimit = false;

		this.gameOverSeconds = Constants.DEFAULT_GAME_OVER_SECONDS;

		if (Toolkit.getDefaultToolkit().getScreenSize().getHeight() < 1080) {
			this.squarePixelSize = GuiConstants.SMALL_SCREEN_SQUARE_PIXEL_SIZE;
		} else {
			this.squarePixelSize = GuiConstants.BIG_SCREEN_SQUARE_PIXEL_SIZE;
		}
	}

	// Copy constructor
	public GameParameters(GameParameters otherGameParameters) {
		this.guiStyle = otherGameParameters.guiStyle;
		this.enableSounds = otherGameParameters.enableSounds;
		this.playerType = otherGameParameters.playerType;
		this.aiType = otherGameParameters.aiType;
		// this.squareColor = otherGameParameters.squareColor;
		// this.probedSquareColor = otherGameParameters.probedSquareColor;
		this.numOfRows = otherGameParameters.numOfRows;
		this.numOfColumns = otherGameParameters.numOfColumns;
		this.numOfMines = otherGameParameters.numOfMines;
		this.enableTimeLimit = otherGameParameters.enableTimeLimit;
		this.gameOverSeconds = otherGameParameters.gameOverSeconds;
		this.squarePixelSize = otherGameParameters.squarePixelSize;
	}


	public GameParameters(
			GuiStyle guiStyle,
			boolean enableSounds,
			PlayerType playerType,
			AiType aiType,
			int numOfRows,
			int numOfColumns,
			int numOfMines,
			boolean timeLimit,
			int gameOverSeconds,
			int squarePixelSize
	) {
		this.guiStyle = guiStyle;
		this.enableSounds = enableSounds;
		this.playerType = playerType;
		this.aiType = aiType;
		// this.squareColor = squareColor;
		// this.probedSquareColor = probedSquareColor;
		this.numOfRows = numOfRows;
		this.numOfColumns = numOfColumns;
		this.numOfMines = numOfMines;
		this.enableTimeLimit = timeLimit;
		this.gameOverSeconds = gameOverSeconds;
		this.squarePixelSize = squarePixelSize;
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

	public AiType getAiType() {
		return aiType;
	}

	public void setAiType(AiType aiType) {
		this.aiType = aiType;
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

	public int getSquarePixelSize() {
		return squarePixelSize;
	}

	public void setSquarePixelSize(int squarePixelSize) {
		this.squarePixelSize = squarePixelSize;
	}

}
