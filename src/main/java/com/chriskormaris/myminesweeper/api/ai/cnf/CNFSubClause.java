package com.chriskormaris.myminesweeper.api.ai.cnf;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;


/*
 * A CNFSubClause in turn consists of a disjunction of literals
 */
public class CNFSubClause implements Comparable<CNFSubClause> {
	private final Set<Literal> literals = new HashSet<>();

	public Set<Literal> getLiterals() {
		return this.literals;
	}

	public Iterator<Literal> getLiteralsList() {
		return literals.iterator();
	}

	public boolean isEmpty() {
		return this.literals.isEmpty();
	}

	@Override
	public String toString() {
		StringBuilder output = new StringBuilder();
		for (Literal l : this.literals) {
			output.append(l).append(" ");
		}
		return output.toString();
	}

	/* Applies resolution on two CNFSubClauses
	 * The resulting clause will contain all the literals of both CNFSubclauses
	 * except the pair of literals that are a negation of each other.
	 */
	public static List<CNFSubClause> resolve(CNFSubClause C1, CNFSubClause C2) {
		List<CNFSubClause> newSubClause = new ArrayList<>();

		//The iterator goes through all Literals of the first clause
		for (Literal l : C1.getLiterals()) {
			Literal m = new Literal(l.getName(), !l.isNegated()); // negated l

			// If the second clause contains the negation of a Literal in the first clause
			if (C2.getLiterals().contains(m)) {
				// We construct a new clause that contains all the literals of both CNFSubclauses...
				Set<Literal> C1exceptL = new HashSet<>(C1.getLiterals());
				C1exceptL.remove(l); // remove l

				Set<Literal> C2exceptM = new HashSet<>(C2.getLiterals());
				C2exceptM.remove(m); // remove m

				// Normally we have to remove duplicates of the same literal;
				// the new clause must not contain the same literal more than once
				// But since we use HashSet only one copy of a literal will be contained anyway
				CNFSubClause result = new CNFSubClause();

				result.getLiterals().addAll(C1exceptL);
				result.getLiterals().addAll(C2exceptM);

				newSubClause.add(result);
			}

		} // The loop runs for all literals, producing a different new clause
		// for each different pair of literals that negate each other

		return newSubClause;
	}

	@Override
	public boolean equals(Object obj) {
		CNFSubClause c = (CNFSubClause) obj;

		if (c.getLiterals().size() != this.getLiterals().size()) {
			return false;
		}

		for (Literal lit : c.getLiterals()) {
			if (!this.getLiterals().contains(lit)) {
				return false;
			}
		}

		return true;
	}

	@Override
	public int hashCode() {
		int code = 0;
		for (Literal l : this.literals) {
			code += l.hashCode();
		}

		return code;
	}

	@Override
	public int compareTo(CNFSubClause x) {
		int cmp = 0;

		Iterator<Literal> iter = x.getLiteralsList();

		while (iter.hasNext()) {
			Literal lit = iter.next();

			Iterator<Literal> iter2 = this.getLiterals().iterator();

			while (iter2.hasNext()) {
				Literal lit2 = iter2.next();
				cmp = cmp + lit.compareTo(lit2);
			}
		}

		return cmp;
	}

}
