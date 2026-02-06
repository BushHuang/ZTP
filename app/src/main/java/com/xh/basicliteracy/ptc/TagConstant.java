package com.xh.basicliteracy.ptc;

import android.graphics.Color;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xh/basicliteracy/ptc/TagConstant;", "", "()V", "SECTION_SEPARATOR", "", "SECTION_SEPARATOR_RESULT", "TAG_ANSWER", "TAG_BODY", "TAG_BR", "TAG_IMG", "TAG_P", "TAG_RT", "TAG_RUBY", "TAG_SUP", "TYPE_COMPLETION_STYLE", "", "TYPE_GU_SHI", "TYPE_GU_WEN", "TYPE_GU_WEN_BR", "TYPE_HAN_ZI", "TYPE_JUDGE", "TYPE_SUBJECT_SUBSECTION", "PenColor", "SectionImgStatus", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TagConstant {
    public static final TagConstant INSTANCE = new TagConstant();
    public static final String SECTION_SEPARATOR = " ┃ ";
    public static final String SECTION_SEPARATOR_RESULT = "┃";
    public static final String TAG_ANSWER = "answer";
    public static final String TAG_BODY = "body";
    public static final String TAG_BR = "br";
    public static final String TAG_IMG = "img";
    public static final String TAG_P = "p";
    public static final String TAG_RT = "rt";
    public static final String TAG_RUBY = "ruby";
    public static final String TAG_SUP = "sup";
    public static final int TYPE_COMPLETION_STYLE = 6;
    public static final int TYPE_GU_SHI = 1;
    public static final int TYPE_GU_WEN = 4;
    public static final int TYPE_GU_WEN_BR = 5;
    public static final int TYPE_HAN_ZI = 2;
    public static final int TYPE_JUDGE = 3;
    public static final int TYPE_SUBJECT_SUBSECTION = 7;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/xh/basicliteracy/ptc/TagConstant$PenColor;", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface PenColor {

        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/xh/basicliteracy/ptc/TagConstant$PenColor$Companion;", "", "()V", "BLUE", "", "getBLUE", "()I", "GRAY", "getGRAY", "setGRAY", "(I)V", "ORANGE", "getORANGE", "RED", "getRED", "VIOLET", "getVIOLET", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            static final Companion $$INSTANCE = new Companion();
            private static final int BLUE = Color.parseColor("#3091F2");
            private static final int RED = Color.parseColor("#ff0000");
            private static final int VIOLET = Color.parseColor("#914df6");
            private static int GRAY = Color.parseColor("#e5e5e5");
            private static final int ORANGE = Color.parseColor("#EC742E");

            private Companion() {
            }

            public final int getBLUE() {
                return BLUE;
            }

            public final int getGRAY() {
                return GRAY;
            }

            public final int getORANGE() {
                return ORANGE;
            }

            public final int getRED() {
                return RED;
            }

            public final int getVIOLET() {
                return VIOLET;
            }

            public final void setGRAY(int i) {
                GRAY = i;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/xh/basicliteracy/ptc/TagConstant$SectionImgStatus;", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface SectionImgStatus {

        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int SECTION_CHECKED = 1;
        public static final int SECTION_DEF = 0;
        public static final int SECTION_SPACE = 3;
        public static final int SECTION_WRONG = 2;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/xh/basicliteracy/ptc/TagConstant$SectionImgStatus$Companion;", "", "()V", "SECTION_CHECKED", "", "SECTION_DEF", "SECTION_SPACE", "SECTION_WRONG", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            static final Companion $$INSTANCE = new Companion();
            public static final int SECTION_CHECKED = 1;
            public static final int SECTION_DEF = 0;
            public static final int SECTION_SPACE = 3;
            public static final int SECTION_WRONG = 2;

            private Companion() {
            }
        }
    }

    private TagConstant() {
    }
}
