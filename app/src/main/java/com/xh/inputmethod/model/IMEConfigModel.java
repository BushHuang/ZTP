package com.xh.inputmethod.model;

public class IMEConfigModel {
    public static final String CANDIDATES_COUNT = "candidatesCount";
    public static final String NEED_SUGGESTION = "needSuggestion";
    int candidatesCount;
    int keyboardType;
    boolean needSuggestion;

    public static final class Builder {
        int keyboardType = -1;
        int candidatesCount = 5;
        boolean needSuggestion = true;

        public IMEConfigModel build() {
            return new IMEConfigModel(this);
        }

        public Builder setCandidatesCount(int i) {
            this.candidatesCount = i;
            return this;
        }

        public Builder setKeyboardType(int i) {
            this.keyboardType = i;
            return this;
        }

        public Builder setNeedSuggestion(boolean z) {
            this.needSuggestion = z;
            return this;
        }
    }

    public IMEConfigModel(Builder builder) {
        this.keyboardType = -1;
        this.candidatesCount = 5;
        this.needSuggestion = true;
        this.candidatesCount = builder.candidatesCount;
        this.keyboardType = builder.keyboardType;
        this.needSuggestion = builder.needSuggestion;
    }

    public int getCandidatesCount() {
        return this.candidatesCount;
    }

    public int getKeyboardType() {
        return this.keyboardType;
    }

    public boolean isNeedSuggestion() {
        return this.needSuggestion;
    }

    public void setCandidatesCount(int i) {
        this.candidatesCount = i;
    }

    public void setKeyboardType(int i) {
        this.keyboardType = i;
    }

    public void setNeedSuggestion(boolean z) {
        this.needSuggestion = z;
    }

    public String toString() {
        return "QTConfigModel{keyboardType=" + this.keyboardType + ", candidatesCount=" + this.candidatesCount + ", needSuggestion=" + this.needSuggestion + '}';
    }
}
