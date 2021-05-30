package ai;

import java.util.Vector;
import java.util.concurrent.Callable;

public class CheckNewSubclauses implements Callable<Boolean> {

	private Vector<CNFSubClause> new_subclauses_for_ci_cj;
	private Vector<CNFSubClause> newsubclauses;
	private CNFClause clauses;
		
    public CheckNewSubclauses(Vector<CNFSubClause> new_subclauses_for_ci_cj,
			Vector<CNFSubClause> newsubclauses, CNFClause clauses) {
        this.new_subclauses_for_ci_cj =new_subclauses_for_ci_cj;
        this.newsubclauses = newsubclauses;
        this.clauses = clauses;
    }
    
    public Boolean call() {
    	return PLResolution.checkNewSubclauses(new_subclauses_for_ci_cj, newsubclauses, clauses);
    }
    
}
