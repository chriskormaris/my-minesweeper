package com.chriskormaris.myminesweeper.gui;


import com.chriskormaris.myminesweeper.api.enumeration.AiType;
import com.chriskormaris.myminesweeper.api.enumeration.GuiStyle;
import com.chriskormaris.myminesweeper.api.enumeration.PlayerType;
import com.chriskormaris.myminesweeper.gui.util.GameParameters;
import com.chriskormaris.myminesweeper.gui.util.GuiConstants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class SettingsWindow extends JFrame {

	public static int width = 480;
	public static int height = 460;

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
		guiStyleDropDown.addItem("Nimbus style");

		if (selectedGuiStyle == GuiStyle.CROSS_PLATFORM_STYLE) {
			guiStyleDropDown.setSelectedIndex(0);
		} else if (selectedGuiStyle == GuiStyle.NIMBUS_STYLE) {
			guiStyleDropDown.setSelectedIndex(1);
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
		// probed_squareColorDropDown = new JComboBox<String>();
		// probed_squareColorDropDown.addItem("White");
		// probed_squareColorDropDown.addItem("Light Gray");
		// probed_squareColorDropDown.addItem("Pink");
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
		// add(probed_squareColorDropDown);
		add(numOfRowsSpinner);
		add(numOfColumnsSpinner);
		add(numOfMinesSpinner);
		add(enableTimeLimitCheckBox);
		add(gameOverSecondsSpinner);
		/*----------*/

		/* Set bounds for labels. */
		guiStyleLabel.setBounds(25, 25, 205, 25);
		enableSoundsLabel.setBounds(25, 60, 205, 25);
		playerTypeLabel.setBounds(25, 95, 205, 25);
		aiTypeLabel.setBounds(25, 130, 205, 25);
		// squareColorLabel.setBounds(25, 165, 205, 25);
		// probedSquareColorLabel.setBounds(205, 165, 205, 25);
		numOfRowsLabel.setBounds(25, 165, 235, 25);
		numOfColumnsLabel.setBounds(25, 205, 205, 25);
		numOfMinesLabel.setBounds(25, 235, 205, 25);
		enableTimeLimitLabel.setBounds(25, 270, 205, 25);
		gameOverSecondsLabel.setBounds(25, 305, 205, 25);
		/*----------*/

		/* Set bounds for input items. */
		guiStyleDropDown.setBounds(225, 25, 180, 25);
		enableSoundsCheckBox.setBounds(225, 60, 180, 25);
		playerTypeDropDown.setBounds(225, 95, 180, 25);
		aiTypeDropDown.setBounds(225, 130, 180, 25);
		// squareColorDropDown.setBounds(225, 165, 180, 20);
		// probed_squareColorDropDown.setBounds(225, 200, 180, 25);
		numOfRowsSpinner.setBounds(225, 165, 180, 25);
		numOfColumnsSpinner.setBounds(225, 200, 180, 25);
		numOfMinesSpinner.setBounds(225, 235, 180, 25);
		enableTimeLimitCheckBox.setBounds(225, 270, 180, 25);
		gameOverSecondsSpinner.setBounds(225, 305, 180, 25);
		/*----------*/

		apply = new JButton("Apply");
		cancel = new JButton("Cancel");
		add(apply);
		add(cancel);

		int distance = 10;
		apply.setBounds((width / 2) - 110 - (distance / 2), 365, 100, 30);
		apply.addActionListener(handler);
		cancel.setBounds((width / 2) - 10 + (distance / 2), 365, 100, 30);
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
