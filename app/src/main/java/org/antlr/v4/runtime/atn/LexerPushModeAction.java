package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.misc.MurmurHash;

public final class LexerPushModeAction implements LexerAction {
    private final int mode;

    public LexerPushModeAction(int i) {
        this.mode = i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof LexerPushModeAction) && this.mode == ((LexerPushModeAction) obj).mode;
    }

    @Override
    public void execute(Lexer lexer) {
        lexer.pushMode(this.mode);
    }

    @Override
    public LexerActionType getActionType() {
        return LexerActionType.PUSH_MODE;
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
        return String.format("pushMode(%d)", Integer.valueOf(this.mode));
    }
}
