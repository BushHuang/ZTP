package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.misc.MurmurHash;

public final class LexerMoreAction implements LexerAction {
    public static final LexerMoreAction INSTANCE = new LexerMoreAction();

    private LexerMoreAction() {
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override
    public void execute(Lexer lexer) {
        lexer.more();
    }

    @Override
    public LexerActionType getActionType() {
        return LexerActionType.MORE;
    }

    public int hashCode() {
        return MurmurHash.finish(MurmurHash.update(MurmurHash.initialize(), getActionType().ordinal()), 1);
    }

    @Override
    public boolean isPositionDependent() {
        return false;
    }

    public String toString() {
        return "more";
    }
}
