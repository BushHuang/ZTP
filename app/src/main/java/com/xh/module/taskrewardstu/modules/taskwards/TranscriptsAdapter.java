package com.xh.module.taskrewardstu.modules.taskwards;

import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.oneday.text.PowerTextCore;
import com.oneday.text.span.TextSpan;
import com.xh.basicliteracy.ptc.TagConstant;
import com.xh.basicliteracy.ptc.TagHandlerCustomFactory;
import com.xh.basicliteracy.ptc.tag.TagCustomBuilder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.http.response.BarrierResult;
import com.xh.module.taskrewardstu.utils.AudioPlayerAnimHelper;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.module.taskrewardstu.widget.OneChineseResultItemLayout;
import com.xh.module.taskrewardstu.widget.ptc.HandWriteTextInputView;
import com.xh.module.taskrewardstu.widget.ptc.NumberFormatUtil;
import com.xh.module.taskrewardstu.widget.ptc.QuestionType;
import com.xh.module.taskrewardstu.widget.ptc.SectionClickHolder;
import com.xh.module.taskrewardstu.widget.ptc.span.SubSectionSpan;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.xhcore.common.util.DensityUtil;
import com.xuehai.provider.utils.JsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0014J(\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u0012H\u0002J\u0018\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H\u0002J*\u0010\"\u001a\u00020\f2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001d2\u0006\u0010\u0016\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u001bH\u0002J\u001f\u0010%\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010&J\u001a\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\n2\u0006\u0010)\u001a\u00020\u0012H\u0002J\"\u0010*\u001a\u00020\f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010\u001bH\u0002J\"\u0010,\u001a\u00020\f*\u00020-2\u0006\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0012RL\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013¨\u00061"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TranscriptsAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/http/response/BarrierResult;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "click", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "data", "Landroid/widget/ImageView;", "view", "", "getClick", "()Lkotlin/jvm/functions/Function2;", "setClick", "(Lkotlin/jvm/functions/Function2;)V", "result", "", "Ljava/lang/Integer;", "type", "convert", "holder", "item", "getShowContent", "Landroid/text/SpannableStringBuilder;", "realShowContent", "", "subsectionIndexList", "", "color", "hideOrShowChineseDictateLayout", "isShow", "", "setCompletionContent", "answerStringList", "content", "setResult", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "setVoiceStatus", "ivVoice", "playStatus", "showRightAnswer", "answer", "setHtmlFilterAnswer", "Landroid/widget/TextView;", "html", "textColor", "textSize", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TranscriptsAdapter extends BaseQuickAdapter<BarrierResult, BaseViewHolder> {
    private Function2<? super BarrierResult, ? super ImageView, Unit> click;
    private Integer result;
    private Integer type;

    public TranscriptsAdapter() {
        super(R.layout.taskrewardstu_item_barrier_result, null, 2, null);
        this.result = 0;
        this.type = 0;
    }

    private final SpannableStringBuilder getShowContent(String realShowContent, List<Integer> subsectionIndexList, int color) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (realShowContent.length() >= 0) {
            int length = realShowContent.length() - 1;
            if (subsectionIndexList == null || subsectionIndexList.size() < 0) {
                spannableStringBuilder.append((CharSequence) realShowContent);
            } else {
                int length2 = realShowContent.length();
                int i = 0;
                while (i < length2) {
                    char cCharAt = realShowContent.charAt(i);
                    int i2 = i + 1;
                    if (subsectionIndexList.contains(Integer.valueOf(i))) {
                        int length3 = spannableStringBuilder.length();
                        spannableStringBuilder.append(cCharAt);
                        spannableStringBuilder.setSpan(new TextSpan(DensityUtil.sp2px(20.0f), color), length3, spannableStringBuilder.length(), 33);
                        int length4 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "┃");
                        int blue = TagConstant.PenColor.INSTANCE.getBLUE();
                        SectionClickHolder sectionClickHolder = new SectionClickHolder();
                        sectionClickHolder.isCanChange = false;
                        sectionClickHolder.sectionIndex = i;
                        sectionClickHolder.sectionStatus = 1;
                        sectionClickHolder.color = blue;
                        spannableStringBuilder.setSpan(new SubSectionSpan(DensityUtil.sp2px(20.0f), sectionClickHolder, null), length4, spannableStringBuilder.length(), 33);
                    } else {
                        spannableStringBuilder.append(cCharAt);
                        if (i < length) {
                            spannableStringBuilder.append((CharSequence) " ");
                        }
                    }
                    i = i2;
                }
            }
        }
        return spannableStringBuilder;
    }

    private final void hideOrShowChineseDictateLayout(BaseViewHolder holder, boolean isShow) {
        if (!isShow) {
            ((ConstraintLayout) holder.getView(R.id.fl_chinese_dictate)).setVisibility(8);
            ((ImageView) holder.getView(R.id.iv_score2)).setVisibility(8);
            holder.getView(R.id.v_split2).setVisibility(8);
            ((TextView) holder.getView(R.id.tv_explain2)).setVisibility(8);
            Integer num = this.result;
            if (num != null && num.intValue() == 0) {
                ((TextView) holder.getView(R.id.tv_explain)).setVisibility(0);
                return;
            } else {
                ((TextView) holder.getView(R.id.tv_explain)).setVisibility(8);
                return;
            }
        }
        ((HandWriteTextInputView) holder.getView(R.id.tv_content)).setVisibility(8);
        ((TextView) holder.getView(R.id.tv_myanswer)).setVisibility(8);
        ((ImageView) holder.getView(R.id.iv_voice)).setVisibility(8);
        ((TextView) holder.getView(R.id.tv_score)).setVisibility(8);
        ((ImageView) holder.getView(R.id.iv_score)).setVisibility(8);
        holder.getView(R.id.v_split).setVisibility(8);
        ((ConstraintLayout) holder.getView(R.id.fl_chinese_dictate)).setVisibility(0);
        ((ImageView) holder.getView(R.id.iv_score2)).setVisibility(0);
        holder.getView(R.id.v_split2).setVisibility(0);
        ((TextView) holder.getView(R.id.tv_explain)).setVisibility(8);
        Integer num2 = this.result;
        if (num2 != null && num2.intValue() == 0) {
            ((TextView) holder.getView(R.id.tv_explain2)).setVisibility(0);
        } else {
            ((TextView) holder.getView(R.id.tv_explain2)).setVisibility(8);
        }
    }

    private final void setCompletionContent(List<String> answerStringList, BaseViewHolder holder, String content) {
        int color = ContextCompat.getColor(holder.itemView.getContext(), R.color.libcommon_color_60_000000);
        TagCustomBuilder tagCustomBuilder = new TagCustomBuilder(color, color, DensityUtil.sp2px(20.0f), ((HandWriteTextInputView) holder.getView(R.id.tv_content)).getWidth(), new TagHandlerCustomFactory(6));
        if (answerStringList == null) {
            answerStringList = new ArrayList();
        }
        tagCustomBuilder.setAnswerList(answerStringList);
        tagCustomBuilder.setEnableClick(false);
        tagCustomBuilder.addTargetView((TextView) holder.getView(R.id.tv_content));
        PowerTextCore powerTextCore = PowerTextCore.INSTANCE;
        Intrinsics.checkNotNull(content);
        powerTextCore.initBodyElement(content).filter(tagCustomBuilder);
    }

    private final void setVoiceStatus(ImageView ivVoice, int playStatus) {
        Drawable drawable;
        if (playStatus == AudioPlayerAnimHelper.PlayStatus.NORMAL.ordinal()) {
            if (ivVoice != null) {
                ivVoice.setImageResource(R.drawable.taskrewardstu_audio_play_anim);
            }
            drawable = ivVoice != null ? ivVoice.getDrawable() : null;
            if (drawable == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
            }
            ((AnimationDrawable) drawable).selectDrawable(0);
            return;
        }
        if (playStatus == AudioPlayerAnimHelper.PlayStatus.PAUSE.ordinal()) {
            if (ivVoice == null) {
                return;
            }
            ivVoice.setImageResource(R.mipmap.taskrewardstu_ic_32_voice_zan);
        } else if (playStatus == AudioPlayerAnimHelper.PlayStatus.PLAYING.ordinal()) {
            if (ivVoice != null) {
                ivVoice.setImageResource(R.drawable.taskrewardstu_audio_play_anim);
            }
            drawable = ivVoice != null ? ivVoice.getDrawable() : null;
            if (drawable == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
            }
            AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
            animationDrawable.selectDrawable(0);
            animationDrawable.start();
        }
    }

    private final void showRightAnswer(boolean isShow, BaseViewHolder holder, String answer) {
        ((TextView) holder.getView(R.id.tv_right_answer)).setVisibility((!isShow || TextUtils.isEmpty(answer)) ? 8 : 0);
        if (!isShow || TextUtils.isEmpty(answer)) {
            return;
        }
        ((TextView) holder.getView(R.id.tv_right_answer)).setText(Intrinsics.stringPlus("【正确答案】 ", answer));
    }

    @Override
    protected void convert(BaseViewHolder holder, final BarrierResult item) {
        String string;
        String string2;
        String string3;
        Integer inputType;
        String strReplace$default;
        String strReplace$default2;
        Integer inputType2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Integer questionType = item.getQuestionType();
        if ((questionType != null && questionType.intValue() == QuestionType.INSTANCE.getSUBJECT_COMPLETION_OBJ()) && (inputType2 = item.getInputType()) != null && inputType2.intValue() == 0) {
            ((HandWriteTextInputView) holder.getView(R.id.tv_content)).setVisibility(8);
            ((TextView) holder.getView(R.id.tv_myanswer)).setVisibility(0);
            TextView textView = (TextView) holder.getView(R.id.tv_myanswer);
            Integer num = this.type;
            textView.setText((num != null && num.intValue() == 1) ? "朗读" : "背诵");
            ((ImageView) holder.getView(R.id.iv_voice)).setVisibility(0);
            ((TextView) holder.getView(R.id.tv_score)).setVisibility(0);
            ((TextView) holder.getView(R.id.tv_score)).setText(String.valueOf(item.getScore()));
            hideOrShowChineseDictateLayout(holder, false);
            Integer num2 = this.result;
            showRightAnswer(num2 != null && num2.intValue() == 0, holder, "");
        } else {
            Integer questionType2 = item.getQuestionType();
            if ((questionType2 != null && questionType2.intValue() == QuestionType.INSTANCE.getSUBJECT_COMPLETION_OBJ()) && (inputType = item.getInputType()) != null && inputType.intValue() == 2) {
                ((HandWriteTextInputView) holder.getView(R.id.tv_content)).setVisibility(0);
                ((TextView) holder.getView(R.id.tv_myanswer)).setVisibility(0);
                List<String> answerList = item.getAnswerList();
                String content = item.getContent();
                setCompletionContent(answerList, holder, content == null ? null : StringsKt.trim((CharSequence) content).toString());
                String myAnswer = item.getMyAnswer();
                Intrinsics.checkNotNull(myAnswer);
                ((TextView) holder.getView(R.id.tv_myanswer)).setText(Intrinsics.stringPlus("【我的答案】 ", StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(myAnswer, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), "\"", "", false, 4, (Object) null)));
                ((ImageView) holder.getView(R.id.iv_voice)).setVisibility(8);
                ((TextView) holder.getView(R.id.tv_score)).setVisibility(8);
                hideOrShowChineseDictateLayout(holder, false);
                List<String> answerList2 = item.getAnswerList();
                if (answerList2 == null || answerList2.isEmpty()) {
                    showRightAnswer(false, holder, "");
                } else {
                    String strObjToJson = JsonUtil.objToJson(item.getAnswerList());
                    if (strObjToJson != null && (strReplace$default = StringsKt.replace$default(strObjToJson, "[", "", false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "]", "", false, 4, (Object) null)) != null) {
                        strReplace$default = StringsKt.replace$default(strReplace$default2, "\"", "", false, 4, (Object) null);
                    }
                    Integer num3 = this.result;
                    showRightAnswer(num3 != null && num3.intValue() == 0, holder, strReplace$default);
                }
            } else {
                Integer questionType3 = item.getQuestionType();
                if (!(questionType3 != null && questionType3.intValue() == QuestionType.INSTANCE.getTEXT_DICTATION())) {
                    Integer questionType4 = item.getQuestionType();
                    if (questionType4 != null && questionType4.intValue() == QuestionType.INSTANCE.getTEXT_CHOICE()) {
                        hideOrShowChineseDictateLayout(holder, true);
                        ((TextView) holder.getView(R.id.tv_score2)).setText(item.getMyAnswer());
                        ((LinearLayout) holder.getView(R.id.ll_chinese_dictate)).removeAllViews();
                        List<Pair<String, String>> pinyinAndWenZi = item.getPinyinAndWenZi();
                        if (pinyinAndWenZi != null) {
                            Iterator<T> it = pinyinAndWenZi.iterator();
                            while (it.hasNext()) {
                                Pair pair = (Pair) it.next();
                                OneChineseResultItemLayout oneChineseResultItemLayout = new OneChineseResultItemLayout(getContext());
                                oneChineseResultItemLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                                oneChineseResultItemLayout.setContentText((String) pair.getFirst(), (String) pair.getSecond());
                                ((LinearLayout) holder.getView(R.id.ll_chinese_dictate)).addView(oneChineseResultItemLayout);
                                View view = new View(getContext());
                                view.setLayoutParams(new LinearLayout.LayoutParams(holder.itemView.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_4), -2));
                                ((LinearLayout) holder.getView(R.id.ll_chinese_dictate)).addView(view);
                            }
                        }
                        String url = item.getUrl();
                        if (url == null || url.length() == 0) {
                            ViewExtendKt.gone(holder.getView(R.id.iv_voice2));
                        } else {
                            ViewExtendKt.visible(holder.getView(R.id.iv_voice2));
                        }
                        showRightAnswer(false, holder, "");
                    } else {
                        Integer questionType5 = item.getQuestionType();
                        if (questionType5 != null && questionType5.intValue() == QuestionType.INSTANCE.getSUBJECT_SUBSECTION()) {
                            ((HandWriteTextInputView) holder.getView(R.id.tv_content)).setVisibility(0);
                            ((TextView) holder.getView(R.id.tv_myanswer)).setVisibility(0);
                            String realShowContent = item.getRealShowContent();
                            if (realShowContent == null || (string = StringsKt.trim((CharSequence) realShowContent).toString()) == null) {
                                string = "";
                            }
                            SpannableStringBuilder showContent = getShowContent(string, item.getSubsectionIndexList(), ContextCompat.getColor(holder.itemView.getContext(), R.color.libcommon_color_60_000000));
                            HandWriteTextInputView handWriteTextInputView = (HandWriteTextInputView) holder.getView(R.id.tv_content);
                            Integer num4 = this.result;
                            if (num4 != null && num4.intValue() == 0) {
                                string2 = showContent;
                            } else {
                                String realShowContent2 = item.getRealShowContent();
                                string2 = realShowContent2 != null ? StringsKt.trim((CharSequence) realShowContent2).toString() : null;
                            }
                            handWriteTextInputView.setText(string2);
                            String realShowContent3 = item.getRealShowContent();
                            if (realShowContent3 == null || (string3 = StringsKt.trim((CharSequence) realShowContent3).toString()) == null) {
                                string3 = "";
                            }
                            ((TextView) holder.getView(R.id.tv_myanswer)).setText(getShowContent(string3, item.getStuSubsectionIndexList(), ContextCompat.getColor(holder.itemView.getContext(), R.color.libcommon_color_80_000000)).insert(0, "【我的答案】 "));
                            ((ImageView) holder.getView(R.id.iv_voice)).setVisibility(8);
                            ((TextView) holder.getView(R.id.tv_score)).setVisibility(8);
                            hideOrShowChineseDictateLayout(holder, false);
                            showRightAnswer(false, holder, "");
                        } else {
                            ((HandWriteTextInputView) holder.getView(R.id.tv_content)).setVisibility(0);
                            ((TextView) holder.getView(R.id.tv_myanswer)).setVisibility(0);
                            HandWriteTextInputView handWriteTextInputView2 = (HandWriteTextInputView) holder.getView(R.id.tv_content);
                            String realShowContent4 = item.getRealShowContent();
                            handWriteTextInputView2.setText(realShowContent4 == null ? null : StringsKt.trim((CharSequence) realShowContent4).toString());
                            ((TextView) holder.getView(R.id.tv_myanswer)).setText(Intrinsics.stringPlus("【我的答案】 ", item.getMyAnswer()));
                            ((ImageView) holder.getView(R.id.iv_voice)).setVisibility(8);
                            ((TextView) holder.getView(R.id.tv_score)).setVisibility(8);
                            hideOrShowChineseDictateLayout(holder, false);
                            Integer num5 = this.result;
                            boolean z = num5 != null && num5.intValue() == 0;
                            String rightAnswer = item.getRightAnswer();
                            showRightAnswer(z, holder, rightAnswer != null ? StringsKt.trim((CharSequence) rightAnswer).toString() : null);
                        }
                    }
                }
            }
        }
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) holder.getView(R.id.tv_index);
        StringBuilder sb = new StringBuilder();
        sb.append((char) 31532);
        sb.append((Object) NumberFormatUtil.formatInteger(holder.getLayoutPosition() + 1));
        sb.append((char) 20851);
        fontAdjustTextView.setText(sb.toString());
        TextView textView2 = (TextView) holder.getView(R.id.tv_explain);
        String explainContent = item.getExplainContent();
        if (explainContent == null) {
            explainContent = "";
        }
        textView2.setText(Html.fromHtml(explainContent));
        TextView textView3 = (TextView) holder.getView(R.id.tv_explain2);
        String explainContent2 = item.getExplainContent();
        textView3.setText(Html.fromHtml(explainContent2 != null ? explainContent2 : ""));
        String explainContent3 = item.getExplainContent();
        if (explainContent3 == null || explainContent3.length() == 0) {
            ((TextView) holder.getView(R.id.tv_explain)).setVisibility(8);
            ((TextView) holder.getView(R.id.tv_explain2)).setVisibility(8);
        }
        Integer questionType6 = item.getQuestionType();
        if (!(questionType6 != null && questionType6.intValue() == QuestionType.INSTANCE.getTEXT_DICTATION())) {
            Integer questionType7 = item.getQuestionType();
            if (questionType7 != null && questionType7.intValue() == QuestionType.INSTANCE.getTEXT_CHOICE()) {
                ((ImageView) holder.getView(R.id.iv_score2)).setImageResource(Intrinsics.areEqual((Object) item.getIsRight(), (Object) true) ? R.mipmap.taskrewardstu_ic_24_dui : R.mipmap.taskrewardstu_ic_24_cuo);
                holder.getView(R.id.v_split2).setVisibility(holder.getLayoutPosition() == getData().size() - 1 ? 4 : 0);
            } else {
                ((ImageView) holder.getView(R.id.iv_score)).setImageResource(Intrinsics.areEqual((Object) item.getIsRight(), (Object) true) ? R.mipmap.taskrewardstu_ic_24_dui : R.mipmap.taskrewardstu_ic_24_cuo);
                holder.getView(R.id.v_split).setVisibility(holder.getLayoutPosition() == getData().size() - 1 ? 4 : 0);
            }
        }
        setVoiceStatus((ImageView) holder.getView(R.id.iv_voice), item.getPlayStatus());
        setVoiceStatus((ImageView) holder.getView(R.id.iv_voice2), item.getPlayStatus());
        ViewExtendKt.shakeClickNoMsg(holder.getView(R.id.iv_voice), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                Function2<BarrierResult, ImageView, Unit> click = TranscriptsAdapter.this.getClick();
                if (click == null) {
                    return;
                }
                click.invoke(item, (ImageView) view2);
            }
        });
        ViewExtendKt.shakeClickNoMsg(holder.getView(R.id.iv_voice2), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                Function2<BarrierResult, ImageView, Unit> click = TranscriptsAdapter.this.getClick();
                if (click == null) {
                    return;
                }
                click.invoke(item, (ImageView) view2);
            }
        });
    }

    public final Function2<BarrierResult, ImageView, Unit> getClick() {
        return this.click;
    }

    public final void setClick(Function2<? super BarrierResult, ? super ImageView, Unit> function2) {
        this.click = function2;
    }

    public final void setHtmlFilterAnswer(TextView textView, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str, "html");
        TagCustomBuilder tagCustomBuilder = new TagCustomBuilder(i, i, DensityUtil.sp2px(i2), textView.getWidth(), new TagHandlerCustomFactory(3));
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(typeface, "DEFAULT");
        tagCustomBuilder.typeFace(typeface);
        tagCustomBuilder.density(DensityUtil.getDensityScale());
        tagCustomBuilder.addTargetView(textView);
        PowerTextCore.INSTANCE.initBodyElement(str).filter(tagCustomBuilder);
    }

    public final void setResult(Integer result, Integer type) {
        this.result = result;
        this.type = type;
    }
}
