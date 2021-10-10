package com.chriskormaris.myminesweeper.gui.utility;

import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import com.chriskormaris.myminesweeper.api.enumeration.GuiStyle;
import com.chriskormaris.myminesweeper.api.enumeration.PlayerType;
import com.chriskormaris.myminesweeper.api.utility.Constants;

public class GameParameters {

    private GuiStyle guiStyle;

    private boolean enableSounds;

    private PlayerType playerType;

    private AiType aiType;

    // private Color cellColor;
    // private Color probedCellColor;

    private int numOfRows;
    private int numOfColumns;

    private int numOfMines;

    private boolean enableTimeLimit;

    private int gameOverSeconds;

    private int cellPixelSize;

    // Default constructor
    public GameParameters() {
        /* Default values */
        this.guiStyle = GuiStyle.CROSS_PLATFORM_STYLE;
        // this.guiStyle = GuiStyle.NIMBUS_STYLE;

        this.enableSounds = true;

        this.playerType = PlayerType.HUMAN;
        // this.playerType = PlayerType.AI;

        // this.cellColor = Constants.UNPROBED_CELL_COLOR;
        // this.probedCellColor = Constants.PROBED_CELL_COLOR;

        this.numOfRows = Constants.DEFAULT_NUM_OF_ROWS;
        this.numOfColumns = Constants.DEFAULT_NUM_OF_COLUMNS;

        this.numOfMines = Constants.DEFAULT_NUM_OF_MINES;

        this.enableTimeLimit = false;

        this.gameOverSeconds = Constants.DEFAULT_GAME_OVER_SECONDS;

        if (GuiConstants.SCREEN_SIZE.getHeight() < 1080) {
            this.cellPixelSize = GuiConstants.SMALL_SCREEN_CELL_PIXEL_SIZE;
        } else {
            this.cellPixelSize = GuiConstants.BIG_SCREEN_CELL_PIXEL_SIZE;
        }
    }

    // Copy constructor
    public GameParameters(GameParameters otherGameParameters) {
        this.guiStyle = otherGameParameters.guiStyle;
        this.enableSounds = otherGameParameters.enableSounds;
        this.playerType = otherGameParameters.playerType;
        this.aiType = otherGameParameters.aiType;
        // this.cellColor = otherGameParameters.cellColor;
        // this.probedCellColor = otherGameParameters.probedCellColor;
        this.numOfRows = otherGameParameters.numOfRows;
        this.numOfColumns = otherGameParameters.numOfColumns;
        this.numOfMines = otherGameParameters.numOfMines;
        this.enableTimeLimit = otherGameParameters.enableTimeLimit;
        this.gameOverSeconds = otherGameParameters.gameOverSeconds;
        this.cellPixelSize = otherGameParameters.cellPixelSize;
    }


    public GameParameters(GuiStyle guiStyle, boolean enableSounds, PlayerType playerType, AiType aiType, int numOfRows,
                          int numOfColumns, int numOfMines, boolean timeLimit, int gameOverSeconds, int cellPixelSize) {
        this.guiStyle = guiStyle;
        this.enableSounds = enableSounds;
        this.playerType = playerType;
        this.aiType = aiType;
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

    public int getCellPixelSize() {
        return cellPixelSize;
    }

    public void setCellPixelSize(int cellPixelSize) {
        this.cellPixelSize = cellPixelSize;
    }

}
