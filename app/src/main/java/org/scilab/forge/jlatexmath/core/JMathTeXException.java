package org.scilab.forge.jlatexmath.core;

public class JMathTeXException extends RuntimeException {
    protected JMathTeXException(String str) {
        super(str);
    }

    protected JMathTeXException(String str, Throwable th) {
        super(str, th);
    }
}
