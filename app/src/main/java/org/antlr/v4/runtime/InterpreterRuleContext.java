package org.antlr.v4.runtime;

public class InterpreterRuleContext extends ParserRuleContext {
    protected int ruleIndex;

    public InterpreterRuleContext() {
        this.ruleIndex = -1;
    }

    public InterpreterRuleContext(ParserRuleContext parserRuleContext, int i, int i2) {
        super(parserRuleContext, i);
        this.ruleIndex = -1;
        this.ruleIndex = i2;
    }

    @Override
    public int getRuleIndex() {
        return this.ruleIndex;
    }
}
