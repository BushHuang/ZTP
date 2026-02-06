package com.xh.inputmethod.constant;

public enum BooleanExtras {
    SUGGESTION_ENABLE("suggestionEnable"),
    EMOJI_ENABLE("emojiEnable");

    public String value;

    BooleanExtras(String str) {
        this.value = str;
    }

    @Override
    public String toString() {
        return this.value;
    }
}
