package com.chriskormaris.myminesweeper.api.ai;

/*
 * Represents a literal; a variable
 */
public class Literal implements Comparable<Literal> {

    // The name of the literal
    private String name;

    // Whether the literal is negated; if negation is true then it is negated
    private boolean negation;

    public Literal(String name, boolean neg) {
        this.name = name;
        this.negation = neg;
    }

    public void print() {
        if (negation)
            System.out.println("NOT_" + name);
        else
            System.out.println(name);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String n) {
        this.name = n;
    }

    public boolean getNeg() {
        return this.negation;
    }

    public void setNeg(boolean b) {
        this.negation = b;
    }

    //Override
    public boolean equals(Object obj) {
        Literal l = (Literal) obj;

        return l.getName().compareTo(this.name) == 0 && l.getNeg() == this.negation;

    }

    //@Override
    public int hashCode() {
        if (this.negation) {
            return this.name.hashCode() + 1;
        } else {
            return this.name.hashCode();
        }
    }

    //@Override
    public int compareTo(Literal x) {
        int a = 0;
        int b = 0;

        if (x.getNeg())
            a = 1;

        if (this.getNeg())
            b = 1;

        return x.getName().compareTo(name) + a - b;
    }

    public String toString() {
        return (negation ? "not" : "") + name;
    }

}
