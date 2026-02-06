package org.scilab.forge.jlatexmath.core;

public class InvalidDelimiterException extends JMathTeXException {
    protected InvalidDelimiterException(char c, String str) {
        super("The character '" + c + "' is mapped to a symbol with the name '" + str + "', but that symbol is not defined as a delimiter (del='true') in 'TeXSymbols.xml'!");
    }

    protected InvalidDelimiterException(String str) {
        super("The symbol with the name '" + str + "' is not defined as a delimiter (del='true') in 'TeXSymbols.xml'!");
    }
}
