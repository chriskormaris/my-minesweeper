package com.chriskormaris.myminesweeper.api.ai;

/*
 * Represents a literal; a variable
 */
public class Literal implements Comparable<Literal> {

	private final String name;
	private final boolean isNegated;

	public Literal(String name, boolean neg) {
		this.name = name;
		this.isNegated = neg;
	}

	public boolean isNegated() {
		return this.isNegated;
	}

	public String getName() {
		return this.name;
	}

	@Override
	public String toString() {
		if(this.isNegated) return "NOT " + this.name;
		else return this.name;
	}

	@Override
	public boolean equals(Object obj) {
		Literal l = (Literal)obj;
		if(l.getName().equals(this.name) && l.isNegated() == this.isNegated) return true;
		else return false;
	}

	@Override
	public int hashCode() {
		if(this.isNegated) return this.name.hashCode() + 1;
		else return this.name.hashCode();
	}

	@Override
	public int compareTo(Literal x) {
		int a = 0;
		int b = 0;

		if (x.isNegated()) {
			a = 1;
		}

		if (this.isNegated()) {
			b = 1;
		}

		return x.getName().compareTo(name) + a - b;
	}

}
