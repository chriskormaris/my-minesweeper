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

	private final JComboBox<String> gui_style_drop_down;
	// private final JComboBox<String> square_color_drop_down;
	// private final JComboBox<String> probed_square_color_drop_down;
	private final JCheckBox enable_sounds_check_box;
	private final JComboBox<String> player_type_drop_down;
	private final JComboBox<String> ai_type_drop_down;
	private final JCheckBox enable_time_limit_check_box;

	private final JButton apply;
	private final JButton cancel;

	SpinnerModel numOfRowsSpinnerModel = new SpinnerNumberModel(10, 5, 16, 1);
	private final JSpinner num_of_rows_spinner = new JSpinner(numOfRowsSpinnerModel);
	SpinnerModel numOfColumnsSpinnerModel = new SpinnerNumberModel(10, 5, 30, 1);
	private final JSpinner num_of_columns_spinner = new JSpinner(numOfColumnsSpinnerModel);
	SpinnerModel numOfMinesSpinnerModel = new SpinnerNumberModel(10, 0, 100, 1);
	private final JSpinner num_of_mines_spinner = new JSpinner(numOfMinesSpinnerModel);
	SpinnerModel gameOverSecondsSpinnerModel = new SpinnerNumberModel(100, 1, 1200, 1);
	private final JSpinner game_over_seconds_spinner = new JSpinner(gameOverSecondsSpinnerModel);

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
		gui_style_drop_down = new JComboBox<>();
		gui_style_drop_down.addItem("Cross-platform style");
		gui_style_drop_down.addItem("Nimbus style");

		if (selectedGuiStyle == GuiStyle.CROSS_PLATFORM_STYLE) {
			gui_style_drop_down.setSelectedIndex(0);
		} else if (selectedGuiStyle == GuiStyle.NIMBUS_STYLE) {
			gui_style_drop_down.setSelectedIndex(1);
		}
		/*----------*/

		/*----------*/
		enable_sounds_check_box = new JCheckBox();
		enable_sounds_check_box.setSelected(enableSounds);
		/*----------*/

		/*----------*/
		player_type_drop_down = new JComboBox<>();
		player_type_drop_down.addItem("Human");
		player_type_drop_down.addItem("CNF AI");

		if (selectedPlayerType == PlayerType.HUMAN) {
			player_type_drop_down.setSelectedIndex(0);
		} else if (selectedPlayerType == PlayerType.CNF_AI) {
			player_type_drop_down.setSelectedIndex(1);
		}
		/*----------*/

		/*----------*/
		ai_type_drop_down = new JComboBox<>();
		ai_type_drop_down.addItem("Fast AI");
		ai_type_drop_down.addItem("PL Resolution AI");

		if (selectedAiType == AiType.FAST_AI) {
			ai_type_drop_down.setSelectedIndex(0);
		} else if (selectedAiType == AiType.PL_RESOLUTION_AI) {
			ai_type_drop_down.setSelectedIndex(1);
		}
		/*----------*/

		/*----------*/
		// square_color_drop_down = new JComboBox<String>();
		// square_color_drop_down.addItem("Dark Green");
		// square_color_drop_down.addItem("Black");
		// square_color_drop_down.addItem("Dark Gray");
		// square_color_drop_down.addItem("Gray");
		/*----------*/

		/*----------*/
		// probed_square_color_drop_down = new JComboBox<String>();
		// probed_square_color_drop_down.addItem("White");
		// probed_square_color_drop_down.addItem("Light Gray");
		// probed_square_color_drop_down.addItem("Pink");
		/*----------*/

		/*----------*/
		numOfRowsSpinnerModel.setValue(numOfRows);
		numOfColumnsSpinnerModel.setValue(numOfColumns);
		numOfMinesSpinnerModel.setValue(numOfMines);
		/*----------*/

		/*----------*/
		enable_time_limit_check_box = new JCheckBox();
		enable_time_limit_check_box.setSelected(enableTimeLimit);
		/*----------*/

		gameOverSecondsSpinnerModel.setValue(gameOverSeconds);

		/* Add input items. */
		add(gui_style_drop_down);
		add(enable_sounds_check_box);
		add(player_type_drop_down);
		add(ai_type_drop_down);
		// add(square_color_drop_down);
		// add(probed_square_color_drop_down);
		add(num_of_rows_spinner);
		add(num_of_columns_spinner);
		add(num_of_mines_spinner);
		add(enable_time_limit_check_box);
		add(game_over_seconds_spinner);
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
		gui_style_drop_down.setBounds(225, 25, 180, 25);
		enable_sounds_check_box.setBounds(225, 60, 180, 25);
		player_type_drop_down.setBounds(225, 95, 180, 25);
		ai_type_drop_down.setBounds(225, 130, 180, 25);
		// square_color_drop_down.setBounds(225, 165, 180, 20);
		// probed_square_color_drop_down.setBounds(225, 200, 180, 25);
		num_of_rows_spinner.setBounds(225, 165, 180, 25);
		num_of_columns_spinner.setBounds(225, 200, 180, 25);
		num_of_mines_spinner.setBounds(225, 235, 180, 25);
		enable_time_limit_check_box.setBounds(225, 270, 180, 25);
		game_over_seconds_spinner.setBounds(225, 305, 180, 25);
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

					GuiStyle guiStyle = GuiStyle.valueOf(gui_style_drop_down.getSelectedItem().toString()
							.toUpperCase().replace("-", "_").replace(" ", "_"));
					boolean enableSounds = enable_sounds_check_box.isSelected();
					PlayerType playerType = PlayerType.valueOf(player_type_drop_down.getSelectedItem().toString()
							.toUpperCase().replace(" ", "_"));
					AiType aiType = AiType.valueOf(ai_type_drop_down.getSelectedItem().toString().toUpperCase()
							.replace(" ", "_"));
					int numOfRows = (int) num_of_rows_spinner.getValue();
					int numOfColumns = (int) num_of_columns_spinner.getValue();
					int numOfMines = (int) num_of_mines_spinner.getValue();
					numOfMines = Math.min(numOfMines, numOfRows * numOfColumns);
					boolean enableTimeLimit = enable_time_limit_check_box.isSelected();
					int gameOverSeconds = (int) game_over_seconds_spinner.getValue();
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
