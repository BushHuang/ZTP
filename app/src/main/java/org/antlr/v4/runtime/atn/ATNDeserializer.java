package org.antlr.v4.runtime.atn;

import java.io.InvalidClassException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.antlr.v4.runtime.misc.IntervalSet;
import org.antlr.v4.runtime.misc.Pair;

public class ATNDeserializer {
    public static final UUID SERIALIZED_UUID;
    public static final int SERIALIZED_VERSION = 3;
    private static final List<UUID> SUPPORTED_UUIDS;
    private final ATNDeserializationOptions deserializationOptions;
    private static final UUID BASE_SERIALIZED_UUID = UUID.fromString("33761B2D-78BB-4A43-8B0B-4F5BEE8AACF3");
    private static final UUID ADDED_PRECEDENCE_TRANSITIONS = UUID.fromString("1DA0C57D-6C06-438A-9B27-10BCB3CE0F61");
    private static final UUID ADDED_LEXER_ACTIONS = UUID.fromString("AADB8D7E-AEEF-4415-AD2B-8204D6CF042E");
    private static final UUID ADDED_UNICODE_SMP = UUID.fromString("59627784-3BE5-417A-B9EB-8131A7286089");

    static class AnonymousClass3 {
        static final int[] $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType;

        static {
            int[] iArr = new int[LexerActionType.values().length];
            $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType = iArr;
            try {
                iArr[LexerActionType.CHANNEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.MORE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.POP_MODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.PUSH_MODE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.SKIP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    interface UnicodeDeserializer {
        int readUnicode(char[] cArr, int i);

        int size();
    }

    enum UnicodeDeserializingMode {
        UNICODE_BMP,
        UNICODE_SMP
    }

    static {
        ArrayList arrayList = new ArrayList();
        SUPPORTED_UUIDS = arrayList;
        arrayList.add(BASE_SERIALIZED_UUID);
        SUPPORTED_UUIDS.add(ADDED_PRECEDENCE_TRANSITIONS);
        SUPPORTED_UUIDS.add(ADDED_LEXER_ACTIONS);
        SUPPORTED_UUIDS.add(ADDED_UNICODE_SMP);
        SERIALIZED_UUID = ADDED_UNICODE_SMP;
    }

    public ATNDeserializer() {
        this(ATNDeserializationOptions.getDefaultOptions());
    }

    public ATNDeserializer(ATNDeserializationOptions aTNDeserializationOptions) {
        this.deserializationOptions = aTNDeserializationOptions == null ? ATNDeserializationOptions.getDefaultOptions() : aTNDeserializationOptions;
    }

    private int deserializeSets(char[] cArr, int i, List<IntervalSet> list, UnicodeDeserializer unicodeDeserializer) {
        int size = i + 1;
        int i2 = toInt(cArr[i]);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = toInt(cArr[size]);
            int i5 = size + 1;
            IntervalSet intervalSet = new IntervalSet(new int[0]);
            list.add(intervalSet);
            int i6 = i5 + 1;
            if (toInt(cArr[i5]) != 0) {
                intervalSet.add(-1);
            }
            size = i6;
            for (int i7 = 0; i7 < i4; i7++) {
                int unicode = unicodeDeserializer.readUnicode(cArr, size);
                int size2 = size + unicodeDeserializer.size();
                int unicode2 = unicodeDeserializer.readUnicode(cArr, size2);
                size = size2 + unicodeDeserializer.size();
                intervalSet.add(unicode, unicode2);
            }
        }
        return size;
    }

    static UnicodeDeserializer getUnicodeDeserializer(UnicodeDeserializingMode unicodeDeserializingMode) {
        return unicodeDeserializingMode == UnicodeDeserializingMode.UNICODE_BMP ? new UnicodeDeserializer() {
            @Override
            public int readUnicode(char[] cArr, int i) {
                return ATNDeserializer.toInt(cArr[i]);
            }

            @Override
            public int size() {
                return 1;
            }
        } : new UnicodeDeserializer() {
            @Override
            public int readUnicode(char[] cArr, int i) {
                return ATNDeserializer.toInt32(cArr, i);
            }

            @Override
            public int size() {
                return 2;
            }
        };
    }

    protected static boolean isFeatureSupported(UUID uuid, UUID uuid2) {
        int iIndexOf = SUPPORTED_UUIDS.indexOf(uuid);
        return iIndexOf >= 0 && SUPPORTED_UUIDS.indexOf(uuid2) >= iIndexOf;
    }

    protected static int toInt(char c) {
        return c;
    }

    protected static int toInt32(char[] cArr, int i) {
        return (cArr[i + 1] << 16) | cArr[i];
    }

    protected static long toLong(char[] cArr, int i) {
        return (toInt32(cArr, i + 2) << 32) | (toInt32(cArr, i) & 4294967295L);
    }

    protected static UUID toUUID(char[] cArr, int i) {
        return new UUID(toLong(cArr, i + 4), toLong(cArr, i));
    }

    protected void checkCondition(boolean z) {
        checkCondition(z, null);
    }

    protected void checkCondition(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public ATN deserialize(char[] cArr) {
        ATNState next;
        Transition transition;
        char[] cArr2 = (char[]) cArr.clone();
        for (int i = 1; i < cArr2.length; i++) {
            cArr2[i] = (char) (cArr2[i] - 2);
        }
        int i2 = toInt(cArr2[0]);
        if (i2 != SERIALIZED_VERSION) {
            throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with version %d (expected %d).", Integer.valueOf(i2), Integer.valueOf(SERIALIZED_VERSION))));
        }
        UUID uuid = toUUID(cArr2, 1);
        if (!SUPPORTED_UUIDS.contains(uuid)) {
            throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with UUID %s (expected %s or a legacy UUID).", uuid, SERIALIZED_UUID)));
        }
        boolean zIsFeatureSupported = isFeatureSupported(ADDED_PRECEDENCE_TRANSITIONS, uuid);
        boolean zIsFeatureSupported2 = isFeatureSupported(ADDED_LEXER_ACTIONS, uuid);
        ATN atn = new ATN(ATNType.values()[toInt(cArr2[9])], toInt(cArr2[10]));
        ArrayList<Pair> arrayList = new ArrayList();
        ArrayList<Pair> arrayList2 = new ArrayList();
        int i3 = toInt(cArr2[11]);
        int i4 = 12;
        int i5 = 0;
        int i6 = 12;
        while (i5 < i3) {
            int i7 = i6 + 1;
            int i8 = toInt(cArr2[i6]);
            if (i8 == 0) {
                atn.addState(null);
                i6 = i7;
            } else {
                int i9 = i7 + 1;
                int i10 = toInt(cArr2[i7]);
                if (i10 == 65535) {
                    i10 = -1;
                }
                ATNState aTNStateStateFactory = stateFactory(i8, i10);
                if (i8 == i4) {
                    arrayList.add(new Pair((LoopEndState) aTNStateStateFactory, Integer.valueOf(toInt(cArr2[i9]))));
                    i9++;
                } else if (aTNStateStateFactory instanceof BlockStartState) {
                    arrayList2.add(new Pair((BlockStartState) aTNStateStateFactory, Integer.valueOf(toInt(cArr2[i9]))));
                    i9++;
                }
                atn.addState(aTNStateStateFactory);
                i6 = i9;
            }
            i5++;
            i4 = 12;
        }
        for (Pair pair : arrayList) {
            ((LoopEndState) pair.a).loopBackState = atn.states.get(((Integer) pair.b).intValue());
        }
        for (Pair pair2 : arrayList2) {
            ((BlockStartState) pair2.a).endState = (BlockEndState) atn.states.get(((Integer) pair2.b).intValue());
        }
        int i11 = toInt(cArr2[i6]);
        int i12 = i6 + 1;
        int i13 = 0;
        while (i13 < i11) {
            ((DecisionState) atn.states.get(toInt(cArr2[i12]))).nonGreedy = true;
            i13++;
            i12++;
        }
        if (zIsFeatureSupported) {
            int i14 = toInt(cArr2[i12]);
            i12++;
            int i15 = 0;
            while (i15 < i14) {
                ((RuleStartState) atn.states.get(toInt(cArr2[i12]))).isLeftRecursiveRule = true;
                i15++;
                i12++;
            }
        }
        int i16 = i12 + 1;
        int i17 = toInt(cArr2[i12]);
        if (atn.grammarType == ATNType.LEXER) {
            atn.ruleToTokenType = new int[i17];
        }
        atn.ruleToStartState = new RuleStartState[i17];
        int i18 = i16;
        for (int i19 = 0; i19 < i17; i19++) {
            int i20 = i18 + 1;
            atn.ruleToStartState[i19] = (RuleStartState) atn.states.get(toInt(cArr2[i18]));
            if (atn.grammarType == ATNType.LEXER) {
                i18 = i20 + 1;
                int i21 = toInt(cArr2[i20]);
                if (i21 == 65535) {
                    i21 = -1;
                }
                atn.ruleToTokenType[i19] = i21;
                if (!isFeatureSupported(ADDED_LEXER_ACTIONS, uuid)) {
                    i20 = i18 + 1;
                    toInt(cArr2[i18]);
                    i18 = i20;
                }
            } else {
                i18 = i20;
            }
        }
        atn.ruleToStopState = new RuleStopState[i17];
        for (ATNState aTNState : atn.states) {
            if (aTNState instanceof RuleStopState) {
                RuleStopState ruleStopState = (RuleStopState) aTNState;
                atn.ruleToStopState[aTNState.ruleIndex] = ruleStopState;
                atn.ruleToStartState[aTNState.ruleIndex].stopState = ruleStopState;
            }
        }
        int i22 = toInt(cArr2[i18]);
        int i23 = i18 + 1;
        int i24 = 0;
        while (i24 < i22) {
            atn.modeToStartState.add((TokensStartState) atn.states.get(toInt(cArr2[i23])));
            i24++;
            i23++;
        }
        List<IntervalSet> arrayList3 = new ArrayList<>();
        int iDeserializeSets = deserializeSets(cArr2, i23, arrayList3, getUnicodeDeserializer(UnicodeDeserializingMode.UNICODE_BMP));
        if (isFeatureSupported(ADDED_UNICODE_SMP, uuid)) {
            iDeserializeSets = deserializeSets(cArr2, iDeserializeSets, arrayList3, getUnicodeDeserializer(UnicodeDeserializingMode.UNICODE_SMP));
        }
        int i25 = iDeserializeSets + 1;
        int i26 = 0;
        for (int i27 = toInt(cArr2[iDeserializeSets]); i26 < i27; i27 = i27) {
            int i28 = toInt(cArr2[i25]);
            atn.states.get(i28).addTransition(edgeFactory(atn, toInt(cArr2[i25 + 2]), i28, toInt(cArr2[i25 + 1]), toInt(cArr2[i25 + 3]), toInt(cArr2[i25 + 4]), toInt(cArr2[i25 + 5]), arrayList3));
            i25 += 6;
            i26++;
        }
        for (ATNState aTNState2 : atn.states) {
            for (int i29 = 0; i29 < aTNState2.getNumberOfTransitions(); i29++) {
                Transition transition2 = aTNState2.transition(i29);
                if (transition2 instanceof RuleTransition) {
                    RuleTransition ruleTransition = (RuleTransition) transition2;
                    atn.ruleToStopState[ruleTransition.target.ruleIndex].addTransition(new EpsilonTransition(ruleTransition.followState, (atn.ruleToStartState[ruleTransition.target.ruleIndex].isLeftRecursiveRule && ruleTransition.precedence == 0) ? ruleTransition.target.ruleIndex : -1));
                }
            }
        }
        for (ATNState aTNState3 : atn.states) {
            if (aTNState3 instanceof BlockStartState) {
                BlockStartState blockStartState = (BlockStartState) aTNState3;
                if (blockStartState.endState == null) {
                    throw new IllegalStateException();
                }
                if (blockStartState.endState.startState != null) {
                    throw new IllegalStateException();
                }
                blockStartState.endState.startState = blockStartState;
            }
            if (aTNState3 instanceof PlusLoopbackState) {
                PlusLoopbackState plusLoopbackState = (PlusLoopbackState) aTNState3;
                for (int i30 = 0; i30 < plusLoopbackState.getNumberOfTransitions(); i30++) {
                    ATNState aTNState4 = plusLoopbackState.transition(i30).target;
                    if (aTNState4 instanceof PlusBlockStartState) {
                        ((PlusBlockStartState) aTNState4).loopBackState = plusLoopbackState;
                    }
                }
            } else if (aTNState3 instanceof StarLoopbackState) {
                StarLoopbackState starLoopbackState = (StarLoopbackState) aTNState3;
                for (int i31 = 0; i31 < starLoopbackState.getNumberOfTransitions(); i31++) {
                    ATNState aTNState5 = starLoopbackState.transition(i31).target;
                    if (aTNState5 instanceof StarLoopEntryState) {
                        ((StarLoopEntryState) aTNState5).loopBackState = starLoopbackState;
                    }
                }
            }
        }
        int i32 = i25 + 1;
        int i33 = toInt(cArr2[i25]);
        int i34 = 1;
        while (i34 <= i33) {
            int i35 = i32 + 1;
            DecisionState decisionState = (DecisionState) atn.states.get(toInt(cArr2[i32]));
            atn.decisionToState.add(decisionState);
            decisionState.decision = i34 - 1;
            i34++;
            i32 = i35;
        }
        if (atn.grammarType == ATNType.LEXER) {
            if (zIsFeatureSupported2) {
                int i36 = i32 + 1;
                atn.lexerActions = new LexerAction[toInt(cArr2[i32])];
                int i37 = 0;
                while (i37 < atn.lexerActions.length) {
                    int i38 = i36 + 1;
                    LexerActionType lexerActionType = LexerActionType.values()[toInt(cArr2[i36])];
                    int i39 = i38 + 1;
                    int i40 = toInt(cArr2[i38]);
                    if (i40 == 65535) {
                        i40 = -1;
                    }
                    int i41 = i39 + 1;
                    int i42 = toInt(cArr2[i39]);
                    if (i42 == 65535) {
                        i42 = -1;
                    }
                    atn.lexerActions[i37] = lexerActionFactory(lexerActionType, i40, i42);
                    i37++;
                    i36 = i41;
                }
            } else {
                ArrayList arrayList4 = new ArrayList();
                for (ATNState aTNState6 : atn.states) {
                    for (int i43 = 0; i43 < aTNState6.getNumberOfTransitions(); i43++) {
                        Transition transition3 = aTNState6.transition(i43);
                        if (transition3 instanceof ActionTransition) {
                            ActionTransition actionTransition = (ActionTransition) transition3;
                            int i44 = actionTransition.ruleIndex;
                            LexerCustomAction lexerCustomAction = new LexerCustomAction(i44, actionTransition.actionIndex);
                            aTNState6.setTransition(i43, new ActionTransition(transition3.target, i44, arrayList4.size(), false));
                            arrayList4.add(lexerCustomAction);
                        }
                    }
                }
                atn.lexerActions = (LexerAction[]) arrayList4.toArray(new LexerAction[arrayList4.size()]);
            }
        }
        markPrecedenceDecisions(atn);
        if (this.deserializationOptions.isVerifyATN()) {
            verifyATN(atn);
        }
        if (this.deserializationOptions.isGenerateRuleBypassTransitions() && atn.grammarType == ATNType.PARSER) {
            atn.ruleToTokenType = new int[atn.ruleToStartState.length];
            for (int i45 = 0; i45 < atn.ruleToStartState.length; i45++) {
                atn.ruleToTokenType[i45] = atn.maxTokenType + i45 + 1;
            }
            for (int i46 = 0; i46 < atn.ruleToStartState.length; i46++) {
                BasicBlockStartState basicBlockStartState = new BasicBlockStartState();
                basicBlockStartState.ruleIndex = i46;
                atn.addState(basicBlockStartState);
                BlockEndState blockEndState = new BlockEndState();
                blockEndState.ruleIndex = i46;
                atn.addState(blockEndState);
                basicBlockStartState.endState = blockEndState;
                atn.defineDecisionState(basicBlockStartState);
                blockEndState.startState = basicBlockStartState;
                if (atn.ruleToStartState[i46].isLeftRecursiveRule) {
                    Iterator<ATNState> it = atn.states.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (next.ruleIndex == i46 && (next instanceof StarLoopEntryState)) {
                            ATNState aTNState7 = next.transition(next.getNumberOfTransitions() - 1).target;
                            if ((aTNState7 instanceof LoopEndState) && aTNState7.epsilonOnlyTransitions && (aTNState7.transition(0).target instanceof RuleStopState)) {
                                break;
                            }
                        }
                    }
                    if (next == null) {
                        throw new UnsupportedOperationException("Couldn't identify final state of the precedence rule prefix section.");
                    }
                    transition = ((StarLoopEntryState) next).loopBackState.transition(0);
                } else {
                    next = atn.ruleToStopState[i46];
                    transition = null;
                }
                Iterator<ATNState> it2 = atn.states.iterator();
                while (it2.hasNext()) {
                    for (Transition transition4 : it2.next().transitions) {
                        if (transition4 != transition && transition4.target == next) {
                            transition4.target = blockEndState;
                        }
                    }
                }
                while (atn.ruleToStartState[i46].getNumberOfTransitions() > 0) {
                    basicBlockStartState.addTransition(atn.ruleToStartState[i46].removeTransition(atn.ruleToStartState[i46].getNumberOfTransitions() - 1));
                }
                atn.ruleToStartState[i46].addTransition(new EpsilonTransition(basicBlockStartState));
                blockEndState.addTransition(new EpsilonTransition(next));
                ATNState basicState = new BasicState();
                atn.addState(basicState);
                basicState.addTransition(new AtomTransition(blockEndState, atn.ruleToTokenType[i46]));
                basicBlockStartState.addTransition(new EpsilonTransition(basicState));
            }
            if (this.deserializationOptions.isVerifyATN()) {
                verifyATN(atn);
            }
        }
        return atn;
    }

    protected Transition edgeFactory(ATN atn, int i, int i2, int i3, int i4, int i5, int i6, List<IntervalSet> list) {
        ATNState aTNState = atn.states.get(i3);
        switch (i) {
            case 1:
                return new EpsilonTransition(aTNState);
            case 2:
                return i6 != 0 ? new RangeTransition(aTNState, -1, i5) : new RangeTransition(aTNState, i4, i5);
            case 3:
                return new RuleTransition((RuleStartState) atn.states.get(i4), i5, i6, aTNState);
            case 4:
                return new PredicateTransition(aTNState, i4, i5, i6 != 0);
            case 5:
                return i6 != 0 ? new AtomTransition(aTNState, -1) : new AtomTransition(aTNState, i4);
            case 6:
                return new ActionTransition(aTNState, i4, i5, i6 != 0);
            case 7:
                return new SetTransition(aTNState, list.get(i4));
            case 8:
                return new NotSetTransition(aTNState, list.get(i4));
            case 9:
                return new WildcardTransition(aTNState);
            case 10:
                return new PrecedencePredicateTransition(aTNState, i4);
            default:
                throw new IllegalArgumentException("The specified transition type is not valid.");
        }
    }

    protected LexerAction lexerActionFactory(LexerActionType lexerActionType, int i, int i2) {
        switch (AnonymousClass3.$SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[lexerActionType.ordinal()]) {
            case 1:
                return new LexerChannelAction(i);
            case 2:
                return new LexerCustomAction(i, i2);
            case 3:
                return new LexerModeAction(i);
            case 4:
                return LexerMoreAction.INSTANCE;
            case 5:
                return LexerPopModeAction.INSTANCE;
            case 6:
                return new LexerPushModeAction(i);
            case 7:
                return LexerSkipAction.INSTANCE;
            case 8:
                return new LexerTypeAction(i);
            default:
                throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified lexer action type %d is not valid.", lexerActionType));
        }
    }

    protected void markPrecedenceDecisions(ATN atn) {
        for (ATNState aTNState : atn.states) {
            if ((aTNState instanceof StarLoopEntryState) && atn.ruleToStartState[aTNState.ruleIndex].isLeftRecursiveRule) {
                ATNState aTNState2 = aTNState.transition(aTNState.getNumberOfTransitions() - 1).target;
                if ((aTNState2 instanceof LoopEndState) && aTNState2.epsilonOnlyTransitions && (aTNState2.transition(0).target instanceof RuleStopState)) {
                    ((StarLoopEntryState) aTNState).isPrecedenceDecision = true;
                }
            }
        }
    }

    protected ATNState stateFactory(int i, int i2) {
        ATNState basicState;
        switch (i) {
            case 0:
                return null;
            case 1:
                basicState = new BasicState();
                break;
            case 2:
                basicState = new RuleStartState();
                break;
            case 3:
                basicState = new BasicBlockStartState();
                break;
            case 4:
                basicState = new PlusBlockStartState();
                break;
            case 5:
                basicState = new StarBlockStartState();
                break;
            case 6:
                basicState = new TokensStartState();
                break;
            case 7:
                basicState = new RuleStopState();
                break;
            case 8:
                basicState = new BlockEndState();
                break;
            case 9:
                basicState = new StarLoopbackState();
                break;
            case 10:
                basicState = new StarLoopEntryState();
                break;
            case 11:
                basicState = new PlusLoopbackState();
                break;
            case 12:
                basicState = new LoopEndState();
                break;
            default:
                throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified state type %d is not valid.", Integer.valueOf(i)));
        }
        basicState.ruleIndex = i2;
        return basicState;
    }

    protected void verifyATN(ATN atn) {
        for (ATNState aTNState : atn.states) {
            if (aTNState != null) {
                checkCondition(aTNState.onlyHasEpsilonTransitions() || aTNState.getNumberOfTransitions() <= 1);
                if (aTNState instanceof PlusBlockStartState) {
                    checkCondition(((PlusBlockStartState) aTNState).loopBackState != null);
                }
                if (aTNState instanceof StarLoopEntryState) {
                    StarLoopEntryState starLoopEntryState = (StarLoopEntryState) aTNState;
                    checkCondition(starLoopEntryState.loopBackState != null);
                    checkCondition(starLoopEntryState.getNumberOfTransitions() == 2);
                    if (starLoopEntryState.transition(0).target instanceof StarBlockStartState) {
                        checkCondition(starLoopEntryState.transition(1).target instanceof LoopEndState);
                        checkCondition(!starLoopEntryState.nonGreedy);
                    } else {
                        if (!(starLoopEntryState.transition(0).target instanceof LoopEndState)) {
                            throw new IllegalStateException();
                        }
                        checkCondition(starLoopEntryState.transition(1).target instanceof StarBlockStartState);
                        checkCondition(starLoopEntryState.nonGreedy);
                    }
                }
                if (aTNState instanceof StarLoopbackState) {
                    checkCondition(aTNState.getNumberOfTransitions() == 1);
                    checkCondition(aTNState.transition(0).target instanceof StarLoopEntryState);
                }
                if (aTNState instanceof LoopEndState) {
                    checkCondition(((LoopEndState) aTNState).loopBackState != null);
                }
                if (aTNState instanceof RuleStartState) {
                    checkCondition(((RuleStartState) aTNState).stopState != null);
                }
                if (aTNState instanceof BlockStartState) {
                    checkCondition(((BlockStartState) aTNState).endState != null);
                }
                if (aTNState instanceof BlockEndState) {
                    checkCondition(((BlockEndState) aTNState).startState != null);
                }
                if (aTNState instanceof DecisionState) {
                    DecisionState decisionState = (DecisionState) aTNState;
                    checkCondition(decisionState.getNumberOfTransitions() <= 1 || decisionState.decision >= 0);
                } else {
                    checkCondition(aTNState.getNumberOfTransitions() <= 1 || (aTNState instanceof RuleStopState));
                }
            }
        }
    }
}
