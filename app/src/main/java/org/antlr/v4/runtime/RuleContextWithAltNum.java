package org.antlr.v4.runtime;

public class RuleContextWithAltNum extends ParserRuleContext {
    public int altNum;

    public RuleContextWithAltNum() {
        this.altNum = 0;
    }

    public RuleContextWithAltNum(ParserRuleContext parserRuleContext, int i) {
        super(parserRuleContext, i);
    }

    @Override
    public int getAltNumber() {
        return this.altNum;
    }

    @Override
    public void setAltNumber(int i) {
        this.altNum = i;
    }
}
