package org.tukaani.xz.lzma;

final class State {
    private static final int LIT_LIT = 0;
    private static final int LIT_LONGREP = 8;
    private static final int LIT_MATCH = 7;
    private static final int LIT_SHORTREP = 9;
    private static final int LIT_STATES = 7;
    private static final int MATCH_LIT = 4;
    private static final int MATCH_LIT_LIT = 1;
    private static final int NONLIT_MATCH = 10;
    private static final int NONLIT_REP = 11;
    private static final int REP_LIT = 5;
    private static final int REP_LIT_LIT = 2;
    private static final int SHORTREP_LIT = 6;
    private static final int SHORTREP_LIT_LIT = 3;
    static final int STATES = 12;
    private int state;

    State() {
    }

    State(State state) {
        this.state = state.state;
    }

    int get() {
        return this.state;
    }

    boolean isLiteral() {
        return this.state < 7;
    }

    void reset() {
        this.state = 0;
    }

    void set(State state) {
        this.state = state.state;
    }

    void updateLiteral() {
        int i = this.state;
        this.state = i <= 3 ? 0 : i <= 9 ? i - 3 : i - 6;
    }

    void updateLongRep() {
        this.state = this.state < 7 ? 8 : 11;
    }

    void updateMatch() {
        this.state = this.state >= 7 ? 10 : 7;
    }

    void updateShortRep() {
        this.state = this.state < 7 ? 9 : 11;
    }
}
