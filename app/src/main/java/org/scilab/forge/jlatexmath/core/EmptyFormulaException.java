package org.scilab.forge.jlatexmath.core;

public class EmptyFormulaException extends Exception {
    public EmptyFormulaException() {
        super("Illegal operation with an empty Formula!");
    }
}
