package minesweeper_gui;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;

import enumeration.GuiStyle;
import enumeration.PlayerType;
import utility.Constants;
import utility.GameParameters;


public class SettingsWindow extends JFrame {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6651737783332653136L;
	
	private JLabel guiStyleLabel;
	private JLabel enableSoundsLabel;
	private JLabel playerTypeLabel;
	// private JLabel cellColorLabel;
	// private JLabel probedCellColorLabel;
	private JLabel numOfRowsLabel;
	private JLabel numOfColumnsLabel;
	private JLabel numOfMinesLabel;
	private JLabel enableTimeLimitLabel;
	private JLabel gameOverSecondsLabel;

	private JComboBox<String> gui_style_drop_down;
	private JCheckBox enable_sounds_check_box;
	private JComboBox<String> player_type_drop_down;
	// private JComboBox<String> cell_color_drop_down;
	// private JComboBox<String> probed_cell_color_drop_down;
	
	SpinnerModel numOfRowsSpinnerModel = new SpinnerNumberModel(10, 5, 16, 1);     
	private JSpinner num_of_rows_spinner = new JSpinner(numOfRowsSpinnerModel);

	SpinnerModel numOfColumnsSpinnerModel = new SpinnerNumberModel(10, 5, 30, 1);     
	private JSpinner num_of_columns_spinner = new JSpinner(numOfColumnsSpinnerModel);
	
	SpinnerModel numOfMinesSpinnerModel = new SpinnerNumberModel(10, 0, 100, 1);     
	private JSpinner num_of_mines_spinner = new JSpinner(numOfMinesSpinnerModel);
	
	private JCheckBox enable_time_limit_check_box;

	SpinnerModel gameOverSecondsSpinnerModel = new SpinnerNumberModel(100, 1, 1200, 1);     
	private JSpinner gameover_seconds_spinner = new JSpinner(gameOverSecondsSpinnerModel);
	
	private JButton apply;
	private JButton cancel;
	
	private EventHandler handler;
	
	public static int width = 480;
	public static int height = 430;
	
	
	public SettingsWindow() {
		super("Settings");
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLayout(null);
		setSize(width, height);
		setLocationRelativeTo(null);
		setResizable(false);
		
		handler = new EventHandler();
		
		/* Get selected values. */
		GuiStyle selectedGuiStyle = MinesweeperGUI.gameParameters.getGuiStyle();
		boolean enableSounds = MinesweeperGUI.gameParameters.isEnableSounds();
		PlayerType selectedPlayerType = MinesweeperGUI.gameParameters.getPlayerType();
		int numOfRows = MinesweeperGUI.gameParameters.getNumOfRows();
		int numOfColumns = MinesweeperGUI.gameParameters.getNumOfColumns();
		int numOfMines = MinesweeperGUI.gameParameters.getNumOfMines();
		boolean enableTimeLimit = MinesweeperGUI.gameParameters.isEnableTimeLimit();
		int gameOverSeconds = MinesweeperGUI.gameParameters.getGameOverSeconds();
		/*----------*/
		
		/* Initialize labels. */
		guiStyleLabel = new JLabel("GUI style");
		enableSoundsLabel = new JLabel("Sounds");
		playerTypeLabel = new JLabel("Player type");
		// cellColorLabel = new JLabel("Cell color");
		// probedCellColorLabel = new JLabel("Probed cell color");
		numOfRowsLabel = new JLabel("Number of rows");
		numOfColumnsLabel = new JLabel("Number of columns");
		numOfMinesLabel = new JLabel("Number of mines");
		enableTimeLimitLabel = new JLabel("Time limit");
		gameOverSecondsLabel = new JLabel("Game Over seconds");
		/*----------*/
		
		/* Add labels. */
		add(guiStyleLabel);
		add(enableSoundsLabel);
		add(playerTypeLabel);
		// add(cellColorLabel);
		// add(probedCellColorLabel);
		add(numOfRowsLabel);
		add(numOfColumnsLabel);
		add(numOfMinesLabel);
		add(enableTimeLimitLabel);
		add(gameOverSecondsLabel);
		/*----------*/
		
		/* Initialize input items. */
		
		/*----------*/
		gui_style_drop_down = new JComboBox<String>();
		gui_style_drop_down.addItem("Cross-platform style");
		gui_style_drop_down.addItem("Nimbus style");
		
		if (selectedGuiStyle == GuiStyle.CROSS_PLATFORM_STYLE)
			gui_style_drop_down.setSelectedIndex(0);
		else if (selectedGuiStyle == GuiStyle.NIMBUS_STYLE)
			gui_style_drop_down.setSelectedIndex(1);
		/*----------*/
		
		/*----------*/
		enable_sounds_check_box = new JCheckBox();
		enable_sounds_check_box.setSelected(enableSounds);
		/*----------*/
		
		/*----------*/
		player_type_drop_down = new JComboBox<String>();
		player_type_drop_down.addItem("Human");
		player_type_drop_down.addItem("Fast AI");
		player_type_drop_down.addItem("PL Resolution AI");
		
		if (selectedPlayerType == PlayerType.HUMAN)
			player_type_drop_down.setSelectedIndex(0);
		else if (selectedPlayerType == PlayerType.FAST_AI)
			player_type_drop_down.setSelectedIndex(1);
		else if (selectedPlayerType == PlayerType.PL_RESOLUTION_AI)
			player_type_drop_down.setSelectedIndex(2);
		/*----------*/
		
		/*----------*/
		// cell_color_drop_down = new JComboBox<String>();
		// cell_color_drop_down.addItem("Dark Green");
		// cell_color_drop_down.addItem("Black");
		// cell_color_drop_down.addItem("Dark Gray");
		// cell_color_drop_down.addItem("Gray");
		/*----------*/
		
		/*----------*/
		// probed_cell_color_drop_down = new JComboBox<String>();
		// probed_cell_color_drop_down.addItem("White");
		// probed_cell_color_drop_down.addItem("Light Gray");
		// probed_cell_color_drop_down.addItem("Pink");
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
		// add(cell_color_drop_down);
		// add(probed_cell_color_drop_down);
		add(num_of_rows_spinner);
		add(num_of_columns_spinner);
		add(num_of_mines_spinner);
		add(enable_time_limit_check_box);
		add(gameover_seconds_spinner);
		/*----------*/

		/* Set bounds for labels. */
		guiStyleLabel.setBounds(25, 25, 205, 25);
		enableSoundsLabel.setBounds(25, 60, 205, 25);
		playerTypeLabel.setBounds(25, 95, 205, 25);
		// cellColorLabel.setBounds(25, 130, 205, 25);
		// probedCellColorLabel.setBounds(25, 165, 205, 25);
		numOfRowsLabel.setBounds(25, 130, 235, 25);
		numOfColumnsLabel.setBounds(25, 165, 205, 25);
		numOfMinesLabel.setBounds(25, 205, 205, 25);
		enableTimeLimitLabel.setBounds(25, 235, 205, 25);
		gameOverSecondsLabel.setBounds(25, 270, 205, 25);
		/*----------*/
		
		/* Set bounds for input items. */
		gui_style_drop_down.setBounds(225, 25, 180, 25);
		enable_sounds_check_box.setBounds(225, 65, 180, 25);
		player_type_drop_down.setBounds(225, 100, 180, 25);
		// cell_color_drop_down.setBounds(225, 135, 180, 20);
		// probed_cell_color_drop_down.setBounds(225, 170, 180, 25);
		num_of_rows_spinner.setBounds(225, 135, 180, 25);
		num_of_columns_spinner.setBounds(225, 170, 180, 25);
		num_of_mines_spinner.setBounds(225, 205, 180, 25);
		enable_time_limit_check_box.setBounds(225, 240, 180, 25);
		gameover_seconds_spinner.setBounds(225, 275, 180, 25);
		/*----------*/
		
		apply = new JButton("Apply");
		cancel = new JButton("Cancel");
		add(apply);
		add(cancel);
		
		int distance = 10;
		apply.setBounds((int) (width / 2) - 110 - (int) (distance / 2), 330, 100, 30);
		apply.addActionListener(handler);
		cancel.setBounds((int) (width / 2) - 10 + (int) (distance / 2), 330, 100, 30);
		cancel.addActionListener(handler);
	}

	
	private class EventHandler implements ActionListener {
		
		@Override
		public void actionPerformed(ActionEvent ev) {
			
			if (ev.getSource() == cancel) {
				dispose();
			}
			
			else if (ev.getSource() == apply) {
				try {
					
					GuiStyle guiStyle = 
						GuiStyle.valueOf(gui_style_drop_down.getSelectedItem().toString().toUpperCase().replace("-", "_").replace(" ", "_"));
					boolean enableSounds = enable_sounds_check_box.isSelected();
					PlayerType playerType = PlayerType.valueOf(player_type_drop_down.getSelectedItem().toString().toUpperCase().replace(" ", "_"));
					int numOfRows = (int) num_of_rows_spinner.getValue();
					int numOfColumns = (int) num_of_columns_spinner.getValue();
					int numOfMines = (int) num_of_mines_spinner.getValue();
					numOfMines = (numOfMines > numOfRows * numOfColumns) ? numOfRows * numOfColumns : numOfMines;
					boolean enableTimeLimit = enable_time_limit_check_box.isSelected();
					int gameOverSeconds = (int) gameover_seconds_spinner.getValue();
					int cellPixelSize = (Constants.SCREEN_SIZE.getHeight() >= 1080) 
							? Constants.BIG_SCREEN_CELL_PIXEL_SIZE : Constants.SMALL_SCREEN_CELL_PIXEL_SIZE;
					cellPixelSize = (numOfRows <= 12 || numOfColumns <= 12) ? cellPixelSize : Constants.SMALL_CELL_PIXEL_SIZE;
					
					// Change game parameters based on the settings.
					MinesweeperGUI.newGameParameters = new GameParameters(guiStyle, enableSounds, 
							playerType, numOfRows, numOfColumns, numOfMines, enableTimeLimit, gameOverSeconds, cellPixelSize); 
					
					JOptionPane.showMessageDialog(MinesweeperGUI.frame,
							"Game settings have been changed.\nThe changes will be applied in the next new game.",
							"", JOptionPane.INFORMATION_MESSAGE);
					dispose();
				}
				
				catch(Exception e) {
					System.err.println("ERROR : " + e.getMessage());
				}
				
			}  // else if.
			
		}  // action performed.
		
	}  // inner class.
	
}  // class end.

