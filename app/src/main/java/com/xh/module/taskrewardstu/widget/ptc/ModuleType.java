package com.xh.module.taskrewardstu.widget.ptc;

import androidx.collection.ArrayMap;
import androidx.collection.ArrayMapKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR&\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R,\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00180\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/ptc/ModuleType;", "", "()V", "ANCIENT_ARTICLE", "", "ANCIENT_POETRY", "PRACTICE_TEXT", "TEXT_DICTATION", "articleHtmlStyle", "", "getArticleHtmlStyle", "()Ljava/lang/String;", "setArticleHtmlStyle", "(Ljava/lang/String;)V", "htmlStyle", "getHtmlStyle", "setHtmlStyle", "nameMap", "Landroidx/collection/ArrayMap;", "getNameMap", "()Landroidx/collection/ArrayMap;", "setNameMap", "(Landroidx/collection/ArrayMap;)V", "navMap", "", "getNavMap", "setNavMap", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ModuleType {
    public static final int ANCIENT_ARTICLE = 1;
    public static final int ANCIENT_POETRY = 3;
    public static final int PRACTICE_TEXT = 4;
    public static final int TEXT_DICTATION = 2;
    public static final ModuleType INSTANCE = new ModuleType();
    private static ArrayMap<Integer, String[]> navMap = ArrayMapKt.arrayMapOf(TuplesKt.to(2, new String[]{"学习", "闯关", "成绩"}), TuplesKt.to(1, new String[]{"导学", "学习", "闯关", "成绩"}), TuplesKt.to(3, new String[]{"学习", "朗读", "闯关", "成绩"}), TuplesKt.to(4, new String[]{"导学", "学习", "闯关", "成绩"}));
    private static ArrayMap<Integer, String> nameMap = ArrayMapKt.arrayMapOf(TuplesKt.to(2, "汉字听写"), TuplesKt.to(1, "古文通"), TuplesKt.to(3, "古诗通"), TuplesKt.to(4, "练字"));
    private static String htmlStyle = " <style>\n      :root {\n          font-size: 24px;\n          color: #000000;\n          opacity:0.8;      }\n      ruby {\n          margin: 0 .2em;\n          font-family: '楷体', serif;\n          font-size: 24px;\n      }\n      ruby rt {\n          font-family: \"Times New Roman\", serif;\n          font-size: 14px;\n      }\n      p {\n          margin: 0 0 12px 0;\n          font-size: 24px;\n          line-height: 48px ; \n            color: #000000;\n          opacity:0.8;      }\n     \t  .aaa {\n        margin: 0 0 12px 0;\n        font-size: 24px;\n        line-height: 48px ; \n          color: #000000;\n        opacity:0.6;     }\n  </style>";
    private static String articleHtmlStyle = " <style>\n      :root {\n          padding: 0 24px;\n          font-size: 18px;\n      }\n      ruby {\n          margin: 0 .2em;\n          font-size: 18px;\n      }\n      ruby rt {\n          font-family: \"Times New Roman\", serif;\n          font-size: 14px;\n      }\n      p {\n          padding: 0 24px;\n          margin: 0 0 12px 0;\n          font-size: 18px;\n          color: #000000;\n          opacity:0.6;      }\n  </style>";

    private ModuleType() {
    }

    public final String getArticleHtmlStyle() {
        return articleHtmlStyle;
    }

    public final String getHtmlStyle() {
        return htmlStyle;
    }

    public final ArrayMap<Integer, String> getNameMap() {
        return nameMap;
    }

    public final ArrayMap<Integer, String[]> getNavMap() {
        return navMap;
    }

    public final void setArticleHtmlStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        articleHtmlStyle = str;
    }

    public final void setHtmlStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        htmlStyle = str;
    }

    public final void setNameMap(ArrayMap<Integer, String> arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "<set-?>");
        nameMap = arrayMap;
    }

    public final void setNavMap(ArrayMap<Integer, String[]> arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "<set-?>");
        navMap = arrayMap;
    }
}
