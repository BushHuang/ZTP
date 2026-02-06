package org.scilab.forge.jlatexmath.core;

public class SymbolNotFoundException extends JMathTeXException {
    protected SymbolNotFoundException(String str) {
        super("There's no symbol with the name '" + str + "' defined in 'TeXSymbols.xml'!");
    }
}
