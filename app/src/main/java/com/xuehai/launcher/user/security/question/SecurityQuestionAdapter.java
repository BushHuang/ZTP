package com.xuehai.launcher.user.security.question;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.data.util.TextWatchAdapter;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.security.question.SecurityQuestionWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001fB%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007H\u0002J\b\u0010\u0017\u001a\u00020\u000fH\u0016J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u000fH\u0016J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u000fH\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/user/security/question/SecurityQuestionAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/user/security/question/SecurityQuestion;", "Lcom/xuehai/launcher/user/security/question/SecurityQuestionAdapter$SecurityQuestionHolder;", "context", "Landroid/content/Context;", "list", "", "viewModel", "Lcom/xuehai/launcher/user/security/question/SecurityQuestionViewModel;", "(Landroid/content/Context;Ljava/util/List;Lcom/xuehai/launcher/user/security/question/SecurityQuestionViewModel;)V", "clickedView", "Landroid/widget/TextView;", "textWatchers", "Ljava/util/HashMap;", "", "Landroid/text/TextWatcher;", "Lkotlin/collections/HashMap;", "createViewHolder", "convertView", "Landroid/view/View;", "getQuestion", "", "getViewLayoutId", "onBindView", "", "holder", "value", "position", "updateArrow", "resId", "SecurityQuestionHolder", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SecurityQuestionAdapter extends BaseRecyclerAdapter<SecurityQuestion, SecurityQuestionHolder> {
    private TextView clickedView;
    private final HashMap<Integer, TextWatcher> textWatchers;
    private final SecurityQuestionViewModel viewModel;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/user/security/question/SecurityQuestionAdapter$SecurityQuestionHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "securityAnswerContentEt", "Landroid/widget/EditText;", "kotlin.jvm.PlatformType", "getSecurityAnswerContentEt", "()Landroid/widget/EditText;", "securityQuestionContentTv", "Landroid/widget/TextView;", "getSecurityQuestionContentTv", "()Landroid/widget/TextView;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SecurityQuestionHolder extends RecyclerView.ViewHolder {
        private final EditText securityAnswerContentEt;
        private final TextView securityQuestionContentTv;

        public SecurityQuestionHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.securityQuestionContentTv = (TextView) view.findViewById(R.id.securityQuestionContentTv);
            this.securityAnswerContentEt = (EditText) view.findViewById(R.id.securityAnswerContentEt);
        }

        public final EditText getSecurityAnswerContentEt() {
            return this.securityAnswerContentEt;
        }

        public final TextView getSecurityQuestionContentTv() {
            return this.securityQuestionContentTv;
        }
    }

    public SecurityQuestionAdapter(Context context, List<SecurityQuestion> list, SecurityQuestionViewModel securityQuestionViewModel) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(securityQuestionViewModel, "viewModel");
        this.viewModel = securityQuestionViewModel;
        this.textWatchers = new HashMap<>();
    }

    private final List<String> getQuestion() throws Resources.NotFoundException {
        ArrayList<String> questions = this.viewModel.getQuestions();
        Iterator<T> it = getDataList().iterator();
        while (it.hasNext()) {
            String question = ((SecurityQuestion) it.next()).getQuestion();
            if (question == null) {
                question = "";
            }
            questions.remove(question);
        }
        return questions;
    }

    private static final void m1431onBindView$lambda6(final SecurityQuestionAdapter securityQuestionAdapter, final SecurityQuestionHolder securityQuestionHolder, final SecurityQuestion securityQuestion, View view) {
        Intrinsics.checkNotNullParameter(securityQuestionAdapter, "this$0");
        Intrinsics.checkNotNullParameter(securityQuestionHolder, "$holder");
        Intrinsics.checkNotNullParameter(securityQuestion, "$value");
        if (Intrinsics.areEqual(securityQuestionAdapter.clickedView, view)) {
            securityQuestionAdapter.clickedView = null;
            return;
        }
        final SecurityQuestionWindow securityQuestionWindow = new SecurityQuestionWindow(securityQuestionAdapter.getContext());
        securityQuestionAdapter.updateArrow(R.mipmap.unfold_small_btn);
        securityQuestionAdapter.clickedView = securityQuestionHolder.getSecurityQuestionContentTv();
        securityQuestionAdapter.updateArrow(R.mipmap.fold_small_btn);
        securityQuestionWindow.setChooseCallback(new SecurityQuestionWindow.ChooseCallback() {
            @Override
            public final void selectedQuestion(String str) {
                SecurityQuestionAdapter.m1432onBindView$lambda6$lambda5$lambda1(securityQuestion, securityQuestionHolder, securityQuestionWindow, str);
            }
        });
        securityQuestionWindow.setDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public final void onDismiss() {
                SecurityQuestionAdapter.m1433onBindView$lambda6$lambda5$lambda4(this.f$0, securityQuestionHolder);
            }
        });
        securityQuestionWindow.show(view, securityQuestionAdapter.getQuestion(), securityQuestionHolder.itemView.getWidth());
    }

    private static final void m1432onBindView$lambda6$lambda5$lambda1(SecurityQuestion securityQuestion, SecurityQuestionHolder securityQuestionHolder, SecurityQuestionWindow securityQuestionWindow, String str) {
        Intrinsics.checkNotNullParameter(securityQuestion, "$value");
        Intrinsics.checkNotNullParameter(securityQuestionHolder, "$holder");
        Intrinsics.checkNotNullParameter(securityQuestionWindow, "$window");
        securityQuestion.setQuestion(str);
        securityQuestionHolder.getSecurityQuestionContentTv().setText(securityQuestion.getQuestion());
        securityQuestionWindow.dismiss();
    }

    private static final void m1433onBindView$lambda6$lambda5$lambda4(final SecurityQuestionAdapter securityQuestionAdapter, final SecurityQuestionHolder securityQuestionHolder) {
        Intrinsics.checkNotNullParameter(securityQuestionAdapter, "this$0");
        Intrinsics.checkNotNullParameter(securityQuestionHolder, "$holder");
        securityQuestionAdapter.updateArrow(R.mipmap.unfold_small_btn);
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m1512constructorimpl(Boolean.valueOf(new Handler().postDelayed(new Runnable() {
                @Override
                public final void run() {
                    SecurityQuestionAdapter.m1434onBindView$lambda6$lambda5$lambda4$lambda3$lambda2(securityQuestionHolder, securityQuestionAdapter);
                }
            }, 200L)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    private static final void m1434onBindView$lambda6$lambda5$lambda4$lambda3$lambda2(SecurityQuestionHolder securityQuestionHolder, SecurityQuestionAdapter securityQuestionAdapter) {
        Intrinsics.checkNotNullParameter(securityQuestionHolder, "$holder");
        Intrinsics.checkNotNullParameter(securityQuestionAdapter, "this$0");
        securityQuestionHolder.getSecurityAnswerContentEt().requestFocus();
        securityQuestionAdapter.clickedView = null;
    }

    private final void updateArrow(int resId) {
        TextView textView = this.clickedView;
        if (textView != null) {
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, resId, 0);
        }
    }

    @Override
    public SecurityQuestionHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        SecurityQuestionHolder securityQuestionHolder = new SecurityQuestionHolder(convertView);
        securityQuestionHolder.setIsRecyclable(false);
        return securityQuestionHolder;
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.security_question_item;
    }

    @Override
    public void onBindView(final SecurityQuestionHolder holder, final SecurityQuestion value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        TextView securityQuestionContentTv = holder.getSecurityQuestionContentTv();
        StringBuilder sb = new StringBuilder();
        sb.append("问题");
        int i = position + 1;
        sb.append(i);
        securityQuestionContentTv.setHint(sb.toString());
        holder.getSecurityQuestionContentTv().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SecurityQuestionAdapter.m1431onBindView$lambda6(this.f$0, holder, value, view);
            }
        });
        holder.getSecurityAnswerContentEt().setHint("答案" + i);
        holder.getSecurityAnswerContentEt().setText(value.getAnswer());
        TextWatchAdapter textWatchAdapter = this.textWatchers.get(Integer.valueOf(position));
        if (textWatchAdapter == null) {
            textWatchAdapter = new TextWatchAdapter() {
                @Override
                public void afterTextChanged(Editable s) {
                    value.setAnswer(s != null ? s.toString() : null);
                }
            };
            this.textWatchers.put(Integer.valueOf(position), textWatchAdapter);
        }
        holder.getSecurityAnswerContentEt().removeTextChangedListener(textWatchAdapter);
        holder.getSecurityAnswerContentEt().addTextChangedListener(textWatchAdapter);
    }
}
