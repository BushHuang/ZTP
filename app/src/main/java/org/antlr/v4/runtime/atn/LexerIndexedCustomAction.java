package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.misc.MurmurHash;

public final class LexerIndexedCustomAction implements LexerAction {
    private final LexerAction action;
    private final int offset;

    public LexerIndexedCustomAction(int i, LexerAction lexerAction) {
        this.offset = i;
        this.action = lexerAction;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LexerIndexedCustomAction)) {
            return false;
        }
        LexerIndexedCustomAction lexerIndexedCustomAction = (LexerIndexedCustomAction) obj;
        return this.offset == lexerIndexedCustomAction.offset && this.action.equals(lexerIndexedCustomAction.action);
    }

    @Override
    public void execute(Lexer lexer) {
        this.action.execute(lexer);
    }

    public LexerAction getAction() {
        return this.action;
    }

    @Override
    public LexerActionType getActionType() {
        return this.action.getActionType();
    }

    public int getOffset() {
        return this.offset;
    }

    public int hashCode() {
        return MurmurHash.finish(MurmurHash.update(MurmurHash.update(MurmurHash.initialize(), this.offset), this.action), 2);
    }

    @Override
    public boolean isPositionDependent() {
        return true;
    }
}
