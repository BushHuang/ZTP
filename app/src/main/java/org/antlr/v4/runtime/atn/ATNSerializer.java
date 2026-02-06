package org.antlr.v4.runtime.atn;

import java.io.InvalidClassException;
import java.lang.Character;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.antlr.v4.runtime.atn.ATNDeserializer;
import org.antlr.v4.runtime.misc.IntegerList;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.misc.IntervalSet;
import org.antlr.v4.runtime.misc.Utils;

public class ATNSerializer {
    static final boolean $assertionsDisabled = false;
    public ATN atn;
    private List<String> tokenNames;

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

    private interface CodePointSerializer {
        void serializeCodePoint(IntegerList integerList, int i);
    }

    public ATNSerializer(ATN atn) {
        this.atn = atn;
    }

    public ATNSerializer(ATN atn, List<String> list) {
        this.atn = atn;
        this.tokenNames = list;
    }

    private int appendSets(StringBuilder sb, char[] cArr, int i, int i2, int i3, ATNDeserializer.UnicodeDeserializer unicodeDeserializer) {
        int i4 = 0;
        while (i4 < i2) {
            int i5 = i + 1;
            int i6 = ATNDeserializer.toInt(cArr[i]);
            sb.append(i4 + i3);
            sb.append(":");
            int size = i5 + 1;
            boolean z = cArr[i5] != 0;
            if (z) {
                sb.append(getTokenName(-1));
            }
            for (int i7 = 0; i7 < i6; i7++) {
                if (z || i7 > 0) {
                    sb.append(", ");
                }
                int unicode = unicodeDeserializer.readUnicode(cArr, size);
                int size2 = size + unicodeDeserializer.size();
                int unicode2 = unicodeDeserializer.readUnicode(cArr, size2);
                size = size2 + unicodeDeserializer.size();
                sb.append(getTokenName(unicode));
                sb.append("..");
                sb.append(getTokenName(unicode2));
            }
            sb.append("\n");
            i4++;
            i = size;
        }
        return i;
    }

    public static String getDecoded(ATN atn, List<String> list) {
        return new ATNSerializer(atn, list).decode(Utils.toCharArray(getSerialized(atn)));
    }

    public static IntegerList getSerialized(ATN atn) {
        return new ATNSerializer(atn).serialize();
    }

    public static char[] getSerializedAsChars(ATN atn) {
        return Utils.toCharArray(getSerialized(atn));
    }

    public static String getSerializedAsString(ATN atn) {
        return new String(getSerializedAsChars(atn));
    }

    private void serializeInt(IntegerList integerList, int i) {
        integerList.add((char) i);
        integerList.add((char) (i >> 16));
    }

    private void serializeLong(IntegerList integerList, long j) {
        serializeInt(integerList, (int) j);
        serializeInt(integerList, (int) (j >> 32));
    }

    private static void serializeSets(IntegerList integerList, Collection<IntervalSet> collection, CodePointSerializer codePointSerializer) {
        integerList.add(collection.size());
        for (IntervalSet intervalSet : collection) {
            boolean zContains = intervalSet.contains(-1);
            if (zContains && intervalSet.getIntervals().get(0).b == -1) {
                integerList.add(intervalSet.getIntervals().size() - 1);
            } else {
                integerList.add(intervalSet.getIntervals().size());
            }
            integerList.add(zContains ? 1 : 0);
            for (Interval interval : intervalSet.getIntervals()) {
                if (interval.a != -1) {
                    codePointSerializer.serializeCodePoint(integerList, interval.a);
                } else if (interval.b != -1) {
                    codePointSerializer.serializeCodePoint(integerList, 0);
                }
                codePointSerializer.serializeCodePoint(integerList, interval.b);
            }
        }
    }

    private void serializeUUID(IntegerList integerList, UUID uuid) {
        serializeLong(integerList, uuid.getLeastSignificantBits());
        serializeLong(integerList, uuid.getMostSignificantBits());
    }

    public String decode(char[] cArr) {
        int i;
        String str;
        char[] cArr2 = (char[]) cArr.clone();
        for (int i2 = 1; i2 < cArr2.length; i2++) {
            cArr2[i2] = (char) (cArr2[i2] - 2);
        }
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        int i4 = ATNDeserializer.toInt(cArr2[0]);
        if (i4 != ATNDeserializer.SERIALIZED_VERSION) {
            throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), String.format("Could not deserialize ATN with version %d (expected %d).", Integer.valueOf(i4), Integer.valueOf(ATNDeserializer.SERIALIZED_VERSION))));
        }
        UUID uuid = ATNDeserializer.toUUID(cArr2, 1);
        if (!uuid.equals(ATNDeserializer.SERIALIZED_UUID)) {
            throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with UUID %s (expected %s).", uuid, ATNDeserializer.SERIALIZED_UUID)));
        }
        int i5 = ATNDeserializer.toInt(cArr2[10]);
        sb.append("max type ");
        sb.append(i5);
        sb.append("\n");
        int i6 = ATNDeserializer.toInt(cArr2[11]);
        int i7 = 12;
        for (int i8 = 0; i8 < i6; i8++) {
            int i9 = i7 + 1;
            int i10 = ATNDeserializer.toInt(cArr2[i7]);
            if (i10 == 0) {
                i7 = i9;
            } else {
                int i11 = i9 + 1;
                int i12 = ATNDeserializer.toInt(cArr2[i9]);
                if (i12 == 65535) {
                    i12 = -1;
                }
                if (i10 == 12) {
                    i = i11 + 1;
                    str = " " + ATNDeserializer.toInt(cArr2[i11]);
                } else if (i10 == 4 || i10 == 5 || i10 == 3) {
                    i = i11 + 1;
                    str = " " + ATNDeserializer.toInt(cArr2[i11]);
                } else {
                    i = i11;
                    str = "";
                }
                sb.append(i8);
                sb.append(":");
                sb.append(ATNState.serializationNames.get(i10));
                sb.append(" ");
                sb.append(i12);
                sb.append(str);
                sb.append("\n");
                i7 = i;
            }
        }
        int i13 = i7 + 1;
        int i14 = ATNDeserializer.toInt(cArr2[i7]);
        int i15 = 0;
        while (i15 < i14) {
            ATNDeserializer.toInt(cArr2[i13]);
            i15++;
            i13++;
        }
        int i16 = i13 + 1;
        int i17 = ATNDeserializer.toInt(cArr2[i13]);
        int i18 = 0;
        while (i18 < i17) {
            ATNDeserializer.toInt(cArr2[i16]);
            i18++;
            i16++;
        }
        int i19 = i16 + 1;
        int i20 = ATNDeserializer.toInt(cArr2[i16]);
        for (int i21 = 0; i21 < i20; i21++) {
            int i22 = i19 + 1;
            int i23 = ATNDeserializer.toInt(cArr2[i19]);
            if (this.atn.grammarType == ATNType.LEXER) {
                int i24 = i22 + 1;
                int i25 = ATNDeserializer.toInt(cArr2[i22]);
                sb.append("rule ");
                sb.append(i21);
                sb.append(":");
                sb.append(i23);
                sb.append(" ");
                sb.append(i25);
                sb.append('\n');
                i19 = i24;
            } else {
                sb.append("rule ");
                sb.append(i21);
                sb.append(":");
                sb.append(i23);
                sb.append('\n');
                i19 = i22;
            }
        }
        int i26 = i19 + 1;
        int i27 = ATNDeserializer.toInt(cArr2[i19]);
        int i28 = 0;
        while (i28 < i27) {
            int i29 = i26 + 1;
            int i30 = ATNDeserializer.toInt(cArr2[i26]);
            sb.append("mode ");
            sb.append(i28);
            sb.append(":");
            sb.append(i30);
            sb.append('\n');
            i28++;
            i26 = i29;
        }
        int i31 = ATNDeserializer.toInt(cArr2[i26]);
        int iAppendSets = appendSets(sb, cArr2, i26 + 1, i31, 0, ATNDeserializer.getUnicodeDeserializer(ATNDeserializer.UnicodeDeserializingMode.UNICODE_BMP));
        int iAppendSets2 = appendSets(sb, cArr2, iAppendSets + 1, ATNDeserializer.toInt(cArr2[iAppendSets]), i31, ATNDeserializer.getUnicodeDeserializer(ATNDeserializer.UnicodeDeserializingMode.UNICODE_SMP));
        int i32 = iAppendSets2 + 1;
        int i33 = ATNDeserializer.toInt(cArr2[iAppendSets2]);
        for (int i34 = 0; i34 < i33; i34++) {
            int i35 = ATNDeserializer.toInt(cArr2[i32]);
            int i36 = ATNDeserializer.toInt(cArr2[i32 + 1]);
            int i37 = ATNDeserializer.toInt(cArr2[i32 + 2]);
            int i38 = ATNDeserializer.toInt(cArr2[i32 + 3]);
            int i39 = ATNDeserializer.toInt(cArr2[i32 + 4]);
            int i40 = ATNDeserializer.toInt(cArr2[i32 + 5]);
            sb.append(i35);
            sb.append("->");
            sb.append(i36);
            sb.append(" ");
            sb.append(Transition.serializationNames.get(i37));
            sb.append(" ");
            sb.append(i38);
            sb.append(",");
            sb.append(i39);
            sb.append(",");
            sb.append(i40);
            sb.append("\n");
            i32 += 6;
        }
        int i41 = i32 + 1;
        int i42 = ATNDeserializer.toInt(cArr2[i32]);
        int i43 = 0;
        while (i43 < i42) {
            int i44 = i41 + 1;
            int i45 = ATNDeserializer.toInt(cArr2[i41]);
            sb.append(i43);
            sb.append(":");
            sb.append(i45);
            sb.append("\n");
            i43++;
            i41 = i44;
        }
        if (this.atn.grammarType == ATNType.LEXER) {
            int i46 = i41 + 1;
            int i47 = ATNDeserializer.toInt(cArr2[i41]);
            while (i3 < i47) {
                int i48 = i46 + 1;
                LexerActionType lexerActionType = LexerActionType.values()[ATNDeserializer.toInt(cArr2[i46])];
                int i49 = i48 + 1;
                ATNDeserializer.toInt(cArr2[i48]);
                ATNDeserializer.toInt(cArr2[i49]);
                i3++;
                i46 = i49 + 1;
            }
        }
        return sb.toString();
    }

    public String getTokenName(int i) {
        if (i == -1) {
            return "EOF";
        }
        if (this.atn.grammarType != ATNType.LEXER || i < 0 || i > 65535) {
            List<String> list = this.tokenNames;
            return (list == null || i < 0 || i >= list.size()) ? String.valueOf(i) : this.tokenNames.get(i);
        }
        if (i == 12) {
            return "'\\f'";
        }
        if (i == 13) {
            return "'\\r'";
        }
        if (i == 39) {
            return "'\\''";
        }
        if (i == 92) {
            return "'\\\\'";
        }
        switch (i) {
            case 8:
                return "'\\b'";
            case 9:
                return "'\\t'";
            case 10:
                return "'\\n'";
            default:
                char c = (char) i;
                if (Character.UnicodeBlock.of(c) == Character.UnicodeBlock.BASIC_LATIN && !Character.isISOControl(c)) {
                    return '\'' + Character.toString(c) + '\'';
                }
                return "'\\u" + Integer.toHexString(i | 65536).toUpperCase().substring(1, 5) + "'";
        }
    }

    public IntegerList serialize() {
        int i;
        int i2;
        int i3;
        int iIntValue;
        int i4;
        int i5;
        int i6;
        IntegerList integerList = new IntegerList();
        integerList.add(ATNDeserializer.SERIALIZED_VERSION);
        serializeUUID(integerList, ATNDeserializer.SERIALIZED_UUID);
        integerList.add(this.atn.grammarType.ordinal());
        integerList.add(this.atn.maxTokenType);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IntegerList integerList2 = new IntegerList();
        IntegerList integerList3 = new IntegerList();
        integerList.add(this.atn.states.size());
        Iterator<ATNState> it = this.atn.states.iterator();
        int numberOfTransitions = 0;
        while (true) {
            i = 7;
            if (!it.hasNext()) {
                break;
            }
            ATNState next = it.next();
            if (next == null) {
                integerList.add(0);
            } else {
                int stateType = next.getStateType();
                if ((next instanceof DecisionState) && ((DecisionState) next).nonGreedy) {
                    integerList2.add(next.stateNumber);
                }
                if ((next instanceof RuleStartState) && ((RuleStartState) next).isLeftRecursiveRule) {
                    integerList3.add(next.stateNumber);
                }
                integerList.add(stateType);
                if (next.ruleIndex == -1) {
                    integerList.add(65535);
                } else {
                    integerList.add(next.ruleIndex);
                }
                if (next.getStateType() == 12) {
                    integerList.add(((LoopEndState) next).loopBackState.stateNumber);
                } else if (next instanceof BlockStartState) {
                    integerList.add(((BlockStartState) next).endState.stateNumber);
                }
                if (next.getStateType() != 7) {
                    numberOfTransitions += next.getNumberOfTransitions();
                }
                for (int i7 = 0; i7 < next.getNumberOfTransitions(); i7++) {
                    Transition transition = next.transition(i7);
                    int iIntValue2 = Transition.serializationTypes.get(transition.getClass()).intValue();
                    if (iIntValue2 == 7 || iIntValue2 == 8) {
                        linkedHashMap.put(((SetTransition) transition).set, true);
                    }
                }
            }
        }
        integerList.add(integerList2.size());
        for (int i8 = 0; i8 < integerList2.size(); i8++) {
            integerList.add(integerList2.get(i8));
        }
        integerList.add(integerList3.size());
        for (int i9 = 0; i9 < integerList3.size(); i9++) {
            integerList.add(integerList3.get(i9));
        }
        int length = this.atn.ruleToStartState.length;
        integerList.add(length);
        for (int i10 = 0; i10 < length; i10++) {
            integerList.add(this.atn.ruleToStartState[i10].stateNumber);
            if (this.atn.grammarType == ATNType.LEXER) {
                if (this.atn.ruleToTokenType[i10] == -1) {
                    integerList.add(65535);
                } else {
                    integerList.add(this.atn.ruleToTokenType[i10]);
                }
            }
        }
        int size = this.atn.modeToStartState.size();
        integerList.add(size);
        if (size > 0) {
            Iterator<TokensStartState> it2 = this.atn.modeToStartState.iterator();
            while (it2.hasNext()) {
                integerList.add(it2.next().stateNumber);
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (IntervalSet intervalSet : linkedHashMap.keySet()) {
            if (intervalSet.getMaxElement() <= 65535) {
                arrayList.add(intervalSet);
            } else {
                arrayList2.add(intervalSet);
            }
        }
        serializeSets(integerList, arrayList, new CodePointSerializer() {
            @Override
            public void serializeCodePoint(IntegerList integerList4, int i11) {
                integerList4.add(i11);
            }
        });
        serializeSets(integerList, arrayList2, new CodePointSerializer() {
            @Override
            public void serializeCodePoint(IntegerList integerList4, int i11) {
                ATNSerializer.this.serializeInt(integerList4, i11);
            }
        });
        HashMap map = new HashMap();
        Iterator it3 = arrayList.iterator();
        int i11 = 0;
        while (it3.hasNext()) {
            map.put((IntervalSet) it3.next(), Integer.valueOf(i11));
            i11++;
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            map.put((IntervalSet) it4.next(), Integer.valueOf(i11));
            i11++;
        }
        integerList.add(numberOfTransitions);
        for (ATNState aTNState : this.atn.states) {
            if (aTNState != null && aTNState.getStateType() != i) {
                int i12 = 0;
                while (i12 < aTNState.getNumberOfTransitions()) {
                    Transition transition2 = aTNState.transition(i12);
                    if (this.atn.states.get(transition2.target.stateNumber) == null) {
                        throw new IllegalStateException("Cannot serialize a transition to a removed state.");
                    }
                    int i13 = aTNState.stateNumber;
                    int i14 = transition2.target.stateNumber;
                    int iIntValue3 = Transition.serializationTypes.get(transition2.getClass()).intValue();
                    switch (iIntValue3) {
                        case 2:
                            RangeTransition rangeTransition = (RangeTransition) transition2;
                            int i15 = rangeTransition.from;
                            i3 = rangeTransition.to;
                            if (i15 == -1) {
                                iIntValue = 0;
                                i4 = 1;
                                break;
                            } else {
                                iIntValue = i15;
                                i4 = 0;
                                break;
                            }
                        case 3:
                            RuleTransition ruleTransition = (RuleTransition) transition2;
                            i14 = ruleTransition.followState.stateNumber;
                            i5 = ruleTransition.target.stateNumber;
                            i3 = ruleTransition.ruleIndex;
                            i6 = ruleTransition.precedence;
                            int i16 = i5;
                            i4 = i6;
                            iIntValue = i16;
                            break;
                        case 4:
                            PredicateTransition predicateTransition = (PredicateTransition) transition2;
                            i5 = predicateTransition.ruleIndex;
                            i3 = predicateTransition.predIndex;
                            i6 = predicateTransition.isCtxDependent;
                            int i162 = i5;
                            i4 = i6;
                            iIntValue = i162;
                            break;
                        case 5:
                            iIntValue = ((AtomTransition) transition2).label;
                            if (iIntValue == -1) {
                                iIntValue = 0;
                                i4 = 1;
                            } else {
                                i4 = 0;
                            }
                            i3 = 0;
                            break;
                        case 6:
                            ActionTransition actionTransition = (ActionTransition) transition2;
                            int i17 = actionTransition.ruleIndex;
                            int i18 = actionTransition.actionIndex;
                            if (i18 == -1) {
                                i18 = 65535;
                            }
                            int i19 = i18;
                            i4 = actionTransition.isCtxDependent ? 1 : 0;
                            iIntValue = i17;
                            i3 = i19;
                            break;
                        case 7:
                            iIntValue = ((Integer) map.get(((SetTransition) transition2).set)).intValue();
                            i4 = 0;
                            i3 = 0;
                            break;
                        case 8:
                            iIntValue = ((Integer) map.get(((SetTransition) transition2).set)).intValue();
                            i4 = 0;
                            i3 = 0;
                            break;
                        case 9:
                        default:
                            iIntValue = 0;
                            i4 = 0;
                            i3 = 0;
                            break;
                        case 10:
                            iIntValue = ((PrecedencePredicateTransition) transition2).precedence;
                            i4 = 0;
                            i3 = 0;
                            break;
                    }
                    integerList.add(i13);
                    integerList.add(i14);
                    integerList.add(iIntValue3);
                    integerList.add(iIntValue);
                    integerList.add(i3);
                    integerList.add(i4);
                    i12++;
                    i = 7;
                }
            }
        }
        integerList.add(this.atn.decisionToState.size());
        Iterator<DecisionState> it5 = this.atn.decisionToState.iterator();
        while (it5.hasNext()) {
            integerList.add(it5.next().stateNumber);
        }
        if (this.atn.grammarType == ATNType.LEXER) {
            integerList.add(this.atn.lexerActions.length);
            for (LexerAction lexerAction : this.atn.lexerActions) {
                integerList.add(lexerAction.getActionType().ordinal());
                switch (AnonymousClass3.$SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[lexerAction.getActionType().ordinal()]) {
                    case 1:
                        int channel = ((LexerChannelAction) lexerAction).getChannel();
                        if (channel == -1) {
                            channel = 65535;
                        }
                        integerList.add(channel);
                        integerList.add(0);
                        break;
                    case 2:
                        LexerCustomAction lexerCustomAction = (LexerCustomAction) lexerAction;
                        int ruleIndex = lexerCustomAction.getRuleIndex();
                        int actionIndex = lexerCustomAction.getActionIndex();
                        if (ruleIndex == -1) {
                            ruleIndex = 65535;
                        }
                        integerList.add(ruleIndex);
                        if (actionIndex == -1) {
                            actionIndex = 65535;
                        }
                        integerList.add(actionIndex);
                        break;
                    case 3:
                        int mode = ((LexerModeAction) lexerAction).getMode();
                        if (mode == -1) {
                            mode = 65535;
                        }
                        integerList.add(mode);
                        integerList.add(0);
                        break;
                    case 4:
                        integerList.add(0);
                        integerList.add(0);
                        break;
                    case 5:
                        integerList.add(0);
                        integerList.add(0);
                        break;
                    case 6:
                        int mode2 = ((LexerPushModeAction) lexerAction).getMode();
                        if (mode2 == -1) {
                            mode2 = 65535;
                        }
                        integerList.add(mode2);
                        integerList.add(0);
                        break;
                    case 7:
                        integerList.add(0);
                        integerList.add(0);
                        break;
                    case 8:
                        int type = ((LexerTypeAction) lexerAction).getType();
                        if (type == -1) {
                            type = 65535;
                        }
                        integerList.add(type);
                        integerList.add(0);
                        break;
                    default:
                        throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified lexer action type %s is not valid.", lexerAction.getActionType()));
                }
            }
        }
        for (i2 = 1; i2 < integerList.size(); i2++) {
            if (integerList.get(i2) < 0 || integerList.get(i2) > 65535) {
                throw new UnsupportedOperationException("Serialized ATN data element " + integerList.get(i2) + " element " + i2 + " out of range 0..65535");
            }
            integerList.set(i2, (integerList.get(i2) + 2) & 65535);
        }
        return integerList;
    }
}
