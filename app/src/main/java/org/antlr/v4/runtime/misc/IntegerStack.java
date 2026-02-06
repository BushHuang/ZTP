package org.antlr.v4.runtime.misc;

public class IntegerStack extends IntegerList {
    public IntegerStack() {
    }

    public IntegerStack(int i) {
        super(i);
    }

    public IntegerStack(IntegerStack integerStack) {
        super(integerStack);
    }

    public final int peek() {
        return get(size() - 1);
    }

    public final int pop() {
        return removeAt(size() - 1);
    }

    public final void push(int i) {
        add(i);
    }
}
