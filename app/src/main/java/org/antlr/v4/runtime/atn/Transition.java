package org.antlr.v4.runtime.atn;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.antlr.v4.runtime.misc.IntervalSet;

public abstract class Transition {
    public static final int ACTION = 6;
    public static final int ATOM = 5;
    public static final int EPSILON = 1;
    public static final int NOT_SET = 8;
    public static final int PRECEDENCE = 10;
    public static final int PREDICATE = 4;
    public static final int RANGE = 2;
    public static final int RULE = 3;
    public static final int SET = 7;
    public static final int WILDCARD = 9;
    public static final List<String> serializationNames = Collections.unmodifiableList(Arrays.asList("INVALID", "EPSILON", "RANGE", "RULE", "PREDICATE", "ATOM", "ACTION", "SET", "NOT_SET", "WILDCARD", "PRECEDENCE"));
    public static final Map<Class<? extends Transition>, Integer> serializationTypes = Collections.unmodifiableMap(new HashMap<Class<? extends Transition>, Integer>() {
        {
            put(EpsilonTransition.class, 1);
            put(RangeTransition.class, 2);
            put(RuleTransition.class, 3);
            put(PredicateTransition.class, 4);
            put(AtomTransition.class, 5);
            put(ActionTransition.class, 6);
            put(SetTransition.class, 7);
            put(NotSetTransition.class, 8);
            put(WildcardTransition.class, 9);
            put(PrecedencePredicateTransition.class, 10);
        }
    });
    public ATNState target;

    protected Transition(ATNState aTNState) {
        if (aTNState == null) {
            throw new NullPointerException("target cannot be null.");
        }
        this.target = aTNState;
    }

    public abstract int getSerializationType();

    public boolean isEpsilon() {
        return false;
    }

    public IntervalSet label() {
        return null;
    }

    public abstract boolean matches(int i, int i2, int i3);
}
