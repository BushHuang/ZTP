package com.xh.module.taskrewardstu.http.response;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b1\u0018\u00002\u00020\u0001Bå\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0010\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0002\u0010\u0018R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b\n\u0010,\"\u0004\b-\u0010.R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u0010 R.\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001a\"\u0004\b3\u0010\u001cR\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\"\"\u0004\b5\u0010$R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b6\u0010(\"\u0004\b7\u0010*R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u0010 R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001e\"\u0004\b;\u0010 R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b<\u0010(\"\u0004\b=\u0010*R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001a\"\u0004\b?\u0010\u001cR\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001a\"\u0004\bA\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001e\"\u0004\bC\u0010 ¨\u0006D"}, d2 = {"Lcom/xh/module/taskrewardstu/http/response/BarrierResult;", "Ljava/io/Serializable;", "questionType", "", "inputType", "content", "", "realShowContent", "explainContent", "score", "isRight", "", "myAnswer", "url", "pinyinAndWenZi", "", "Lkotlin/Pair;", "costTime", "stuSubsectionIndexList", "", "subsectionIndexList", "rightAnswer", "answerList", "playStatus", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;I)V", "getAnswerList", "()Ljava/util/List;", "setAnswerList", "(Ljava/util/List;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getCostTime", "()I", "setCostTime", "(I)V", "getExplainContent", "setExplainContent", "getInputType", "()Ljava/lang/Integer;", "setInputType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "setRight", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getMyAnswer", "setMyAnswer", "getPinyinAndWenZi", "setPinyinAndWenZi", "getPlayStatus", "setPlayStatus", "getQuestionType", "setQuestionType", "getRealShowContent", "setRealShowContent", "getRightAnswer", "setRightAnswer", "getScore", "setScore", "getStuSubsectionIndexList", "setStuSubsectionIndexList", "getSubsectionIndexList", "setSubsectionIndexList", "getUrl", "setUrl", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BarrierResult implements Serializable {
    private List<String> answerList;
    private String content;
    private int costTime;
    private String explainContent;
    private Integer inputType;
    private Boolean isRight;
    private String myAnswer;
    private List<Pair<String, String>> pinyinAndWenZi;
    private int playStatus;
    private Integer questionType;
    private String realShowContent;
    private String rightAnswer;
    private Integer score;
    private List<Integer> stuSubsectionIndexList;
    private List<Integer> subsectionIndexList;
    private String url;

    public BarrierResult() {
        this(null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, 0, 65535, null);
    }

    public BarrierResult(Integer num, Integer num2, String str, String str2, String str3, Integer num3, Boolean bool, String str4, String str5, List<Pair<String, String>> list, int i, List<Integer> list2, List<Integer> list3, String str6, List<String> list4, int i2) {
        this.questionType = num;
        this.inputType = num2;
        this.content = str;
        this.realShowContent = str2;
        this.explainContent = str3;
        this.score = num3;
        this.isRight = bool;
        this.myAnswer = str4;
        this.url = str5;
        this.pinyinAndWenZi = list;
        this.costTime = i;
        this.stuSubsectionIndexList = list2;
        this.subsectionIndexList = list3;
        this.rightAnswer = str6;
        this.answerList = list4;
        this.playStatus = i2;
    }

    public BarrierResult(Integer num, Integer num2, String str, String str2, String str3, Integer num3, Boolean bool, String str4, String str5, List list, int i, List list2, List list3, String str6, List list4, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? num : num, (i3 & 2) != 0 ? num : num2, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) == 0 ? num3 : 0, (i3 & 64) != 0 ? false : bool, (i3 & 128) != 0 ? "" : str4, (i3 & 256) != 0 ? "" : str5, (i3 & 512) != 0 ? null : list, (i3 & 1024) != 0 ? 0 : i, (i3 & 2048) != 0 ? null : list2, (i3 & 4096) != 0 ? null : list3, (i3 & 8192) == 0 ? str6 : "", (i3 & 16384) != 0 ? null : list4, (i3 & 32768) != 0 ? 0 : i2);
    }

    public final List<String> getAnswerList() {
        return this.answerList;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getCostTime() {
        return this.costTime;
    }

    public final String getExplainContent() {
        return this.explainContent;
    }

    public final Integer getInputType() {
        return this.inputType;
    }

    public final String getMyAnswer() {
        return this.myAnswer;
    }

    public final List<Pair<String, String>> getPinyinAndWenZi() {
        return this.pinyinAndWenZi;
    }

    public final int getPlayStatus() {
        return this.playStatus;
    }

    public final Integer getQuestionType() {
        return this.questionType;
    }

    public final String getRealShowContent() {
        return this.realShowContent;
    }

    public final String getRightAnswer() {
        return this.rightAnswer;
    }

    public final Integer getScore() {
        return this.score;
    }

    public final List<Integer> getStuSubsectionIndexList() {
        return this.stuSubsectionIndexList;
    }

    public final List<Integer> getSubsectionIndexList() {
        return this.subsectionIndexList;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Boolean getIsRight() {
        return this.isRight;
    }

    public final void setAnswerList(List<String> list) {
        this.answerList = list;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setCostTime(int i) {
        this.costTime = i;
    }

    public final void setExplainContent(String str) {
        this.explainContent = str;
    }

    public final void setInputType(Integer num) {
        this.inputType = num;
    }

    public final void setMyAnswer(String str) {
        this.myAnswer = str;
    }

    public final void setPinyinAndWenZi(List<Pair<String, String>> list) {
        this.pinyinAndWenZi = list;
    }

    public final void setPlayStatus(int i) {
        this.playStatus = i;
    }

    public final void setQuestionType(Integer num) {
        this.questionType = num;
    }

    public final void setRealShowContent(String str) {
        this.realShowContent = str;
    }

    public final void setRight(Boolean bool) {
        this.isRight = bool;
    }

    public final void setRightAnswer(String str) {
        this.rightAnswer = str;
    }

    public final void setScore(Integer num) {
        this.score = num;
    }

    public final void setStuSubsectionIndexList(List<Integer> list) {
        this.stuSubsectionIndexList = list;
    }

    public final void setSubsectionIndexList(List<Integer> list) {
        this.subsectionIndexList = list;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
