package com.xh.basicliteracy.ptc.tag;

import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.oneday.text.span.TextSpan;
import com.xh.basicliteracy.ptc.IQuestionAnswerConfig;
import com.xh.basicliteracy.ptc.TagConstant;
import com.xh.module.taskrewardstu.widget.ptc.SectionClickHolder;
import com.xh.module.taskrewardstu.widget.ptc.span.SubSectionSpan;
import com.xh.module.taskrewardstu.widget.ptc.tag.CustomTagHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeFilter;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\bR$\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0006¨\u0006\u001b"}, d2 = {"Lcom/xh/basicliteracy/ptc/tag/TagCustomBody;", "Config", "Lcom/xh/basicliteracy/ptc/IQuestionAnswerConfig;", "Lcom/xh/module/taskrewardstu/widget/ptc/tag/CustomTagHandler;", "type", "", "(I)V", "listSpan", "", "Lcom/xh/module/taskrewardstu/widget/ptc/span/SubSectionSpan;", "getListSpan", "()Ljava/util/List;", "setListSpan", "(Ljava/util/List;)V", "getType", "()I", "setType", "end", "", "text", "Landroid/text/SpannableStringBuilder;", "node", "Lorg/jsoup/nodes/Node;", "formatSubSection", "getFilterResult", "Lorg/jsoup/select/NodeFilter$FilterResult;", "getSpanList", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TagCustomBody<Config extends IQuestionAnswerConfig> extends CustomTagHandler<Config> {
    private List<SubSectionSpan<?>> listSpan;
    private int type;

    public TagCustomBody(int i) {
        super("body");
        this.type = i;
        this.listSpan = new ArrayList();
    }

    private final void formatSubSection(SpannableStringBuilder text) {
        String string = text.toString();
        Intrinsics.checkNotNullExpressionValue(string, "text.toString()");
        text.clear();
        int gray = TagConstant.PenColor.INSTANCE.getGRAY();
        int length = string.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = string.charAt(i);
            int length2 = text.length();
            text.append(cCharAt);
            text.setSpan(new TextSpan(getTextSize(), getTextColor()), length2, text.length(), 33);
            int length3 = text.length();
            text.append(" ┃ ");
            SectionClickHolder sectionClickHolder = new SectionClickHolder();
            sectionClickHolder.isCanChange = getMConfig().mo51getEnableClick();
            sectionClickHolder.sectionIndex = i;
            sectionClickHolder.sectionStatus = 0;
            sectionClickHolder.color = gray;
            SubSectionSpan<?> subSectionSpan = new SubSectionSpan<>(getTextSize(), sectionClickHolder, this);
            this.listSpan.add(subSectionSpan);
            text.setSpan(subSectionSpan, length3, text.length(), 33);
            i = i2;
        }
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(node, "node");
        if (this.type == 7) {
            formatSubSection(text);
        }
        TextView targetView = getTargetView();
        if (targetView == null) {
            return;
        }
        targetView.setTextSize(0, getTextSize());
        targetView.setTypeface(getTypeFace());
        targetView.setText(text);
    }

    @Override
    public NodeFilter.FilterResult getFilterResult() {
        return NodeFilter.FilterResult.CONTINUE;
    }

    public final List<SubSectionSpan<?>> getListSpan() {
        return this.listSpan;
    }

    public final List<SubSectionSpan<?>> getSpanList() {
        return this.listSpan;
    }

    public final int getType() {
        return this.type;
    }

    public final void setListSpan(List<SubSectionSpan<?>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.listSpan = list;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
