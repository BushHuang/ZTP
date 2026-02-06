package org.antlr.v4.runtime;

public interface Vocabulary {
    String getDisplayName(int i);

    String getLiteralName(int i);

    int getMaxTokenType();

    String getSymbolicName(int i);
}
