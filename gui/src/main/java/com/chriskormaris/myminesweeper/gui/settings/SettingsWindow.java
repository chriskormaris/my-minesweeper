package com.chriskormaris.myminesweeper.gui.settings;


import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import com.chriskormaris.myminesweeper.api.enumeration.PlayerType;
import com.chriskormaris.myminesweeper.gui.enumeration.GuiStyle;
import com.chriskormaris.myminesweeper.gui.util.GameParameters;
import com.chriskormaris.myminesweeper.gui.util.GuiConstants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class SettingsWindow extends JFrame {

	private final JComboBox<String> guiStyleDropDown;
	// private final JComboBox<String> squareColorDropDown;
	// private final JComboBox<String> probedSquareColorDropDown;
	private final JCheckBox enableSoundsCheckBox;
	private final JComboBox<String> playerTypeDropDown;
	private final JComboBox<String> aiTypeDropDown;
	private final JCheckBox enableTimeLimitCheckBox;

	private final JButton apply;
	private final JButton cancel;

	private final SpinnerModel numOfRowsSpinnerModel = new SpinnerNumberModel(10, 5, 16, 1);
	private final JSpinner numOfRowsSpinner = new JSpinner(numOfRowsSpinnerModel);
	private final SpinnerModel numOfColumnsSpinnerModel = new SpinnerNumberModel(10, 5, 30, 1);
	private final JSpinner numOfColumnsSpinner = new JSpinner(numOfColumnsSpinnerModel);
	private final SpinnerModel numOfMinesSpinnerModel = new SpinnerNumberModel(10, 0, 100, 1);
	private final JSpinner numOfMinesSpinner = new JSpinner(numOfMinesSpinnerModel);
	private final SpinnerModel gameOverSecondsSpinnerModel = new SpinnerNumberModel(100, 1, 1200, 1);
	private final JSpinner gameOverSecondsSpinner = new JSpinner(gameOverSecondsSpinnerModel);

	private final Component parentComponent;
	private final GameParameters newGameParameters;


	public SettingsWindow(Component parentComponent, GameParameters gameParameters, GameParameters newGameParameters) {
		super("Settings");

		this.parentComponent = parentComponent;
		this.newGameParameters = newGameParameters;

		int width = 480;
		int height = 460;

		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLayout(null);
		setSize(width, height);
		setLocationRelativeTo(parentComponent);
		setResizable(false);

		EventHandler handler = new EventHandler();

		/* Get selected values. */
		GuiStyle selectedGuiStyle = gameParameters.getGuiStyle();
		boolean enableSounds = gameParameters.isEnableSounds();
		PlayerType selectedPlayerType = gameParameters.getPlayerType();
		AiType selectedAiType = gameParameters.getAiType();
		int numOfRows = gameParameters.getNumOfRows();
		int numOfColumns = gameParameters.getNumOfColumns();
		int numOfMines = gameParameters.getNumOfMines();
		boolean enableTimeLimit = gameParameters.isEnableTimeLimit();
		int gameOverSeconds = gameParameters.getGameOverSeconds();
		/*----------*/

		/* Initialize labels. */
		JLabel guiStyleLabel = new JLabel("GUI style");
		JLabel enableSoundsLabel = new JLabel("Sounds");
		JLabel playerTypeLabel = new JLabel("Player type");
		JLabel aiTypeLabel = new JLabel("AI type");
		// JLabel squareColorLabel = new JLabel("Square color");
		// JLabel probedSquareColorLabel = new JLabel("Probed square color");
		JLabel numOfRowsLabel = new JLabel("Number of rows");
		JLabel numOfColumnsLabel = new JLabel("Number of columns");
		JLabel numOfMinesLabel = new JLabel("Number of mines");
		JLabel enableTimeLimitLabel = new JLabel("Countdown Timer");
		JLabel gameOverSecondsLabel = new JLabel("Game Over seconds");
		/*----------*/

		/* Add labels. */
		add(guiStyleLabel);
		add(enableSoundsLabel);
		add(playerTypeLabel);
		add(aiTypeLabel);
		// add(squareColorLabel);
		// add(probedSquareColorLabel);
		add(numOfRowsLabel);
		add(numOfColumnsLabel);
		add(numOfMinesLabel);
		add(enableTimeLimitLabel);
		add(gameOverSecondsLabel);
		/*----------*/

		/* Initialize input items. */

		/*----------*/
		guiStyleDropDown = new JComboBox<>();
		guiStyleDropDown.addItem("Cross-platform style");
		guiStyleDropDown.addItem("System style");
		guiStyleDropDown.addItem("Nimbus style");

		if (selectedGuiStyle == GuiStyle.CROSS_PLATFORM_STYLE) {
			guiStyleDropDown.setSelectedIndex(0);
		} else if (selectedGuiStyle == GuiStyle.SYSTEM_STYLE) {
			guiStyleDropDown.setSelectedIndex(1);
		} else if (selectedGuiStyle == GuiStyle.NIMBUS_STYLE) {
			guiStyleDropDown.setSelectedIndex(2);
		}
		/*----------*/

		/*----------*/
		enableSoundsCheckBox = new JCheckBox();
		enableSoundsCheckBox.setSelected(enableSounds);
		/*----------*/

		/*----------*/
		playerTypeDropDown = new JComboBox<>();
		playerTypeDropDown.addItem("Human");
		playerTypeDropDown.addItem("CNF AI");

		if (selectedPlayerType == PlayerType.HUMAN) {
			playerTypeDropDown.setSelectedIndex(0);
		} else if (selectedPlayerType == PlayerType.CNF_AI) {
			playerTypeDropDown.setSelectedIndex(1);
		}
		/*----------*/

		/*----------*/
		aiTypeDropDown = new JComboBox<>();
		aiTypeDropDown.addItem("Fast AI");
		aiTypeDropDown.addItem("PL Resolution AI");

		if (selectedAiType == AiType.FAST_AI) {
			aiTypeDropDown.setSelectedIndex(0);
		} else if (selectedAiType == AiType.PL_RESOLUTION_AI) {
			aiTypeDropDown.setSelectedIndex(1);
		}
		/*----------*/

		/*----------*/
		// squareColorDropDown = new JComboBox<String>();
		// squareColorDropDown.addItem("Dark Green");
		// squareColorDropDown.addItem("Black");
		// squareColorDropDown.addItem("Dark Gray");
		// squareColorDropDown.addItem("Gray");
		/*----------*/

		/*----------*/
		// probedSquareColorDropDown = new JComboBox<String>();
		// probedSquareColorDropDown.addItem("White");
		// probedSquareColorDropDown.addItem("Light Gray");
		// probedSquareColorDropDown.addItem("Pink");
		/*----------*/

		/*----------*/
		numOfRowsSpinnerModel.setValue(numOfRows);
		numOfColumnsSpinnerModel.setValue(numOfColumns);
		numOfMinesSpinnerModel.setValue(numOfMines);
		/*----------*/

		/*----------*/
		enableTimeLimitCheckBox = new JCheckBox();
		enableTimeLimitCheckBox.setSelected(enableTimeLimit);
		/*----------*/

		gameOverSecondsSpinnerModel.setValue(gameOverSeconds);

		/* Add input items. */
		add(guiStyleDropDown);
		add(enableSoundsCheckBox);
		add(playerTypeDropDown);
		add(aiTypeDropDown);
		// add(squareColorDropDown);
		// add(probedSquareColorDropDown);
		add(numOfRowsSpinner);
		add(numOfColumnsSpinner);
		add(numOfMinesSpinner);
		add(enableTimeLimitCheckBox);
		add(gameOverSecondsSpinner);
		/*----------*/

		/* Set bounds for labels. */
		int x = 25;
		int y = 25;
		int distance = 35;
		int w = 205;
		int h = 25;
		guiStyleLabel.setBounds(x, y, w, h);
		enableSoundsLabel.setBounds(x, y = y + distance, w, h);
		playerTypeLabel.setBounds(x, y = y + distance, w, h);
		aiTypeLabel.setBounds(x, y = y + distance, w, h);
		// squareColorLabel.setBounds(x, y = y + distance, w, h);
		// probedSquareColorLabel.setBounds(x, y = y + distance, w, h);
		numOfRowsLabel.setBounds(x, y = y + distance, w, h);
		numOfColumnsLabel.setBounds(x, y = y + distance, w, h);
		numOfMinesLabel.setBounds(x, y = y + distance, w, h);
		enableTimeLimitLabel.setBounds(x, y = y + distance, w, h);
		gameOverSecondsLabel.setBounds(x, y + distance, w, h);
		/*----------*/

		/* Set bounds for input items. */
		x = 225;
		y = 25;
		w = 180;
		guiStyleDropDown.setBounds(x, y, w, h);
		enableSoundsCheckBox.setBounds(x, y = y + distance, w, h);
		playerTypeDropDown.setBounds(x, y = y + distance, w, h);
		aiTypeDropDown.setBounds(x, y = y + distance, w, h);
		// squareColorDropDown.setBounds(x, y = y + distance, w, h);
		// probedSquareColorDropDown.setBounds(x, y = y + distance, w, h);
		numOfRowsSpinner.setBounds(x, y = y + distance, w, h);
		numOfColumnsSpinner.setBounds(x, y = y + distance, w, h);
		numOfMinesSpinner.setBounds(x, y = y + distance, w, h);
		enableTimeLimitCheckBox.setBounds(x, y = y + distance, w, h);
		gameOverSecondsSpinner.setBounds(x, y + distance, w, h);
		/*----------*/

		apply = new JButton("Apply");
		cancel = new JButton("Cancel");
		add(apply);
		add(cancel);

		distance = 10;
		y = 365;
		w = 100;
		h = 30;
		apply.setBounds((width / 2) - 110 - (distance / 2), y, w, h);
		apply.addActionListener(handler);
		cancel.setBounds((width / 2) - 10 + (distance / 2), y, w, h);
		cancel.addActionListener(handler);
	}


	private class EventHandler implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent ev) {

			if (ev.getSource() == cancel) {
				dispose();
			} else if (ev.getSource() == apply) {
				try {

					GuiStyle guiStyle = GuiStyle.valueOf(guiStyleDropDown.getSelectedItem().toString()
							.toUpperCase().replace("-", "_").replace(" ", "_"));
					boolean enableSounds = enableSoundsCheckBox.isSelected();
					PlayerType playerType = PlayerType.valueOf(playerTypeDropDown.getSelectedItem().toString()
							.toUpperCase().replace(" ", "_"));
					AiType aiType = AiType.valueOf(aiTypeDropDown.getSelectedItem().toString().toUpperCase()
							.replace(" ", "_"));
					int numOfRows = (int) numOfRowsSpinner.getValue();
					int numOfColumns = (int) numOfColumnsSpinner.getValue();
					int numOfMines = (int) numOfMinesSpinner.getValue();
					numOfMines = Math.min(numOfMines, numOfRows * numOfColumns);
					boolean enableTimeLimit = enableTimeLimitCheckBox.isSelected();
					int gameOverSeconds = (int) gameOverSecondsSpinner.getValue();
					int squarePixelSize = (Toolkit.getDefaultToolkit().getScreenSize().getHeight() >= 1080)
							? GuiConstants.BIG_SCREEN_SQUARE_PIXEL_SIZE : GuiConstants.SMALL_SCREEN_SQUARE_PIXEL_SIZE;
					squarePixelSize = (numOfRows <= 12 || numOfColumns <= 12)
							? squarePixelSize
							: GuiConstants.SMALL_SQUARE_PIXEL_SIZE;

					// Change game parameters based on the settings.
					newGameParameters.setGuiStyle(guiStyle);
					newGameParameters.setEnableSounds(enableSounds);
					newGameParameters.setPlayerType(playerType);
					newGameParameters.setAiType(aiType);
					newGameParameters.setNumOfRows(numOfRows);
					newGameParameters.setNumOfColumns(numOfColumns);
					newGameParameters.setNumOfMines(numOfMines);
					newGameParameters.setEnableTimeLimit(enableTimeLimit);
					newGameParameters.setGameOverSeconds(gameOverSeconds);
					newGameParameters.setSquarePixelSize(squarePixelSize);

					JOptionPane.showMessageDialog(
							parentComponent,
							"Game settings have been changed.\nThe changes will be applied in the next new game.",
							"",
							JOptionPane.INFORMATION_MESSAGE
					);
					dispose();
				} catch (Exception ex) {
					System.err.println("ERROR : " + ex.getMessage());
				}

			}  // else if.

		}  // action performed.

	}  // inner class.

}  // class end.
