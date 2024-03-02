package com.chriskormaris.myminesweeper.gui.util;

import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import com.chriskormaris.myminesweeper.api.enumeration.PlayerType;
import com.chriskormaris.myminesweeper.api.util.Constants;
import com.chriskormaris.myminesweeper.gui.enumeration.GuiStyle;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.awt.*;

@Getter
@Setter
@AllArgsConstructor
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

	private int timeLimitSeconds;

	private int squarePixelSize;

	// Default constructor
	public GameParameters() {
		/* Default values */
		this.guiStyle = GuiStyle.CROSS_PLATFORM;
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

		this.timeLimitSeconds = GuiConstants.DEFAULT_TIME_LIMIT_SECONDS;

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
		this.timeLimitSeconds = otherGameParameters.timeLimitSeconds;
		this.squarePixelSize = otherGameParameters.squarePixelSize;
	}

}
