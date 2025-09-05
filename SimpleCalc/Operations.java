package main.SimpleCalc;

public enum Operations {
    ADD("ADD"),
    SUBTRACT("SUBTRACT"),
    DIVIDE("DIVIDE"),
    MULTIPLY("MULTIPLY"),
    ALL("ALL");

    protected String name;

    private Operations(String name) {
        this.name = name;
    }

}
