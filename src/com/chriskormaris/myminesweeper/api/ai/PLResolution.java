package com.chriskormaris.myminesweeper.api.ai;

import com.chriskormaris.myminesweeper.api.enumeration.PLResolutionResult;

import java.util.Vector;


public class PLResolution {


	// The Propositional Logic (PL) Resolution algorithm.
	// This resolution checks whether we can infer a literal from our Knowledge Base (KB).
	public static boolean PL_Resolution(CNFClause KB, Literal X) {
		// We create a CNFClause that contains all the clauses of our Knowledge Base
		CNFClause clauses = new CNFClause();
		clauses.getSubclauses().addAll(KB.getSubclauses());

		// ...plus a clause containing the negation of the literal we want to prove
		Literal XNegation = new Literal(X.getName(), !X.getNeg());
		CNFSubClause XNegationClause = new CNFSubClause();
		XNegationClause.getLiterals().add(XNegation);
		clauses.getSubclauses().add(XNegationClause);

		// System.out.println("We want to prove...");
		// a.print();

		boolean stop = false;
		// int step = 1;
		// We will try resolution till either we reach a contradiction or cannot produce any new clauses.
		while (!stop) {
			Vector<CNFSubClause> newsubclauses = new Vector<>();
			Vector<CNFSubClause> subclauses = clauses.getSubclauses();

			// System.out.println("Step: " + step);
			// step++;
			// For every pair of clauses Ci, Cj...
			for (int i = 0; i < subclauses.size(); i++) {
				CNFSubClause Ci = subclauses.get(i);

				for (int j = i + 1; j < subclauses.size(); j++) {
					CNFSubClause Cj = subclauses.get(j);

					// ...we try to apply resolution and we collect any new clauses
					Vector<CNFSubClause> new_subclauses_for_ci_cj = CNFSubClause.resolution(Ci, Cj);

					if (checkNewSubclauses(new_subclauses_for_ci_cj, newsubclauses, clauses)) {
						CNFSubClause XClause = new CNFSubClause();
						XClause.getLiterals().add(X);
						KB.getSubclauses().add(XClause);
						return true;
					}

				}
			}

			boolean newClauseFound = false;

			// Check if any new clauses were produced in this loop
			for (int i = 0; i < newsubclauses.size(); i++) {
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
	// This resolution checks whether we can infer both a literal and its negation from our Knowledge Base (KB).
	public static PLResolutionResult PL_Resolution_Parallel(CNFClause KB, Literal X) {
		// We create a CNFClause that contains all the clauses of our Knowledge Base
		CNFClause clauses_X = new CNFClause();
		clauses_X.getSubclauses().addAll(KB.getSubclauses());

		CNFClause clauses_X_neg = new CNFClause();
		clauses_X_neg.getSubclauses().addAll(KB.getSubclauses());

		// ...plus a clause containing the negation of the literal we want to prove
		CNFSubClause XClause = new CNFSubClause();
		XClause.getLiterals().add(X);
		clauses_X.getSubclauses().add(XClause);

		Literal XNegation = new Literal(X.getName(), !X.getNeg());
		CNFSubClause XNegationClause = new CNFSubClause();
		XNegationClause.getLiterals().add(XNegation);
		clauses_X_neg.getSubclauses().add(XNegationClause);

		// System.out.println("We want to prove...");
		// X.print();
		// System.out.println("or...");
		// XNegation.print();

		boolean stop_X = false;
		boolean stop_X_neg = false;
		// int step = 1;
		// We will try resolution till either we reach a contradiction or cannot produce any new clauses.
		while (!(stop_X_neg && stop_X)) {
			Vector<CNFSubClause> newsubclauses_X = new Vector<>();

			Vector<CNFSubClause> newsubclauses_X_neg = new Vector<>();

			// System.out.println("Step: " + step);
			// step++;
			// For every pair of clauses Ci, Cj...
			for (int i = 0; i < KB.getSubclauses().size() + 1; i++) {

				for (int j = i + 1; j < KB.getSubclauses().size() + 1; j++) {

					if (i < KB.getSubclauses().size() && j < KB.getSubclauses().size()) {
						CNFSubClause Ci = KB.getSubclauses().get(i);
						CNFSubClause Cj = KB.getSubclauses().get(j);

						// ...we try to apply resolution and we collect any new clauses
						Vector<CNFSubClause> new_subclauses_for_ci_cj = CNFSubClause.resolution(Ci, Cj);

						if (checkNewSubclauses(new_subclauses_for_ci_cj, newsubclauses_X, clauses_X)) {
							KB.getSubclauses().add(XNegationClause);
							return PLResolutionResult.LITERAL_NOT_X;
						} else if (checkNewSubclauses(new_subclauses_for_ci_cj, newsubclauses_X_neg, clauses_X_neg)) {
							KB.getSubclauses().add(XClause);
							return PLResolutionResult.LITERAL_X;
						}

					} else if (i < KB.getSubclauses().size() && j == KB.getSubclauses().size()) {
						CNFSubClause Ci = KB.getSubclauses().get(i);

						// ...we try to apply resolution and we collect any new clauses
						Vector<CNFSubClause> new_subclauses_for_ci_X = CNFSubClause.resolution(Ci, XClause);
						Vector<CNFSubClause> new_subclauses_for_ci_X_neg = CNFSubClause.resolution(Ci, XNegationClause);

						if (checkNewSubclauses(new_subclauses_for_ci_X, newsubclauses_X, clauses_X)) {
							KB.getSubclauses().add(XNegationClause);
							return PLResolutionResult.LITERAL_NOT_X;
						} else if (checkNewSubclauses(new_subclauses_for_ci_X_neg, newsubclauses_X_neg, clauses_X_neg)) {
							KB.getSubclauses().add(XClause);
							return PLResolutionResult.LITERAL_X;
						}

					}

				}
			}

			boolean newClauseFound_X = false;
			// Check if any new clauses were produced in this loop
			for (int i = 0; i < newsubclauses_X.size(); i++) {
				if (!clauses_X.contains(newsubclauses_X.get(i))) {
					clauses_X.getSubclauses().addAll(newsubclauses_X);
					newClauseFound_X = true;
				}
			}
			// If not then Knowledge Base does not logically infer the literal we wanted to prove
			if (!newClauseFound_X) {
				// System.out.println("Not found new clauses");
				stop_X = true;
			}

			boolean newClauseFound_X_neg = false;
			// Check if any new clauses were produced in this loop
			for (int i = 0; i < newsubclauses_X_neg.size(); i++) {
				if (!clauses_X_neg.contains(newsubclauses_X_neg.get(i))) {
					clauses_X_neg.getSubclauses().addAll(newsubclauses_X_neg);
					newClauseFound_X_neg = true;
				}
			}
			// If not then Knowledge Base does not logically infer the literal we wanted to prove
			if (!newClauseFound_X_neg) {
				// System.out.println("Not found new clauses");
				stop_X_neg = true;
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
