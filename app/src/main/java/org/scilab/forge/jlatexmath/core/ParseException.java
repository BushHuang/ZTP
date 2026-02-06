package org.scilab.forge.jlatexmath.core;

public class ParseException extends JMathTeXException {
    public ParseException(String str) {
        super(str);
    }

    public ParseException(String str, Throwable th) {
        super(str, th);
    }
}
