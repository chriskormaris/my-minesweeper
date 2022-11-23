package com.chriskormaris.myminesweeper.api.ai;

import com.chriskormaris.myminesweeper.api.enumeration.ResolutionResult;

import java.util.ArrayList;
import java.util.List;


public class PLResolution {


	// The Propositional Logic (PL) Resolution algorithm.
	// This resolution checks whether we can infer a literal from our Knowledge Base (KB).
	public static boolean resolution(CNFClause KB, Literal X) {
		System.out.println("Running PL Resolution for " + X + "...");

		// We create a CNFClause that contains all the clauses of our Knowledge Base
		CNFClause clauses = new CNFClause();
		clauses.getSubClauses().addAll(KB.getSubClauses());

		// ...plus a clause containing the negation of the literal we want to prove
		Literal XNegation = new Literal(X.getName(), !X.isNegated());
		CNFSubClause XNegationClause = new CNFSubClause();
		XNegationClause.getLiterals().add(XNegation);
		clauses.getSubClauses().add(XNegationClause);

		// System.out.println("We want to prove...");
		// X.print();

		boolean stop = false;
		// int step = 1;
		// We will try resolution till either we reach a contradiction or cannot produce any new clauses.
		while (!stop) {
			List<CNFSubClause> newSubClauses = new ArrayList<>();
			List<CNFSubClause> subClauses = clauses.getSubClauses();

			// System.out.println("Step: " + step);
			// step++;

			// For every pair of clauses Ci, Cj...
			for (int i = 0; i < subClauses.size(); i++) {
				CNFSubClause Ci = subClauses.get(i);

				for (int j = i + 1; j < subClauses.size(); j++) {
					CNFSubClause Cj = subClauses.get(j);

					// ...we try to apply resolution, and we collect any new clauses
					List<CNFSubClause> resolvents = CNFSubClause.resolve(Ci, Cj);

					if (containsEmptySubClauseAndAddNew(resolvents, newSubClauses, clauses)) {
						CNFSubClause XClause = new CNFSubClause();
						XClause.getLiterals().add(X);
						KB.getSubClauses().add(XClause);
						return true;
					}

				}
			}

			boolean newClauseFound = false;

			// Check if any new clauses were produced in this loop
			for (int i = 0; i < newSubClauses.size(); i++) {
				if (!clauses.contains(newSubClauses.get(i))) {
					clauses.getSubClauses().addAll(newSubClauses);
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


	// This resolution checks whether we can infer both a literal and its negation, from our Knowledge Base (KB),
	// in the same loop, to reduce the complexity by half, in case we are interested in both literals.
	public static ResolutionResult resolutionParallel(CNFClause KB, Literal X) {
		// First, we create a CNFSubClause with X as the only literal
		CNFSubClause XClause = new CNFSubClause();
		XClause.getLiterals().add(X);

		// Now, do the same for "X" negated
		Literal XNeg = new Literal(X.getName(), !X.isNegated());
		CNFSubClause XNegationClause = new CNFSubClause();
		XNegationClause.getLiterals().add(XNeg);

		System.out.println("Running parallel PL Resolution for " + X + " and " + XNeg + "...");

		// We create a CNFClause that contains all the clauses of our Knowledge Base
		CNFClause clausesWithX = new CNFClause();
		clausesWithX.getSubClauses().addAll(KB.getSubClauses());
		clausesWithX.getSubClauses().add(XClause);

		// Now do the same for "a" negated
		CNFClause clausesWithXNegated = new CNFClause();
		clausesWithXNegated.getSubClauses().addAll(KB.getSubClauses());
		clausesWithXNegated.getSubClauses().add(XNegationClause);

		// System.out.println("We want to prove...");
		// X.print();
		// System.out.println("or...");
		// XNegation.print();

		boolean stopX = false;
		boolean stopXnegated = false;
		// int step = 1;
		// We will try resolution till either we reach a contradiction or cannot produce any new clauses.
		while (!(stopXnegated && stopX)) {
			List<CNFSubClause> newSubClausesForX = new ArrayList<>();
			List<CNFSubClause> newSubClausesForXnegated = new ArrayList<>();

			// System.out.println("Step: " + step);
			// step++;

			// For every pair of clauses Ci, Cj...
			for (int i = 0; i < KB.getSubClauses().size() + 1; i++) {

				for (int j = i + 1; j < KB.getSubClauses().size() + 1; j++) {

					CNFSubClause Ci = KB.getSubClauses().get(i);

					if (i < KB.getSubClauses().size() && j < KB.getSubClauses().size()) {
						CNFSubClause Cj = KB.getSubClauses().get(j);

						// ...we try to apply resolution, and we collect any new clauses
						List<CNFSubClause> resolventsForCiCj = CNFSubClause.resolve(Ci, Cj);

						if (containsEmptySubClauseAndAddNew(resolventsForCiCj, newSubClausesForX, clausesWithX)) {
							KB.getSubClauses().add(XNegationClause);
							return ResolutionResult.LITERAL_NOT_X;
						} else if (containsEmptySubClauseAndAddNew(resolventsForCiCj, newSubClausesForXnegated, clausesWithXNegated)) {
							KB.getSubClauses().add(XClause);
							return ResolutionResult.LITERAL_X;
						}

					} else if (i < KB.getSubClauses().size() && j == KB.getSubClauses().size()) {

						for (int k = j; k < clausesWithX.getSubClauses().size(); k++) {
							CNFSubClause Ck = clausesWithX.getSubClauses().get(k);
							List<CNFSubClause> resolventsForCiCk = CNFSubClause.resolve(Ci, Ck); // resolution.
							if (containsEmptySubClauseAndAddNew(resolventsForCiCk, newSubClausesForX, clausesWithX)) {
								KB.getSubClauses().add(XNegationClause);
								return ResolutionResult.LITERAL_NOT_X;
							}
						}

						for (int k = j; k < clausesWithXNegated.getSubClauses().size(); k++) {
							CNFSubClause Ck = clausesWithXNegated.getSubClauses().get(k);
							List<CNFSubClause> resolventsForCiCk = CNFSubClause.resolve(Ci, Ck); // resolution.
							if (containsEmptySubClauseAndAddNew(resolventsForCiCk, newSubClausesForX, clausesWithXNegated)) {
								KB.getSubClauses().add(XClause);
								return ResolutionResult.LITERAL_X;
							}
						}

					}

				}
			}

			boolean newClausesFoundForX = false;
			// Check if any new clauses were produced in this loop
			if (newSubClausesForX.size() > 0) {
				clausesWithX.getSubClauses().addAll(newSubClausesForX);
				newClausesFoundForX = true;
			}

			// If not, then Knowledge Base does not logically infer the literal we wanted to prove
			if (!newClausesFoundForX) {
				// System.out.println("New clauses for A were not found.");
				stopX = true;
			}

			// Now, do the same for A negated

			boolean newClausesFoundForXnegated = false;
			// Check if any new clauses were produced in this loop
			if (newSubClausesForX.size() > 0) {
				clausesWithXNegated.getSubClauses().addAll(newSubClausesForX);
				newClausesFoundForXnegated = true;
			}

			// If not, then Knowledge Base does not logically infer the literal we wanted to prove
			if (!newClausesFoundForXnegated) {
				// System.out.println("New clauses for A negated were not found.");
				stopXnegated = true;
			}
		}
		return ResolutionResult.NONE;
	}


	// It checks if the "new_subclauses_for_ci_cj" argument contains any empty CNFSubClause.
	// Also, the "newSubClauses" argument may increase in volume with new sub-clauses,
	// The outside parameter of "newSubClauses" will be exactly the same as the inside one, in the memory,
	// since it is passed by reference using a List collection.
	public static boolean containsEmptySubClauseAndAddNew(
			List<CNFSubClause> resolvents,
			List<CNFSubClause> newSubClauses,
			CNFClause clauses
	) {

		// We check the new sub-clauses...
		for (CNFSubClause resolvent : resolvents) {
			// ...and if an empty sub-clause has been generated we have reached contradiction; 
			// and the literal has been proven
			if (resolvent.isEmpty()) {
            	/*
                System.out.println("----------------------------------");
                System.out.println("Resolution produced:");
                System.out.println("Empty sub-clause!!!");
                System.out.println("----------------------------------");
                */
				return true;
			}

			// All clauses produced that don't exist already are added
			if (!newSubClauses.contains(resolvent) && !clauses.contains(resolvent)) {
            	/*
                System.out.println("----------------------------------");
                System.out.println("Resolution produced:");
                newsubclause.print();
                */
				newSubClauses.add(resolvent);
				// System.out.println("----------------------------------");
			}

		}

		return false;
	}


}
