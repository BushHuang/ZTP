package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.misc.MurmurHash;

public final class LexerModeAction implements LexerAction {
    private final int mode;

    public LexerModeAction(int i) {
        this.mode = i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof LexerModeAction) && this.mode == ((LexerModeAction) obj).mode;
    }

    @Override
    public void execute(Lexer lexer) {
        lexer.mode(this.mode);
    }

    @Override
    public LexerActionType getActionType() {
        return LexerActionType.MODE;
    }

    public int getMode() {
        return this.mode;
    }

    public int hashCode() {
        return MurmurHash.finish(MurmurHash.update(MurmurHash.update(MurmurHash.initialize(), getActionType().ordinal()), this.mode), 2);
    }

    @Override
    public boolean isPositionDependent() {
        return false;
    }

    public String toString() {
        return String.format("mode(%d)", Integer.valueOf(this.mode));
    }
}
