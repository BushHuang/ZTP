package org.antlr.v4.runtime.atn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.RuleContext;
import org.antlr.v4.runtime.misc.DoubleKeyMap;
import org.antlr.v4.runtime.misc.MurmurHash;

public abstract class PredictionContext {
    static final boolean $assertionsDisabled = false;
    public static final int EMPTY_RETURN_STATE = Integer.MAX_VALUE;
    private static final int INITIAL_HASH = 1;
    public final int cachedHashCode;
    public final int id;
    public static final EmptyPredictionContext EMPTY = new EmptyPredictionContext();
    public static int globalNodeCount = 0;

    protected PredictionContext(int i) {
        int i2 = globalNodeCount;
        globalNodeCount = i2 + 1;
        this.id = i2;
        this.cachedHashCode = i;
    }

    protected static int calculateEmptyHashCode() {
        return MurmurHash.finish(MurmurHash.initialize(1), 0);
    }

    protected static int calculateHashCode(PredictionContext predictionContext, int i) {
        return MurmurHash.finish(MurmurHash.update(MurmurHash.update(MurmurHash.initialize(1), predictionContext), i), 2);
    }

    protected static int calculateHashCode(PredictionContext[] predictionContextArr, int[] iArr) {
        int iInitialize = MurmurHash.initialize(1);
        for (PredictionContext predictionContext : predictionContextArr) {
            iInitialize = MurmurHash.update(iInitialize, predictionContext);
        }
        for (int i : iArr) {
            iInitialize = MurmurHash.update(iInitialize, i);
        }
        return MurmurHash.finish(iInitialize, predictionContextArr.length * 2);
    }

    protected static void combineCommonParents(PredictionContext[] predictionContextArr) {
        HashMap map = new HashMap();
        for (PredictionContext predictionContext : predictionContextArr) {
            if (!map.containsKey(predictionContext)) {
                map.put(predictionContext, predictionContext);
            }
        }
        for (int i = 0; i < predictionContextArr.length; i++) {
            predictionContextArr[i] = (PredictionContext) map.get(predictionContextArr[i]);
        }
    }

    public static PredictionContext fromRuleContext(ATN atn, RuleContext ruleContext) {
        if (ruleContext == null) {
            ruleContext = RuleContext.EMPTY;
        }
        return (ruleContext.parent == null || ruleContext == RuleContext.EMPTY) ? EMPTY : SingletonPredictionContext.create(fromRuleContext(atn, ruleContext.parent), ((RuleTransition) atn.states.get(ruleContext.invokingState).transition(0)).followState.stateNumber);
    }

    public static List<PredictionContext> getAllContextNodes(PredictionContext predictionContext) {
        ArrayList arrayList = new ArrayList();
        getAllContextNodes_(predictionContext, arrayList, new IdentityHashMap());
        return arrayList;
    }

    public static void getAllContextNodes_(PredictionContext predictionContext, List<PredictionContext> list, Map<PredictionContext, PredictionContext> map) {
        if (predictionContext == null || map.containsKey(predictionContext)) {
            return;
        }
        map.put(predictionContext, predictionContext);
        list.add(predictionContext);
        for (int i = 0; i < predictionContext.size(); i++) {
            getAllContextNodes_(predictionContext.getParent(i), list, map);
        }
    }

    public static PredictionContext getCachedContext(PredictionContext predictionContext, PredictionContextCache predictionContextCache, IdentityHashMap<PredictionContext, PredictionContext> identityHashMap) {
        if (predictionContext.isEmpty()) {
            return predictionContext;
        }
        PredictionContext predictionContext2 = identityHashMap.get(predictionContext);
        if (predictionContext2 != null) {
            return predictionContext2;
        }
        PredictionContext predictionContext3 = predictionContextCache.get(predictionContext);
        if (predictionContext3 != null) {
            identityHashMap.put(predictionContext, predictionContext3);
            return predictionContext3;
        }
        PredictionContext[] predictionContextArr = new PredictionContext[predictionContext.size()];
        boolean z = false;
        for (int i = 0; i < predictionContextArr.length; i++) {
            PredictionContext cachedContext = getCachedContext(predictionContext.getParent(i), predictionContextCache, identityHashMap);
            if (z || cachedContext != predictionContext.getParent(i)) {
                if (!z) {
                    predictionContextArr = new PredictionContext[predictionContext.size()];
                    for (int i2 = 0; i2 < predictionContext.size(); i2++) {
                        predictionContextArr[i2] = predictionContext.getParent(i2);
                    }
                    z = true;
                }
                predictionContextArr[i] = cachedContext;
            }
        }
        if (!z) {
            predictionContextCache.add(predictionContext);
            identityHashMap.put(predictionContext, predictionContext);
            return predictionContext;
        }
        PredictionContext predictionContextCreate = predictionContextArr.length == 0 ? EMPTY : predictionContextArr.length == 1 ? SingletonPredictionContext.create(predictionContextArr[0], predictionContext.getReturnState(0)) : new ArrayPredictionContext(predictionContextArr, ((ArrayPredictionContext) predictionContext).returnStates);
        predictionContextCache.add(predictionContextCreate);
        identityHashMap.put(predictionContextCreate, predictionContextCreate);
        identityHashMap.put(predictionContext, predictionContextCreate);
        return predictionContextCreate;
    }

    public static PredictionContext merge(PredictionContext predictionContext, PredictionContext predictionContext2, boolean z, DoubleKeyMap<PredictionContext, PredictionContext, PredictionContext> doubleKeyMap) {
        if (predictionContext == predictionContext2 || predictionContext.equals(predictionContext2)) {
            return predictionContext;
        }
        boolean z2 = predictionContext instanceof SingletonPredictionContext;
        if (z2 && (predictionContext2 instanceof SingletonPredictionContext)) {
            return mergeSingletons((SingletonPredictionContext) predictionContext, (SingletonPredictionContext) predictionContext2, z, doubleKeyMap);
        }
        if (z) {
            if (predictionContext instanceof EmptyPredictionContext) {
                return predictionContext;
            }
            if (predictionContext2 instanceof EmptyPredictionContext) {
                return predictionContext2;
            }
        }
        if (z2) {
            predictionContext = new ArrayPredictionContext((SingletonPredictionContext) predictionContext);
        }
        if (predictionContext2 instanceof SingletonPredictionContext) {
            predictionContext2 = new ArrayPredictionContext((SingletonPredictionContext) predictionContext2);
        }
        return mergeArrays((ArrayPredictionContext) predictionContext, (ArrayPredictionContext) predictionContext2, z, doubleKeyMap);
    }

    public static PredictionContext mergeArrays(ArrayPredictionContext arrayPredictionContext, ArrayPredictionContext arrayPredictionContext2, boolean z, DoubleKeyMap<PredictionContext, PredictionContext, PredictionContext> doubleKeyMap) {
        if (doubleKeyMap != null) {
            PredictionContext predictionContext = doubleKeyMap.get(arrayPredictionContext, arrayPredictionContext2);
            if (predictionContext != null) {
                return predictionContext;
            }
            PredictionContext predictionContext2 = doubleKeyMap.get(arrayPredictionContext2, arrayPredictionContext);
            if (predictionContext2 != null) {
                return predictionContext2;
            }
        }
        int[] iArrCopyOf = new int[arrayPredictionContext.returnStates.length + arrayPredictionContext2.returnStates.length];
        int length = arrayPredictionContext.returnStates.length + arrayPredictionContext2.returnStates.length;
        PredictionContext[] predictionContextArr = new PredictionContext[length];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i >= arrayPredictionContext.returnStates.length || i2 >= arrayPredictionContext2.returnStates.length) {
                break;
            }
            PredictionContext predictionContext3 = arrayPredictionContext.parents[i];
            PredictionContext predictionContext4 = arrayPredictionContext2.parents[i2];
            if (arrayPredictionContext.returnStates[i] == arrayPredictionContext2.returnStates[i2]) {
                int i4 = arrayPredictionContext.returnStates[i];
                boolean z2 = i4 == Integer.MAX_VALUE && predictionContext3 == null && predictionContext4 == null;
                boolean z3 = (predictionContext3 == null || predictionContext4 == null || !predictionContext3.equals(predictionContext4)) ? false : true;
                if (z2 || z3) {
                    predictionContextArr[i3] = predictionContext3;
                    iArrCopyOf[i3] = i4;
                } else {
                    predictionContextArr[i3] = merge(predictionContext3, predictionContext4, z, doubleKeyMap);
                    iArrCopyOf[i3] = i4;
                }
                i++;
            } else if (arrayPredictionContext.returnStates[i] < arrayPredictionContext2.returnStates[i2]) {
                predictionContextArr[i3] = predictionContext3;
                iArrCopyOf[i3] = arrayPredictionContext.returnStates[i];
                i++;
                i3++;
            } else {
                predictionContextArr[i3] = predictionContext4;
                iArrCopyOf[i3] = arrayPredictionContext2.returnStates[i2];
            }
            i2++;
            i3++;
        }
        if (i < arrayPredictionContext.returnStates.length) {
            while (i < arrayPredictionContext.returnStates.length) {
                predictionContextArr[i3] = arrayPredictionContext.parents[i];
                iArrCopyOf[i3] = arrayPredictionContext.returnStates[i];
                i3++;
                i++;
            }
        } else {
            while (i2 < arrayPredictionContext2.returnStates.length) {
                predictionContextArr[i3] = arrayPredictionContext2.parents[i2];
                iArrCopyOf[i3] = arrayPredictionContext2.returnStates[i2];
                i3++;
                i2++;
            }
        }
        if (i3 < length) {
            if (i3 == 1) {
                SingletonPredictionContext singletonPredictionContextCreate = SingletonPredictionContext.create(predictionContextArr[0], iArrCopyOf[0]);
                if (doubleKeyMap != null) {
                    doubleKeyMap.put(arrayPredictionContext, arrayPredictionContext2, singletonPredictionContextCreate);
                }
                return singletonPredictionContextCreate;
            }
            predictionContextArr = (PredictionContext[]) Arrays.copyOf(predictionContextArr, i3);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
        }
        ArrayPredictionContext arrayPredictionContext3 = new ArrayPredictionContext(predictionContextArr, iArrCopyOf);
        if (arrayPredictionContext3.equals(arrayPredictionContext)) {
            if (doubleKeyMap != null) {
                doubleKeyMap.put(arrayPredictionContext, arrayPredictionContext2, arrayPredictionContext);
            }
            return arrayPredictionContext;
        }
        if (arrayPredictionContext3.equals(arrayPredictionContext2)) {
            if (doubleKeyMap != null) {
                doubleKeyMap.put(arrayPredictionContext, arrayPredictionContext2, arrayPredictionContext2);
            }
            return arrayPredictionContext2;
        }
        combineCommonParents(predictionContextArr);
        if (doubleKeyMap != null) {
            doubleKeyMap.put(arrayPredictionContext, arrayPredictionContext2, arrayPredictionContext3);
        }
        return arrayPredictionContext3;
    }

    public static PredictionContext mergeRoot(SingletonPredictionContext singletonPredictionContext, SingletonPredictionContext singletonPredictionContext2, boolean z) {
        if (z) {
            EmptyPredictionContext emptyPredictionContext = EMPTY;
            if (singletonPredictionContext == emptyPredictionContext || singletonPredictionContext2 == emptyPredictionContext) {
                return emptyPredictionContext;
            }
        } else {
            EmptyPredictionContext emptyPredictionContext2 = EMPTY;
            if (singletonPredictionContext == emptyPredictionContext2 && singletonPredictionContext2 == emptyPredictionContext2) {
                return emptyPredictionContext2;
            }
            EmptyPredictionContext emptyPredictionContext3 = EMPTY;
            if (singletonPredictionContext == emptyPredictionContext3) {
                return new ArrayPredictionContext(new PredictionContext[]{singletonPredictionContext2.parent, null}, new int[]{singletonPredictionContext2.returnState, Integer.MAX_VALUE});
            }
            if (singletonPredictionContext2 == emptyPredictionContext3) {
                return new ArrayPredictionContext(new PredictionContext[]{singletonPredictionContext.parent, null}, new int[]{singletonPredictionContext.returnState, Integer.MAX_VALUE});
            }
        }
        return null;
    }

    public static PredictionContext mergeSingletons(SingletonPredictionContext singletonPredictionContext, SingletonPredictionContext singletonPredictionContext2, boolean z, DoubleKeyMap<PredictionContext, PredictionContext, PredictionContext> doubleKeyMap) {
        if (doubleKeyMap != null) {
            PredictionContext predictionContext = doubleKeyMap.get(singletonPredictionContext, singletonPredictionContext2);
            if (predictionContext != null) {
                return predictionContext;
            }
            PredictionContext predictionContext2 = doubleKeyMap.get(singletonPredictionContext2, singletonPredictionContext);
            if (predictionContext2 != null) {
                return predictionContext2;
            }
        }
        PredictionContext predictionContextMergeRoot = mergeRoot(singletonPredictionContext, singletonPredictionContext2, z);
        if (predictionContextMergeRoot != null) {
            if (doubleKeyMap != null) {
                doubleKeyMap.put(singletonPredictionContext, singletonPredictionContext2, predictionContextMergeRoot);
            }
            return predictionContextMergeRoot;
        }
        if (singletonPredictionContext.returnState == singletonPredictionContext2.returnState) {
            PredictionContext predictionContextMerge = merge(singletonPredictionContext.parent, singletonPredictionContext2.parent, z, doubleKeyMap);
            if (predictionContextMerge == singletonPredictionContext.parent) {
                return singletonPredictionContext;
            }
            if (predictionContextMerge == singletonPredictionContext2.parent) {
                return singletonPredictionContext2;
            }
            SingletonPredictionContext singletonPredictionContextCreate = SingletonPredictionContext.create(predictionContextMerge, singletonPredictionContext.returnState);
            if (doubleKeyMap != null) {
                doubleKeyMap.put(singletonPredictionContext, singletonPredictionContext2, singletonPredictionContextCreate);
            }
            return singletonPredictionContextCreate;
        }
        PredictionContext predictionContext3 = null;
        if (singletonPredictionContext == singletonPredictionContext2 || (singletonPredictionContext.parent != null && singletonPredictionContext.parent.equals(singletonPredictionContext2.parent))) {
            predictionContext3 = singletonPredictionContext.parent;
        }
        if (predictionContext3 != null) {
            int[] iArr = {singletonPredictionContext.returnState, singletonPredictionContext2.returnState};
            if (singletonPredictionContext.returnState > singletonPredictionContext2.returnState) {
                iArr[0] = singletonPredictionContext2.returnState;
                iArr[1] = singletonPredictionContext.returnState;
            }
            ArrayPredictionContext arrayPredictionContext = new ArrayPredictionContext(new PredictionContext[]{predictionContext3, predictionContext3}, iArr);
            if (doubleKeyMap != null) {
                doubleKeyMap.put(singletonPredictionContext, singletonPredictionContext2, arrayPredictionContext);
            }
            return arrayPredictionContext;
        }
        int[] iArr2 = {singletonPredictionContext.returnState, singletonPredictionContext2.returnState};
        PredictionContext[] predictionContextArr = {singletonPredictionContext.parent, singletonPredictionContext2.parent};
        if (singletonPredictionContext.returnState > singletonPredictionContext2.returnState) {
            iArr2[0] = singletonPredictionContext2.returnState;
            iArr2[1] = singletonPredictionContext.returnState;
            predictionContextArr = new PredictionContext[]{singletonPredictionContext2.parent, singletonPredictionContext.parent};
        }
        ArrayPredictionContext arrayPredictionContext2 = new ArrayPredictionContext(predictionContextArr, iArr2);
        if (doubleKeyMap != null) {
            doubleKeyMap.put(singletonPredictionContext, singletonPredictionContext2, arrayPredictionContext2);
        }
        return arrayPredictionContext2;
    }

    public static String toDOTString(PredictionContext predictionContext) {
        if (predictionContext == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("digraph G {\n");
        sb.append("rankdir=LR;\n");
        List<PredictionContext> allContextNodes = getAllContextNodes(predictionContext);
        Collections.sort(allContextNodes, new Comparator<PredictionContext>() {
            @Override
            public int compare(PredictionContext predictionContext2, PredictionContext predictionContext3) {
                return predictionContext2.id - predictionContext3.id;
            }
        });
        Iterator<PredictionContext> it = allContextNodes.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            PredictionContext next = it.next();
            if (next instanceof SingletonPredictionContext) {
                String strValueOf = String.valueOf(next.id);
                sb.append("  s");
                sb.append(strValueOf);
                String strValueOf2 = next instanceof EmptyPredictionContext ? "$" : String.valueOf(next.getReturnState(0));
                sb.append(" [label=\"");
                sb.append(strValueOf2);
                sb.append("\"];\n");
            } else {
                ArrayPredictionContext arrayPredictionContext = (ArrayPredictionContext) next;
                sb.append("  s");
                sb.append(arrayPredictionContext.id);
                sb.append(" [shape=box, label=\"");
                sb.append("[");
                int[] iArr = arrayPredictionContext.returnStates;
                int length = iArr.length;
                int i = 0;
                while (i < length) {
                    int i2 = iArr[i];
                    if (!z) {
                        sb.append(", ");
                    }
                    if (i2 == Integer.MAX_VALUE) {
                        sb.append("$");
                    } else {
                        sb.append(i2);
                    }
                    i++;
                    z = false;
                }
                sb.append("]");
                sb.append("\"];\n");
            }
        }
        for (PredictionContext predictionContext2 : allContextNodes) {
            if (predictionContext2 != EMPTY) {
                for (int i3 = 0; i3 < predictionContext2.size(); i3++) {
                    if (predictionContext2.getParent(i3) != null) {
                        String strValueOf3 = String.valueOf(predictionContext2.id);
                        sb.append("  s");
                        sb.append(strValueOf3);
                        sb.append("->");
                        sb.append("s");
                        sb.append(predictionContext2.getParent(i3).id);
                        if (predictionContext2.size() > 1) {
                            sb.append(" [label=\"parent[" + i3 + "]\"];\n");
                        } else {
                            sb.append(";\n");
                        }
                    }
                }
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    public abstract boolean equals(Object obj);

    public abstract PredictionContext getParent(int i);

    public abstract int getReturnState(int i);

    public boolean hasEmptyPath() {
        return getReturnState(size() - 1) == Integer.MAX_VALUE;
    }

    public final int hashCode() {
        return this.cachedHashCode;
    }

    public boolean isEmpty() {
        return this == EMPTY;
    }

    public abstract int size();

    public String toString(Recognizer<?, ?> recognizer) {
        return toString();
    }

    public String[] toStrings(Recognizer<?, ?> recognizer, int i) {
        return toStrings(recognizer, EMPTY, i);
    }

    public String[] toStrings(Recognizer<?, ?> recognizer, PredictionContext predictionContext, int i) {
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        while (true) {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            int returnState = i;
            boolean z = true;
            int i5 = 0;
            for (PredictionContext parent = this; !parent.isEmpty() && parent != predictionContext; parent = parent.getParent(i2)) {
                if (parent.size() > 0) {
                    int i6 = 1;
                    while (true) {
                        i3 = 1 << i6;
                        if (i3 >= parent.size()) {
                            break;
                        }
                        i6++;
                    }
                    i2 = (i3 - 1) & (i4 >> i5);
                    z &= i2 >= parent.size() - 1;
                    if (i2 >= parent.size()) {
                        break;
                    }
                    i5 += i6;
                } else {
                    i2 = 0;
                }
                if (recognizer != null) {
                    if (sb.length() > 1) {
                        sb.append(' ');
                    }
                    sb.append(recognizer.getRuleNames()[recognizer.getATN().states.get(returnState).ruleIndex]);
                } else if (parent.getReturnState(i2) != Integer.MAX_VALUE && !parent.isEmpty()) {
                    if (sb.length() > 1) {
                        sb.append(' ');
                    }
                    sb.append(parent.getReturnState(i2));
                }
                returnState = parent.getReturnState(i2);
            }
            sb.append("]");
            arrayList.add(sb.toString());
            if (z) {
                return (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
            i4++;
        }
    }
}
