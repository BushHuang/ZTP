package com.xh.basicliteracy.ptc;

import com.oneday.text.listener.ITagHandlerConfig;
import com.xh.module.taskrewardstu.widget.ptc.ICustomSubSpanClickListener;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0005H&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J\b\u0010\f\u001a\u00020\rH&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH&¨\u0006\u0011"}, d2 = {"Lcom/xh/basicliteracy/ptc/IQuestionAnswerConfig;", "Lcom/oneday/text/listener/ITagHandlerConfig;", "addSubsectionIndex", "", "index", "", "getEnableClick", "", "getInputMode", "getQuestionAnswer", "", "", "getSubSpanClickListener", "Lcom/xh/module/taskrewardstu/widget/ptc/ICustomSubSpanClickListener;", "getSubsectionIndex", "setSubSanClickListener", "spanListenerCustom", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IQuestionAnswerConfig extends ITagHandlerConfig {
    void addSubsectionIndex(int index);

    boolean mo51getEnableClick();

    int getInputMode();

    List<String> getQuestionAnswer();

    ICustomSubSpanClickListener getSubSpanClickListener();

    List<Integer> getSubsectionIndex();

    void setSubSanClickListener(ICustomSubSpanClickListener spanListenerCustom);
}
