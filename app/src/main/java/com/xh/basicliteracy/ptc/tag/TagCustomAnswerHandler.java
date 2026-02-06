package com.xh.basicliteracy.ptc.tag;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.DynamicLayout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import com.oneday.text.span.AlignCenterImageSpan;
import com.oneday.text.tag.TagHandler;
import com.xh.basicliteracy.ptc.IQuestionAnswerConfig;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.widget.ptc.BitmapUtils;
import com.xh.module.taskrewardstu.widget.ptc.span.MyTextInputSpan;
import com.xh.xhcore.common.util.DensityUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeFilter;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'H\u0016J\n\u0010(\u001a\u0004\u0018\u00010)H\u0003J\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0018J\b\u0010+\u001a\u00020,H\u0017J\u001a\u0010-\u001a\u0004\u0018\u00010\b2\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\bH\u0002J\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u0012\u00101\u001a\u0004\u0018\u00010\b2\u0006\u0010.\u001a\u00020\bH\u0003J\u0012\u00102\u001a\u0004\u0018\u00010\b2\u0006\u0010.\u001a\u00020\bH\u0003J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\bH\u0002J\u0018\u00106\u001a\u00020$2\u0006\u00107\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0018\u00108\u001a\u00020$2\u0006\u00107\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0006R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0006¨\u00069"}, d2 = {"Lcom/xh/basicliteracy/ptc/tag/TagCustomAnswerHandler;", "Config", "Lcom/xh/basicliteracy/ptc/IQuestionAnswerConfig;", "Lcom/oneday/text/tag/TagHandler;", "type", "", "(I)V", "SPACE", "", "getSPACE", "()Ljava/lang/String;", "TAG", "getTAG", "currentText", "Landroid/text/SpannableStringBuilder;", "getCurrentText", "()Landroid/text/SpannableStringBuilder;", "setCurrentText", "(Landroid/text/SpannableStringBuilder;)V", "index", "getIndex", "()I", "setIndex", "listSpan", "", "Lcom/xh/module/taskrewardstu/widget/ptc/span/MyTextInputSpan;", "getListSpan", "()Ljava/util/List;", "setListSpan", "(Ljava/util/List;)V", "textList", "getTextList", "setTextList", "getType", "setType", "end", "", "text", "node", "Lorg/jsoup/nodes/Node;", "getAdaptationPaint", "Landroid/graphics/Paint;", "getContentPinyinList", "getFilterResult", "Lorg/jsoup/select/NodeFilter$FilterResult;", "getJsonValue", "spellJson", "tag", "getSpanList", "getSub", "getSup", "getWidthByContent", "", "content", "handleSquareIndexSpan", "builder", "start", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class TagCustomAnswerHandler<Config extends IQuestionAnswerConfig> extends TagHandler<Config> {
    private final String SPACE;
    private final String TAG;
    private SpannableStringBuilder currentText;
    private int index;
    private List<MyTextInputSpan> listSpan;
    private List<String> textList;
    private int type;

    public TagCustomAnswerHandler(int i) {
        super("answer");
        this.type = i;
        this.TAG = "TagCustomAnswer";
        this.textList = new ArrayList();
        this.listSpan = new ArrayList();
        this.SPACE = " ";
    }

    private final Paint getAdaptationPaint() {
        TextPaint textPaint = new TextPaint(1);
        float fSp2px = DensityUtil.sp2px(32.0f);
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(typeface, "DEFAULT");
        if (!(textPaint.getTextSize() == fSp2px)) {
            textPaint.setTextSize(fSp2px);
        }
        if (textPaint.getTypeface() != typeface) {
            textPaint.setTypeface(typeface);
        }
        return textPaint;
    }

    private final String getJsonValue(String spellJson, String tag) {
        try {
            return new JSONObject(spellJson).optString(tag);
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    private final String getSub(String spellJson) {
        return getJsonValue(spellJson, "sub");
    }

    private final String getSup(String spellJson) {
        return getJsonValue(spellJson, "sup");
    }

    private final float getWidthByContent(String content) {
        String str = content;
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        Paint adaptationPaint = getAdaptationPaint();
        if (adaptationPaint instanceof TextPaint) {
            return DynamicLayout.getDesiredWidth(str, (TextPaint) adaptationPaint);
        }
        Intrinsics.checkNotNull(adaptationPaint);
        return adaptationPaint.measureText(content, 0, content.length());
    }

    private final void handleSquareIndexSpan(SpannableStringBuilder builder, int index) {
        String strValueOf = String.valueOf(index + 1);
        getImgScale();
        handleAlignCenterImageSpan(builder, new AlignCenterImageSpan(BitmapUtils.createSquareIndexDrawable(R.mipmap.taskrewardstu_ic_yuan, Color.parseColor("#EC742E"), strValueOf, 1.0f, 1.0f), strValueOf));
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(node, "node");
        if (this.type == 2) {
            SpannableStringBuilder spannableStringBuilder = this.currentText;
            Intrinsics.checkNotNull(spannableStringBuilder);
            CharSequence charSequenceSubSequence = text.subSequence(spannableStringBuilder.length(), text.length());
            Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence, "text.subSequence(current…xt!!.length, text.length)");
            Log.d(this.TAG, Intrinsics.stringPlus("end: ", charSequenceSubSequence));
            String sup = getSup(charSequenceSubSequence.toString());
            if (sup != null) {
                List<String> textList = getTextList();
                Intrinsics.checkNotNull(textList);
                textList.add(sup);
            }
        }
        this.index++;
    }

    public final List<String> getContentPinyinList() {
        return this.textList;
    }

    public final SpannableStringBuilder getCurrentText() {
        return this.currentText;
    }

    @Override
    public NodeFilter.FilterResult getFilterResult() {
        int i = this.type;
        return i == 3 ? NodeFilter.FilterResult.SKIP_CHILDREN : (i == 1 || i == 6 || i == 7) ? NodeFilter.FilterResult.SKIP_CHILDREN : NodeFilter.FilterResult.CONTINUE;
    }

    public final int getIndex() {
        return this.index;
    }

    public final List<MyTextInputSpan> getListSpan() {
        return this.listSpan;
    }

    public final String getSPACE() {
        return this.SPACE;
    }

    public final List<MyTextInputSpan> getSpanList() {
        return this.listSpan;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final List<String> getTextList() {
        return this.textList;
    }

    public final int getType() {
        return this.type;
    }

    public final void setCurrentText(SpannableStringBuilder spannableStringBuilder) {
        this.currentText = spannableStringBuilder;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setListSpan(List<MyTextInputSpan> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.listSpan = list;
    }

    public final void setTextList(List<String> list) {
        this.textList = list;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @Override
    public void start(SpannableStringBuilder builder, Node node) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(node, "node");
        int i = this.type;
        if (i != 1 && i != 6) {
            if (i != 2) {
                if (i == 7) {
                    getMConfig().addSubsectionIndex(builder.length() - 1);
                    return;
                }
                return;
            }
            SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(builder.toString());
            this.currentText = spannableStringBuilderValueOf;
            Log.d(this.TAG, Intrinsics.stringPlus("start: 文本： ", spannableStringBuilderValueOf));
            if (TextUtils.isEmpty(this.currentText)) {
                List<String> list = this.textList;
                Intrinsics.checkNotNull(list);
                list.clear();
                return;
            }
            return;
        }
        if (getMConfig().mo51getEnableClick()) {
            handleSquareIndexSpan(builder, this.index);
            builder.append(this.SPACE);
        }
        String str = getMConfig().getQuestionAnswer().get(this.index);
        float widthByContent = getWidthByContent(str) + DensityUtil.dp2px(36.0f);
        String str2 = str;
        int length = str2.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i2 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        int length2 = str2.subSequence(i2, length + 1).toString().length() + 8;
        int length3 = builder.length();
        builder.append("￼");
        MyTextInputSpan myTextInputSpan = new MyTextInputSpan(Color.parseColor("#99000000"), Color.parseColor("#99000000"), widthByContent);
        myTextInputSpan.setCanClick(getMConfig().mo51getEnableClick());
        myTextInputSpan.setInputMode(getMConfig().getInputMode());
        myTextInputSpan.setIndex(this.index);
        myTextInputSpan.setLimitLength(length2);
        myTextInputSpan.setContentType(2);
        myTextInputSpan.setKeyboardType(2);
        builder.setSpan(myTextInputSpan, length3, builder.length(), 33);
        this.listSpan.add(myTextInputSpan);
    }
}
