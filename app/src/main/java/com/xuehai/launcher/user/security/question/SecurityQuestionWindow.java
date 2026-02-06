package com.xuehai.launcher.user.security.question;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.data.util.SecretUtil;
import com.xuehai.launcher.user.R;
import java.util.Collection;
import java.util.List;

public class SecurityQuestionWindow {
    private QuestionAdapter adapter;
    private ChooseCallback chooseCallback;
    private final Context context;
    private PopupWindow.OnDismissListener dismissListener;
    private final RecyclerView listView;
    private final PopupWindow popupWindow;

    public interface ChooseCallback {
        void selectedQuestion(String str);
    }

    static class QuestionAdapter extends BaseRecyclerAdapter<String, QuestionHolder> {
        private ChooseCallback chooseCallback;

        public QuestionAdapter(Context context, Collection<String> collection) {
            super(context, collection);
        }

        @Override
        public QuestionHolder createViewHolder(View view) {
            return new QuestionHolder(view);
        }

        @Override
        public int getViewLayoutId() {
            return R.layout.list_item_question;
        }

        @Override
        public void onBindView(QuestionHolder questionHolder, final String str, int i) {
            questionHolder.itemQuestionContent.setText(SecretUtil.getAOffsetStr(i, ". " + str));
            questionHolder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (QuestionAdapter.this.chooseCallback != null) {
                        QuestionAdapter.this.chooseCallback.selectedQuestion(str);
                    }
                }
            });
        }

        public void setChooseCallback(ChooseCallback chooseCallback) {
            this.chooseCallback = chooseCallback;
        }
    }

    static class QuestionHolder extends RecyclerView.ViewHolder {
        TextView itemQuestionContent;

        public QuestionHolder(View view) {
            super(view);
            this.itemQuestionContent = (TextView) view.findViewById(R.id.item_question_content);
        }
    }

    public SecurityQuestionWindow(Context context) {
        setChooseCallback(this.chooseCallback);
        this.context = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.window_security_question, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.security_question_list);
        this.listView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, DisplayUtil.dp2px(context, 384.0f), true);
        this.popupWindow = popupWindow;
        popupWindow.setBackgroundDrawable(ContextCompat.getDrawable(context, R.drawable.transparent));
        this.popupWindow.setFocusable(false);
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public final void onDismiss() {
                this.f$0.lambda$new$0$SecurityQuestionWindow();
            }
        });
    }

    public void dismiss() {
        if (this.popupWindow.isShowing()) {
            this.popupWindow.dismiss();
        }
    }

    public boolean isShowing() {
        return this.popupWindow.isShowing();
    }

    public void lambda$new$0$SecurityQuestionWindow() {
        PopupWindow.OnDismissListener onDismissListener = this.dismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void setChooseCallback(ChooseCallback chooseCallback) {
        this.chooseCallback = chooseCallback;
    }

    public void setDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.dismissListener = onDismissListener;
    }

    public void show(View view, List<String> list) {
        show(view, list, view.getWidth());
    }

    public void show(View view, List<String> list, int i) {
        QuestionAdapter questionAdapter = this.adapter;
        if (questionAdapter == null) {
            QuestionAdapter questionAdapter2 = new QuestionAdapter(this.context, list);
            this.adapter = questionAdapter2;
            questionAdapter2.setChooseCallback(this.chooseCallback);
            this.listView.setAdapter(this.adapter);
        } else {
            questionAdapter.setDataList(list);
        }
        this.listView.scrollToPosition(0);
        if (this.popupWindow.isShowing()) {
            return;
        }
        this.popupWindow.setWidth(i);
        this.popupWindow.showAsDropDown(view, (view.getWidth() - i) / 2, 0);
    }
}
