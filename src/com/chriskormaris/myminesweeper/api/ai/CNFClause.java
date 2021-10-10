package com.chriskormaris.myminesweeper.api.ai;

import java.util.Iterator;
import java.util.Vector;

/*
 * A CNFClause consists of a conjunction of CNFSubClauses
 * And each CNFSubClause in turn consists of a disjunction of Literals
 */
public class CNFClause {
    public Vector<CNFSubClause> theClauses = new Vector<>();

    public Vector<CNFSubClause> getSubclauses() {
        return theClauses;
    }

    public boolean contains(CNFSubClause newS) {
        for (int i = 0; i < theClauses.size(); i++) {
            if (theClauses.get(i).getLiterals().equals(newS.getLiterals())) {
                return true;
            }
        }
        return false;
    }

    public boolean containsLiteral(Literal literal) {
        for (CNFSubClause cnfSubClause : theClauses) {
            if (cnfSubClause.getLiterals().size() == 1) {
                Iterator<Literal> iter = cnfSubClause.getLiterals().iterator();
                Literal otherLiteral = iter.next();
                if (literal.getName().equals(otherLiteral.getName()) && literal.getNeg() == otherLiteral.getNeg()) {
                    return true;
                }
            }
        }
        return false;
    }

}
