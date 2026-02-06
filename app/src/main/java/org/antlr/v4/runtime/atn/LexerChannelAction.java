package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.misc.MurmurHash;

public final class LexerChannelAction implements LexerAction {
    private final int channel;

    public LexerChannelAction(int i) {
        this.channel = i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof LexerChannelAction) && this.channel == ((LexerChannelAction) obj).channel;
    }

    @Override
    public void execute(Lexer lexer) {
        lexer.setChannel(this.channel);
    }

    @Override
    public LexerActionType getActionType() {
        return LexerActionType.CHANNEL;
    }

    public int getChannel() {
        return this.channel;
    }

    public int hashCode() {
        return MurmurHash.finish(MurmurHash.update(MurmurHash.update(MurmurHash.initialize(), getActionType().ordinal()), this.channel), 2);
    }

    @Override
    public boolean isPositionDependent() {
        return false;
    }

    public String toString() {
        return String.format("channel(%d)", Integer.valueOf(this.channel));
    }
}
