package com.xh.basicliteracy.ptc.tag;

import com.oneday.text.core.AbsTagHandlerFactory;
import com.oneday.text.core.TagBuilder;
import com.oneday.text.listener.ITagHandlerConfig;
import com.xh.basicliteracy.ptc.IQuestionAnswerConfig;
import com.xh.module.taskrewardstu.widget.ptc.ICustomSubSpanClickListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020'0!H\u0016J\b\u0010.\u001a\u00020\u000eH\u0016J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040!H\u0016J\u0014\u00100\u001a\u00020+2\f\u00101\u001a\b\u0012\u0004\u0012\u00020'0!J\u0010\u0010\u0017\u001a\u00020+2\b\b\u0002\u00102\u001a\u00020\u0014J\u0010\u0010\u001d\u001a\u00020+2\b\b\u0002\u0010\u001a\u001a\u00020\u0004J\u0010\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020\u000eH\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%¨\u00065"}, d2 = {"Lcom/xh/basicliteracy/ptc/tag/TagCustomBuilder;", "Lcom/oneday/text/core/TagBuilder;", "Lcom/xh/basicliteracy/ptc/IQuestionAnswerConfig;", "formulaColor", "", "textColor", "textSize", "", "maxShownWidth", "tagHandlerFactory", "Lcom/oneday/text/core/AbsTagHandlerFactory;", "Lcom/oneday/text/listener/ITagHandlerConfig;", "(IIFFLcom/oneday/text/core/AbsTagHandlerFactory;)V", "customSubSpanClickListener", "Lcom/xh/module/taskrewardstu/widget/ptc/ICustomSubSpanClickListener;", "getCustomSubSpanClickListener", "()Lcom/xh/module/taskrewardstu/widget/ptc/ICustomSubSpanClickListener;", "setCustomSubSpanClickListener", "(Lcom/xh/module/taskrewardstu/widget/ptc/ICustomSubSpanClickListener;)V", "enableClick", "", "getEnableClick", "()Ljava/lang/Boolean;", "setEnableClick", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "inputMode", "getInputMode", "()Ljava/lang/Integer;", "setInputMode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "subsectionIndexList", "", "getSubsectionIndexList", "()Ljava/util/List;", "setSubsectionIndexList", "(Ljava/util/List;)V", "textList", "", "getTextList", "setTextList", "addSubsectionIndex", "", "index", "getQuestionAnswer", "getSubSpanClickListener", "getSubsectionIndex", "setAnswerList", "answerList", "enable", "setSubSanClickListener", "spanListenerCustom", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class TagCustomBuilder extends TagBuilder implements IQuestionAnswerConfig {
    private ICustomSubSpanClickListener customSubSpanClickListener;
    private Boolean enableClick;
    private Integer inputMode;
    private List<Integer> subsectionIndexList;
    private List<String> textList;

    public TagCustomBuilder(int i, int i2, float f, float f2, AbsTagHandlerFactory<? extends ITagHandlerConfig> absTagHandlerFactory) {
        super(i, i2, f, f2, absTagHandlerFactory);
        Intrinsics.checkNotNullParameter(absTagHandlerFactory, "tagHandlerFactory");
        this.enableClick = false;
        this.inputMode = 0;
    }

    public static void setEnableClick$default(TagCustomBuilder tagCustomBuilder, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setEnableClick");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        tagCustomBuilder.setEnableClick(z);
    }

    public static void setInputMode$default(TagCustomBuilder tagCustomBuilder, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setInputMode");
        }
        if ((i2 & 1) != 0) {
            i = 0;
        }
        tagCustomBuilder.setInputMode(i);
    }

    @Override
    public void addSubsectionIndex(int index) {
        if (this.subsectionIndexList == null) {
            this.subsectionIndexList = new ArrayList();
        }
        List<Integer> list = this.subsectionIndexList;
        Intrinsics.checkNotNull(list);
        list.add(Integer.valueOf(index));
    }

    public final ICustomSubSpanClickListener getCustomSubSpanClickListener() {
        return this.customSubSpanClickListener;
    }

    public final Boolean getEnableClick() {
        return this.enableClick;
    }

    @Override
    public boolean mo51getEnableClick() {
        Boolean bool = this.enableClick;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    @Override
    public int getInputMode() {
        Integer num = this.inputMode;
        Intrinsics.checkNotNull(num);
        return num.intValue();
    }

    public final Integer getInputMode() {
        return this.inputMode;
    }

    @Override
    public List<String> getQuestionAnswer() {
        List<String> list = this.textList;
        Intrinsics.checkNotNull(list);
        return list;
    }

    @Override
    public ICustomSubSpanClickListener getSubSpanClickListener() {
        ICustomSubSpanClickListener iCustomSubSpanClickListener = this.customSubSpanClickListener;
        Intrinsics.checkNotNull(iCustomSubSpanClickListener);
        return iCustomSubSpanClickListener;
    }

    @Override
    public List<Integer> getSubsectionIndex() {
        List<Integer> list = this.subsectionIndexList;
        Intrinsics.checkNotNull(list);
        return list;
    }

    public final List<Integer> getSubsectionIndexList() {
        return this.subsectionIndexList;
    }

    public final List<String> getTextList() {
        return this.textList;
    }

    public final void setAnswerList(List<String> answerList) {
        Intrinsics.checkNotNullParameter(answerList, "answerList");
        this.textList = answerList;
    }

    public final void setCustomSubSpanClickListener(ICustomSubSpanClickListener iCustomSubSpanClickListener) {
        this.customSubSpanClickListener = iCustomSubSpanClickListener;
    }

    public final void setEnableClick(Boolean bool) {
        this.enableClick = bool;
    }

    public final void setEnableClick(boolean enable) {
        this.enableClick = Boolean.valueOf(enable);
    }

    public final void setInputMode(int inputMode) {
        this.inputMode = Integer.valueOf(inputMode);
    }

    public final void setInputMode(Integer num) {
        this.inputMode = num;
    }

    @Override
    public void setSubSanClickListener(ICustomSubSpanClickListener spanListenerCustom) {
        Intrinsics.checkNotNullParameter(spanListenerCustom, "spanListenerCustom");
        this.customSubSpanClickListener = spanListenerCustom;
    }

    public final void setSubsectionIndexList(List<Integer> list) {
        this.subsectionIndexList = list;
    }

    public final void setTextList(List<String> list) {
        this.textList = list;
    }
}
