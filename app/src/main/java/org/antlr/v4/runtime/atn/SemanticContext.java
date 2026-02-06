package org.antlr.v4.runtime.atn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.RuleContext;
import org.antlr.v4.runtime.misc.MurmurHash;
import org.antlr.v4.runtime.misc.Utils;

public abstract class SemanticContext {
    public static final SemanticContext NONE = new Predicate();

    public static class AND extends Operator {
        public final SemanticContext[] opnds;

        public AND(SemanticContext semanticContext, SemanticContext semanticContext2) {
            HashSet hashSet = new HashSet();
            if (semanticContext instanceof AND) {
                hashSet.addAll(Arrays.asList(((AND) semanticContext).opnds));
            } else {
                hashSet.add(semanticContext);
            }
            if (semanticContext2 instanceof AND) {
                hashSet.addAll(Arrays.asList(((AND) semanticContext2).opnds));
            } else {
                hashSet.add(semanticContext2);
            }
            List listFilterPrecedencePredicates = SemanticContext.filterPrecedencePredicates(hashSet);
            if (!listFilterPrecedencePredicates.isEmpty()) {
                hashSet.add((PrecedencePredicate) Collections.min(listFilterPrecedencePredicates));
            }
            this.opnds = (SemanticContext[]) hashSet.toArray(new SemanticContext[hashSet.size()]);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AND) {
                return Arrays.equals(this.opnds, ((AND) obj).opnds);
            }
            return false;
        }

        @Override
        public boolean eval(Recognizer<?, ?> recognizer, RuleContext ruleContext) {
            for (SemanticContext semanticContext : this.opnds) {
                if (!semanticContext.eval(recognizer, ruleContext)) {
                    return false;
                }
            }
            return true;
        }

        @Override
        public SemanticContext evalPrecedence(Recognizer<?, ?> recognizer, RuleContext ruleContext) {
            ArrayList arrayList = new ArrayList();
            SemanticContext[] semanticContextArr = this.opnds;
            int length = semanticContextArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i >= length) {
                    if (i2 == 0) {
                        return this;
                    }
                    if (arrayList.isEmpty()) {
                        return NONE;
                    }
                    SemanticContext semanticContextAnd = (SemanticContext) arrayList.get(0);
                    while (i < arrayList.size()) {
                        semanticContextAnd = SemanticContext.and(semanticContextAnd, (SemanticContext) arrayList.get(i));
                        i++;
                    }
                    return semanticContextAnd;
                }
                SemanticContext semanticContext = semanticContextArr[i];
                SemanticContext semanticContextEvalPrecedence = semanticContext.evalPrecedence(recognizer, ruleContext);
                i2 |= semanticContextEvalPrecedence == semanticContext ? 0 : 1;
                if (semanticContextEvalPrecedence == null) {
                    return null;
                }
                if (semanticContextEvalPrecedence != NONE) {
                    arrayList.add(semanticContextEvalPrecedence);
                }
                i++;
            }
        }

        @Override
        public Collection<SemanticContext> getOperands() {
            return Arrays.asList(this.opnds);
        }

        public int hashCode() {
            return MurmurHash.hashCode(this.opnds, AND.class.hashCode());
        }

        public String toString() {
            return Utils.join(Arrays.asList(this.opnds).iterator(), "&&");
        }
    }

    public static class OR extends Operator {
        public final SemanticContext[] opnds;

        public OR(SemanticContext semanticContext, SemanticContext semanticContext2) {
            HashSet hashSet = new HashSet();
            if (semanticContext instanceof OR) {
                hashSet.addAll(Arrays.asList(((OR) semanticContext).opnds));
            } else {
                hashSet.add(semanticContext);
            }
            if (semanticContext2 instanceof OR) {
                hashSet.addAll(Arrays.asList(((OR) semanticContext2).opnds));
            } else {
                hashSet.add(semanticContext2);
            }
            List listFilterPrecedencePredicates = SemanticContext.filterPrecedencePredicates(hashSet);
            if (!listFilterPrecedencePredicates.isEmpty()) {
                hashSet.add((PrecedencePredicate) Collections.max(listFilterPrecedencePredicates));
            }
            this.opnds = (SemanticContext[]) hashSet.toArray(new SemanticContext[hashSet.size()]);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OR) {
                return Arrays.equals(this.opnds, ((OR) obj).opnds);
            }
            return false;
        }

        @Override
        public boolean eval(Recognizer<?, ?> recognizer, RuleContext ruleContext) {
            for (SemanticContext semanticContext : this.opnds) {
                if (semanticContext.eval(recognizer, ruleContext)) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public SemanticContext evalPrecedence(Recognizer<?, ?> recognizer, RuleContext ruleContext) {
            ArrayList arrayList = new ArrayList();
            SemanticContext[] semanticContextArr = this.opnds;
            int length = semanticContextArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i >= length) {
                    if (i2 == 0) {
                        return this;
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    SemanticContext semanticContextOr = (SemanticContext) arrayList.get(0);
                    while (i < arrayList.size()) {
                        semanticContextOr = SemanticContext.or(semanticContextOr, (SemanticContext) arrayList.get(i));
                        i++;
                    }
                    return semanticContextOr;
                }
                SemanticContext semanticContext = semanticContextArr[i];
                SemanticContext semanticContextEvalPrecedence = semanticContext.evalPrecedence(recognizer, ruleContext);
                i2 |= semanticContextEvalPrecedence == semanticContext ? 0 : 1;
                if (semanticContextEvalPrecedence == NONE) {
                    return NONE;
                }
                if (semanticContextEvalPrecedence != null) {
                    arrayList.add(semanticContextEvalPrecedence);
                }
                i++;
            }
        }

        @Override
        public Collection<SemanticContext> getOperands() {
            return Arrays.asList(this.opnds);
        }

        public int hashCode() {
            return MurmurHash.hashCode(this.opnds, OR.class.hashCode());
        }

        public String toString() {
            return Utils.join(Arrays.asList(this.opnds).iterator(), "||");
        }
    }

    public static abstract class Operator extends SemanticContext {
        public abstract Collection<SemanticContext> getOperands();
    }

    public static class PrecedencePredicate extends SemanticContext implements Comparable<PrecedencePredicate> {
        public final int precedence;

        protected PrecedencePredicate() {
            this.precedence = 0;
        }

        public PrecedencePredicate(int i) {
            this.precedence = i;
        }

        @Override
        public int compareTo(PrecedencePredicate precedencePredicate) {
            return this.precedence - precedencePredicate.precedence;
        }

        public boolean equals(Object obj) {
            if (obj instanceof PrecedencePredicate) {
                return this == obj || this.precedence == ((PrecedencePredicate) obj).precedence;
            }
            return false;
        }

        @Override
        public boolean eval(Recognizer<?, ?> recognizer, RuleContext ruleContext) {
            return recognizer.precpred(ruleContext, this.precedence);
        }

        @Override
        public SemanticContext evalPrecedence(Recognizer<?, ?> recognizer, RuleContext ruleContext) {
            if (recognizer.precpred(ruleContext, this.precedence)) {
                return SemanticContext.NONE;
            }
            return null;
        }

        public int hashCode() {
            return 31 + this.precedence;
        }

        public String toString() {
            return "{" + this.precedence + ">=prec}?";
        }
    }

    public static class Predicate extends SemanticContext {
        public final boolean isCtxDependent;
        public final int predIndex;
        public final int ruleIndex;

        protected Predicate() {
            this.ruleIndex = -1;
            this.predIndex = -1;
            this.isCtxDependent = false;
        }

        public Predicate(int i, int i2, boolean z) {
            this.ruleIndex = i;
            this.predIndex = i2;
            this.isCtxDependent = z;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Predicate)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            Predicate predicate = (Predicate) obj;
            return this.ruleIndex == predicate.ruleIndex && this.predIndex == predicate.predIndex && this.isCtxDependent == predicate.isCtxDependent;
        }

        @Override
        public boolean eval(Recognizer<?, ?> recognizer, RuleContext ruleContext) {
            if (!this.isCtxDependent) {
                ruleContext = null;
            }
            return recognizer.sempred(ruleContext, this.ruleIndex, this.predIndex);
        }

        public int hashCode() {
            return MurmurHash.finish(MurmurHash.update(MurmurHash.update(MurmurHash.update(MurmurHash.initialize(), this.ruleIndex), this.predIndex), this.isCtxDependent ? 1 : 0), 3);
        }

        public String toString() {
            return "{" + this.ruleIndex + ":" + this.predIndex + "}?";
        }
    }

    public static SemanticContext and(SemanticContext semanticContext, SemanticContext semanticContext2) {
        SemanticContext semanticContext3;
        if (semanticContext == null || semanticContext == (semanticContext3 = NONE)) {
            return semanticContext2;
        }
        if (semanticContext2 == null || semanticContext2 == semanticContext3) {
            return semanticContext;
        }
        AND and = new AND(semanticContext, semanticContext2);
        return and.opnds.length == 1 ? and.opnds[0] : and;
    }

    private static List<PrecedencePredicate> filterPrecedencePredicates(Collection<? extends SemanticContext> collection) {
        Iterator<? extends SemanticContext> it = collection.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            SemanticContext next = it.next();
            if (next instanceof PrecedencePredicate) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((PrecedencePredicate) next);
                it.remove();
            }
        }
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    public static SemanticContext or(SemanticContext semanticContext, SemanticContext semanticContext2) {
        if (semanticContext == null) {
            return semanticContext2;
        }
        if (semanticContext2 == null) {
            return semanticContext;
        }
        SemanticContext semanticContext3 = NONE;
        if (semanticContext == semanticContext3 || semanticContext2 == semanticContext3) {
            return NONE;
        }
        OR or = new OR(semanticContext, semanticContext2);
        return or.opnds.length == 1 ? or.opnds[0] : or;
    }

    public abstract boolean eval(Recognizer<?, ?> recognizer, RuleContext ruleContext);

    public SemanticContext evalPrecedence(Recognizer<?, ?> recognizer, RuleContext ruleContext) {
        return this;
    }
}
