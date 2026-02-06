package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.Lexer;

public interface LexerAction {
    void execute(Lexer lexer);

    LexerActionType getActionType();

    boolean isPositionDependent();
}
