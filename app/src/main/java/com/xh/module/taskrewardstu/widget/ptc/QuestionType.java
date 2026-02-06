package com.xh.module.taskrewardstu.widget.ptc;

import kotlin.Deprecated;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\"\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0013\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0002\u001a\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0018\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0006R\u0014\u0010\u001a\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0006R\u0014\u0010\u001c\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0006R\u0014\u0010\u001e\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0006R\u0014\u0010 \u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0006R\u0014\u0010\"\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0006R\u0014\u0010$\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0006¨\u0006&"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/ptc/QuestionType;", "", "()V", "ANCIENT_POEM_RECITE", "", "getANCIENT_POEM_RECITE", "()I", "SUBJECT_ARTS", "getSUBJECT_ARTS", "SUBJECT_CHOICE", "getSUBJECT_CHOICE", "SUBJECT_COMPLETION_OBJ", "getSUBJECT_COMPLETION_OBJ", "SUBJECT_COMPLETION_SUB", "getSUBJECT_COMPLETION_SUB", "SUBJECT_JUDGE", "getSUBJECT_JUDGE", "SUBJECT_LISTENING", "getSUBJECT_LISTENING", "SUBJECT_MIXTURE", "getSUBJECT_MIXTURE$annotations", "getSUBJECT_MIXTURE", "SUBJECT_READING", "getSUBJECT_READING", "SUBJECT_SCIENCE", "getSUBJECT_SCIENCE", "SUBJECT_SENTENCE_SPELL", "getSUBJECT_SENTENCE_SPELL", "SUBJECT_SUBSECTION", "getSUBJECT_SUBSECTION", "SUBJECT_WORD_LISTENING_SPELL", "getSUBJECT_WORD_LISTENING_SPELL", "SUBJECT_WORD_SPELL", "getSUBJECT_WORD_SPELL", "TEXT_CHOICE", "getTEXT_CHOICE", "TEXT_DICTATION", "getTEXT_DICTATION", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QuestionType {
    public static final QuestionType INSTANCE = new QuestionType();
    private static final int SUBJECT_CHOICE = 1;
    private static final int SUBJECT_JUDGE = 2;
    private static final int SUBJECT_COMPLETION_SUB = 3;
    private static final int SUBJECT_COMPLETION_OBJ = 4;
    private static final int SUBJECT_ARTS = 5;
    private static final int SUBJECT_SCIENCE = 6;
    private static final int SUBJECT_READING = 7;
    private static final int SUBJECT_MIXTURE = 8;
    private static final int SUBJECT_LISTENING = 9;
    private static final int SUBJECT_SUBSECTION = 10;
    private static final int SUBJECT_WORD_SPELL = 21;
    private static final int SUBJECT_SENTENCE_SPELL = 22;
    private static final int SUBJECT_WORD_LISTENING_SPELL = 23;
    private static final int TEXT_DICTATION = 25;
    private static final int TEXT_CHOICE = 11;
    private static final int ANCIENT_POEM_RECITE = 26;

    private QuestionType() {
    }

    @Deprecated(message = "this function is deprecated!")
    public static void getSUBJECT_MIXTURE$annotations() {
    }

    public final int getANCIENT_POEM_RECITE() {
        return ANCIENT_POEM_RECITE;
    }

    public final int getSUBJECT_ARTS() {
        return SUBJECT_ARTS;
    }

    public final int getSUBJECT_CHOICE() {
        return SUBJECT_CHOICE;
    }

    public final int getSUBJECT_COMPLETION_OBJ() {
        return SUBJECT_COMPLETION_OBJ;
    }

    public final int getSUBJECT_COMPLETION_SUB() {
        return SUBJECT_COMPLETION_SUB;
    }

    public final int getSUBJECT_JUDGE() {
        return SUBJECT_JUDGE;
    }

    public final int getSUBJECT_LISTENING() {
        return SUBJECT_LISTENING;
    }

    public final int getSUBJECT_MIXTURE() {
        return SUBJECT_MIXTURE;
    }

    public final int getSUBJECT_READING() {
        return SUBJECT_READING;
    }

    public final int getSUBJECT_SCIENCE() {
        return SUBJECT_SCIENCE;
    }

    public final int getSUBJECT_SENTENCE_SPELL() {
        return SUBJECT_SENTENCE_SPELL;
    }

    public final int getSUBJECT_SUBSECTION() {
        return SUBJECT_SUBSECTION;
    }

    public final int getSUBJECT_WORD_LISTENING_SPELL() {
        return SUBJECT_WORD_LISTENING_SPELL;
    }

    public final int getSUBJECT_WORD_SPELL() {
        return SUBJECT_WORD_SPELL;
    }

    public final int getTEXT_CHOICE() {
        return TEXT_CHOICE;
    }

    public final int getTEXT_DICTATION() {
        return TEXT_DICTATION;
    }
}
