package com.chriskormaris.myminesweeper.api.ai.cnf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
 * A CNFClause consists of a conjunction of CNFSubClauses
 * And each CNFSubClause in turn consists of a disjunction of Literals
 */
public class CNFClause {

	private final List<CNFSubClause> subClauses = new ArrayList<>();

	public List<CNFSubClause> getSubClauses() {
		return this.subClauses;
	}

	boolean contains(CNFSubClause c) {
		for (CNFSubClause subClause : this.subClauses) {
			if (subClause.getLiterals().equals(c.getLiterals())) {
				return true;
			}
		}
		return false;
	}

	public boolean containsLiteral(Literal literal) {
		for (CNFSubClause cnfSubClause : subClauses) {
			if (cnfSubClause.getLiterals().size() == 1) {
				Iterator<Literal> iter = cnfSubClause.getLiterals().iterator();
				Literal otherLiteral = iter.next();
				if (literal.equals(otherLiteral)) {
					return true;
				}
			}
		}
		return false;
	}

}
