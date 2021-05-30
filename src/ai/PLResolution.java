package ai;

import java.util.Vector;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import enumerations.PLResolutionResult;


public class PLResolution {
	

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
            
            // System.out.println("Step: " + step);
            // step++;
            // For every pair of clauses Ci, Cj...
            for (int i = 0; i < subclauses.size(); i++) {
                CNFSubClause Ci = subclauses.get(i);
                
                for (int j = i+1; j < subclauses.size(); j++) {
                    CNFSubClause Cj = subclauses.get(j);
                    
                    // ...we try to apply resolution and we collect any new clauses
                    Vector<CNFSubClause> new_subclauses_for_ci_cj = CNFSubClause.resolution(Ci, Cj);
                    
                    if (checkNewSubclauses(new_subclauses_for_ci_cj, newsubclauses, clauses)) {
                    	return true;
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
    
    
   	// The Propositional Logic (PL) Resolution algorithm.
    // This resolution checks whether we can infer a literal and its negation from our Knowledge Base (KB).
    public static PLResolutionResult PL_Resolution_Parallel(CNFClause KB, Literal a) {
        // We create a CNFClause that contains all the clauses of our Knowledge Base
    	CNFClause clauses_a = new CNFClause();
        
        CNFClause clauses_a_neg = new CNFClause();
        
        // ...plus a clause containing the negation of the literal we want to prove
        CNFSubClause aClause = new CNFSubClause();
        aClause.getLiterals().add(a);
        clauses_a.getSubclauses().add(aClause);
        
        Literal aNegation = new Literal(a.getName(), !a.getNeg());
        CNFSubClause aNegationClause = new CNFSubClause();
        aNegationClause.getLiterals().add(aNegation);
        clauses_a_neg.getSubclauses().add(aNegationClause);
        
        // System.out.println("We want to prove...");
        // a.print();
        // System.out.println("or...");
        // aNegation.print();
        
        boolean stop_a = false;
        boolean stop_a_neg = false;
        // int step = 1;
        // We will try resolution till either we reach a contradiction or cannot produce any new clauses.
        while (!(stop_a_neg && stop_a)) {
        	Vector<CNFSubClause> newsubclauses_a = new Vector<CNFSubClause>();
            
            Vector<CNFSubClause> newsubclauses_a_neg = new Vector<CNFSubClause>();
            
            // System.out.println("Step: " + step);
            // step++;
            // For every pair of clauses Ci, Cj...
            for (int i = 0; i < KB.getSubclauses().size() + 1; i++) {

                for (int j = i+1; j < KB.getSubclauses().size() + 1; j++) {

                	if (i < KB.getSubclauses().size() && j < KB.getSubclauses().size()) {
                		CNFSubClause Ci = KB.getSubclauses().get(i);
                		CNFSubClause Cj = KB.getSubclauses().get(j);
                		
                        // ...we try to apply resolution and we collect any new clauses
                		Vector<CNFSubClause> new_subclauses_for_ci_cj = CNFSubClause.resolution(Ci, Cj);
                		
                		/*
                		if (checkNewSubclauses(new_subclauses_for_ci_cj, newsubclauses_a, clauses_a)) {
                			return PLResolutionResult.LITERAL_NOT_A;
                		}
                		else if (checkNewSubclauses(new_subclauses_for_ci_cj, newsubclauses_a_neg, clauses_a_neg)) {
                			return PLResolutionResult.LITERAL_A;
                		}
                		*/
                		
                		// Implementation using 2 threads.
                		ExecutorService pool = Executors.newFixedThreadPool(2);
                		Future<Boolean> check_a = pool.submit(new CheckNewSubclauses(new_subclauses_for_ci_cj, newsubclauses_a, clauses_a));
                		Future<Boolean> check_a_neg = pool.submit(new CheckNewSubclauses(new_subclauses_for_ci_cj, newsubclauses_a_neg, clauses_a_neg));
                		Boolean containsLiteral_a = false;
                		Boolean containsLiteral_a_neg = false;
            		    try {
            		    	containsLiteral_a = check_a.get();
            		    	containsLiteral_a_neg = check_a_neg.get();            	 
            	        } catch (InterruptedException | ExecutionException ex) {
            	            ex.printStackTrace();
            	        }
            	        pool.shutdown();
            		    if (containsLiteral_a) {
            		    	return PLResolutionResult.LITERAL_NOT_A;
            		    } else if (containsLiteral_a_neg) {
            		    	return PLResolutionResult.LITERAL_A;
            		    }
            		    
                	} else if (i == KB.getSubclauses().size() && j < KB.getSubclauses().size()) {
                		CNFSubClause Cj = KB.getSubclauses().get(j);

                		// ...we try to apply resolution and we collect any new clauses
                		Vector<CNFSubClause> new_subclauses_for_a_cj = CNFSubClause.resolution(aClause, Cj);
                		Vector<CNFSubClause> new_subclauses_for_a_neg_cj = CNFSubClause.resolution(aNegationClause, Cj);
                		
                		/*
                		if (checkNewSubclauses(new_subclauses_for_a_cj, newsubclauses_a, clauses_a)) {
                			return PLResolutionResult.LITERAL_NOT_A;
                		}
                		else if (checkNewSubclauses(new_subclauses_for_a_neg_cj, newsubclauses_a_neg, clauses_a_neg)) {
                			return PLResolutionResult.LITERAL_A;
                		}
                		*/
                		
                		// Implementation using 2 threads.
                		ExecutorService pool = Executors.newFixedThreadPool(2);
                		Future<Boolean> check_a = pool.submit(new CheckNewSubclauses(new_subclauses_for_a_cj, newsubclauses_a, clauses_a));
                		Future<Boolean> check_a_neg = pool.submit(new CheckNewSubclauses(new_subclauses_for_a_neg_cj, newsubclauses_a_neg, clauses_a_neg));
                		Boolean containsLiteral_a = false;
                		Boolean containsLiteral_a_neg = false;
            		    try {
            		    	containsLiteral_a = check_a.get();
            		    	containsLiteral_a_neg = check_a_neg.get();            	 
            	        } catch (InterruptedException | ExecutionException ex) {
            	            ex.printStackTrace();
            	        }
            	        pool.shutdown();
            		    if (containsLiteral_a) {
            		    	return PLResolutionResult.LITERAL_NOT_A;
            		    } else if (containsLiteral_a_neg) {
            		    	return PLResolutionResult.LITERAL_A;
            		    }
            		    
                	} else if (i < KB.getSubclauses().size() && j == KB.getSubclauses().size()) {
                		CNFSubClause Ci = KB.getSubclauses().get(i);

                		// ...we try to apply resolution and we collect any new clauses
                		Vector<CNFSubClause> new_subclauses_for_ci_a = CNFSubClause.resolution(Ci, aClause);
                		Vector<CNFSubClause> new_subclauses_for_ci_a_neg = CNFSubClause.resolution(Ci, aNegationClause);
                		
                		/*
                		if (checkNewSubclauses(new_subclauses_for_ci_a, newsubclauses_a, clauses_a)) {
                			return PLResolutionResult.LITERAL_NOT_A;
                		}
                		else if (checkNewSubclauses(new_subclauses_for_ci_a_neg, newsubclauses_a_neg, clauses_a_neg)) {
                			return PLResolutionResult.LITERAL_A;
                		}
                		*/
                		
                		// Implementation using 2 threads.
                		ExecutorService pool = Executors.newFixedThreadPool(2);
                		Future<Boolean> check_a = pool.submit(new CheckNewSubclauses(new_subclauses_for_ci_a, newsubclauses_a, clauses_a));
                		Future<Boolean> check_a_neg = pool.submit(new CheckNewSubclauses(new_subclauses_for_ci_a_neg, newsubclauses_a_neg, clauses_a_neg));
                		Boolean containsLiteral_a = false;
                		Boolean containsLiteral_a_neg = false;
            		    try {
            		    	containsLiteral_a = check_a.get();
            		    	containsLiteral_a_neg = check_a_neg.get();            	 
            	        } catch (InterruptedException | ExecutionException ex) {
            	            ex.printStackTrace();
            	        }
            	        pool.shutdown();
            		    if (containsLiteral_a) {
            		    	return PLResolutionResult.LITERAL_NOT_A;
            		    } else if (containsLiteral_a_neg) {
            		    	return PLResolutionResult.LITERAL_A;
            		    }
            		    
                	} 
                	/*
                	else if (i == KB.getSubclauses().size() && j == KB.getSubclauses().size()) {
            			System.out.println("Running redundant resolution...");

                		// ...we try to apply resolution and we collect any new clauses
                		Vector<CNFSubClause> new_subclauses_for_a_a = CNFSubClause.resolution(aClause, aClause);
                		Vector<CNFSubClause> new_subclauses_for_a_neg_a_neg = CNFSubClause.resolution(aNegationClause, aNegationClause);
                		
                		// if (checkNewSubclauses(new_subclauses_for_a_a, newsubclauses_a, clauses_a)) {
                		//	  System.out.println("Redundant return: LITERAL_NOT_A");
                		//	  return PLResolutionResult.LITERAL_NOT_A;
                		// }
                		// else if (checkNewSubclauses(new_subclauses_for_a_neg_a_neg, newsubclauses_a_neg, clauses_a_neg)) {
                		//	  System.out.println("Redundant return: LITERAL_A");
                		//	  return PLResolutionResult.LITERAL_A;
                		// }
                		
                		// Implementation using 2 threads.
                		ExecutorService pool = Executors.newFixedThreadPool(2);
                		Future<Boolean> check_a = pool.submit(new CheckNewSubclauses(new_subclauses_for_a_a, newsubclauses_a, clauses_a));
                		Future<Boolean> check_a_neg = pool.submit(new CheckNewSubclauses(new_subclauses_for_a_neg_a_neg, newsubclauses_a_neg, clauses_a_neg));
                		Boolean containsLiteral_a = false;
                		Boolean containsLiteral_a_neg = false;
            		    try {
            		    	containsLiteral_a = check_a.get();
            		    	containsLiteral_a_neg = check_a_neg.get();            	 
            	        } catch (InterruptedException | ExecutionException ex) {
            	            ex.printStackTrace();
            	        }
            	        pool.shutdown();
            		    if (containsLiteral_a) {
            		    	return PLResolutionResult.LITERAL_NOT_A;
            		    } else if (containsLiteral_a_neg) {
            		    	return PLResolutionResult.LITERAL_A;
            		    }
            		    
                	}
                	*/
                    
                }
            }                        
            
            
            boolean newClauseFound_a = false;
            // Check if any new clauses were produced in this loop
            for (int i = 0; i < newsubclauses_a.size(); i++) {
                if (!clauses_a.contains(newsubclauses_a.get(i))) {
                    clauses_a.getSubclauses().addAll(newsubclauses_a);                    
                    newClauseFound_a = true;
                }
            }
            // If not then Knowledge Base does not logically infer the literal we wanted to prove
            if (!newClauseFound_a) {
                // System.out.println("Not found new clauses");
                stop_a = true;
            }
            
            boolean newClauseFound_a_neg = false;
            // Check if any new clauses were produced in this loop
            for (int i = 0; i < newsubclauses_a_neg.size(); i++) {
                if (!clauses_a_neg.contains(newsubclauses_a_neg.get(i))) {
                    clauses_a_neg.getSubclauses().addAll(newsubclauses_a_neg);                    
                    newClauseFound_a_neg = true;
                }
            }
            // If not then Knowledge Base does not logically infer the literal we wanted to prove
            if (!newClauseFound_a_neg) {
                // System.out.println("Not found new clauses");
                stop_a_neg = true;
            }
        }
        return PLResolutionResult.NONE;
    }

    
	public static boolean checkNewSubclauses(Vector<CNFSubClause> new_subclauses_for_ci_cj,
						Vector<CNFSubClause> newsubclauses, CNFClause clauses) {
		
		// We check the new subclauses...
        for (int k = 0; k < new_subclauses_for_ci_cj.size(); k++) {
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
        
        return false;
		
	}
    

}
