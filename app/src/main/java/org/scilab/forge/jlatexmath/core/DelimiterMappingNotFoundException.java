package org.scilab.forge.jlatexmath.core;

public class DelimiterMappingNotFoundException extends JMathTeXException {
    protected DelimiterMappingNotFoundException(char c) {
        super("No mapping found for the character '" + c + "'! Insert a <Map>-element in 'TeXFormulaSettings.xml'.");
    }
}
