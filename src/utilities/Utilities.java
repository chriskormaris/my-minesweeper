package utilities;

// import java.io.File;
import java.net.URL;
import java.util.Vector;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import ai.CNFClause;
import ai.CNFSubClause;
import ai.Literal;
import minesweeper.Cell;


public class Utilities {
	
	
	public static String getPositionByRowCol(int row, int column) {
		String columnString = (char) (column + 65) + "";
		
		// We add '0' which is equal to 48 in decimal, 
		// so that we get the correct number.
		String rowString = (row + 1) + "";
		
		String position = columnString + rowString;
		
		return position;
	}
	
	// ALTERNATIVE
	/*
	public static String getPositionByRowCol(int row, int column) {
		return Constants.chessPositions[row][column];
	}
	*/
	
	public static int getRowFromPosition(String position) {
		// example: A2, column = 0, row = 1
		int row = Integer.parseInt(position.substring(1)) - 1;
		return row;
	}
	
	
	public static int getColumnFromPosition(String position) {
		// example: B1, column = 1, row = 0
		int column = (int) position.charAt(0) - 65;
		return column;
	}
	
	
	public static Cell[][] copyGameBoard(Cell[][] otherGameBoard) {
		int n1 = otherGameBoard.length;
		int n2 = otherGameBoard[0].length;
		
		Cell[][] newGameBoard = new Cell[n1][n2];
		for (int i=0; i<n1; i++) {
			for (int j=0; j<n2; j++) {
				newGameBoard[i][j] = new Cell(otherGameBoard[i][j]);
			}
		}
		return newGameBoard;
	}
	
	
	public static boolean checkEqualGameBoards(Cell[][] gameBoard, Cell[][] otherGameBoard) {
		int n1 = gameBoard.length;
		int n2 = gameBoard[0].length;
		
		for (int i=0; i<n1; i++) {
			for (int j=0; j<n2; j++) {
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
	   	     clip.start( );
	   	} catch (Exception ex) {
	   		// ex.printStackTrace();
	   	    System.err.println(ex.getMessage());
	   	}
   		
   	}
   	
   	
   	// The Propositional Logic (PL) Resolution algorithm.
    // This resolution checks whether we can infer a literal from our Knowledge Base (KB).
    public static boolean PL_Resolution(CNFClause KB, Literal a) {
        // We create a CNFClause that contains all the clauses of our Knowledge Base
        CNFClause clauses = new CNFClause();
        clauses.getSubclauses().addAll(KB.getSubclauses());
        
        // ...plus a clause containing the negation of the literal we want to prove
        Literal aCopy = new Literal(a.getName(), !a.getNeg());
        CNFSubClause aClause = new CNFSubClause();
        aClause.getLiterals().add(aCopy);
        clauses.getSubclauses().add(aClause);
        
        // System.out.println("We want to prove...");
        // a.print();
        
        boolean stop = false;
        // int step = 1;
        // We will try resolution till either we reach a contradiction or cannot produce any new clauses.
        while (!stop) {
            Vector<CNFSubClause> newsubclauses = new Vector<CNFSubClause>();
            Vector<CNFSubClause> subclauses = clauses.getSubclauses();
            
            // System.out.println("Step:" + step);
            // step++;
            // For every pair of clauses Ci, Cj...
            for (int i = 0; i < subclauses.size(); i++) {
                CNFSubClause Ci = subclauses.get(i);
                
                for (int j = i+1; j < subclauses.size(); j++) {
                    CNFSubClause Cj = subclauses.get(j);
                    
                    // ...we try to apply resolution and we collect any new clauses
                    Vector<CNFSubClause> new_subclauses_for_ci_cj = CNFSubClause.resolution(Ci, Cj);
                    
                    // We check the new subclauses...
                    for(int k = 0; k < new_subclauses_for_ci_cj.size(); k++) {
                        CNFSubClause newsubclause = new_subclauses_for_ci_cj.get(k);

                        // ...and if an empty subclause has been generated we have reached contradiction; and the literal has been proved
                        if (newsubclause.isEmpty()) {
                        	/*
                            System.out.println("----------------------------------");
                            System.out.println("Resolution between");
                            Ci.print();
                            System.out.println("and");
                            Cj.print();
                            System.out.println("produced:");
                            System.out.println("Empty subclause!!!");
                            System.out.println("----------------------------------");
                            */
                            return true;
                        }
                        
                        // All clauses produced that don't exist already are added
                        if (!newsubclauses.contains(newsubclause) && !clauses.contains(newsubclause)) {
                        	/*
                            System.out.println("----------------------------------");
                            System.out.println("Resolution between");
                            Ci.print();
                            System.out.println("and");
                            Cj.print();
                            System.out.println("produced:");
                            newsubclause.print();
                            */
                            newsubclauses.add(newsubclause);
                            // System.out.println("----------------------------------");
                        }
                    }
                }
            }
            
            boolean newClauseFound = false;

            // Check if any new clauses were produced in this loop
            for(int i = 0; i < newsubclauses.size(); i++) {
                if (!clauses.contains(newsubclauses.get(i))) {
                    clauses.getSubclauses().addAll(newsubclauses);                    
                    newClauseFound = true;
                }
            }

            // If not then Knowledge Base does not logically infer the literal we wanted to prove
            if (!newClauseFound) {
                // System.out.println("Not found new clauses");
                stop = true;
            }
        }
        return false;
    }

}
