package utility;

// import java.io.File;

import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import minesweeper.Cell;


public class Utilities {

    public static int getRowFromPosition(String position) {
        // example: 02, column = 2, row = 0
        // example: 12, column = 2, row = 1
        return Integer.parseInt(String.valueOf(position.charAt(0)));
    }

    public static int getColumnFromPosition(String position) {
        // example: 02, column = 2, row = 0
        // example: 12, column = 2, row = 1
        return Integer.parseInt(String.valueOf(position.charAt(1)));
    }

	/*
	public static int getRowFromPosition(String position) {
		// example: 2, column = 2, row = 0
		// example: 12, column = 2, row = 1
		return (position.length() == 1) ? 0 : (int) position.charAt(0);
	}
	
	public static int getColumnFromPosition(String position) {
		// example: 2, column = 2, row = 0
		// example: 12, column = 2, row = 1
		return (position.length() == 1) ? position.charAt(0) : (int) position.charAt(1);
	}
	*/

    public static Cell[][] copyGameBoard(Cell[][] otherGameBoard) {
        int n1 = otherGameBoard.length;
        int n2 = otherGameBoard[0].length;

        Cell[][] newGameBoard = new Cell[n1][n2];
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                newGameBoard[i][j] = new Cell(otherGameBoard[i][j]);
            }
        }
        return newGameBoard;
    }

    public static boolean checkEqualGameBoards(Cell[][] gameBoard, Cell[][] otherGameBoard) {
        int n1 = gameBoard.length;
        int n2 = gameBoard[0].length;

        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                if (gameBoard[i][j].getValue() != otherGameBoard[i][j].getValue()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static synchronized void playSound(final String path) {

        try {
            URL defaultSound = Utilities.class.getResource("/sounds/" + path);

            // File soundFile = new File(defaultSound.toURI());
            // System.out.println("soundFile: " + soundFile);  // check the URL!

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(defaultSound);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (Exception ex) {
            // ex.printStackTrace();
            System.err.println(ex.getMessage());
        }

    }

    public static <T> List<T> union(List<T> list1, List<T> list2) {
        Set<T> set = new HashSet<T>();

        set.addAll(list1);
        set.addAll(list2);

        return new ArrayList<T>(set);
    }

    public static <T> List<T> intersection(List<T> list1, List<T> list2) {
        List<T> list = new ArrayList<T>();

        for (T t : list1) {
            if (list2.contains(t)) {
                list.add(t);
            }
        }

        return list;
    }

}
