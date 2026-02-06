package com.xh.module.taskrewardstu.base.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.view.base.dialog.BaseDialogFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/xh/module/taskrewardstu/base/dialog/LoaderDialogFragment;", "Lcom/xh/view/base/dialog/BaseDialogFragment;", "()V", "getViewLayoutId", "", "init", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoaderDialogFragment extends BaseDialogFragment {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/xh/module/taskrewardstu/base/dialog/LoaderDialogFragment$Companion;", "", "()V", "newInstance", "Lcom/xh/module/taskrewardstu/base/dialog/LoaderDialogFragment;", "msg", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static LoaderDialogFragment newInstance$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.newInstance(str);
        }

        public final LoaderDialogFragment newInstance() {
            return newInstance$default(this, null, 1, null);
        }

        public final LoaderDialogFragment newInstance(String msg) {
            Bundle bundle = new Bundle();
            bundle.putString("msg", msg);
            LoaderDialogFragment loaderDialogFragment = new LoaderDialogFragment();
            loaderDialogFragment.setCancelable(false);
            loaderDialogFragment.setArguments(bundle);
            return loaderDialogFragment;
        }
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.taskrewardstu_view_layout_loader;
    }

    @Override
    public void init() {
        TextView textView;
        super.init();
        View view = getView();
        if (view == null || (textView = (TextView) view.findViewById(R.id.loaderMsg)) == null) {
            return;
        }
        Bundle arguments = getArguments();
        TextView textView2 = textView;
        String string = arguments == null ? null : arguments.getString("msg", "");
        ViewExtendKt.show(textView2, true ^ (string == null || string.length() == 0));
        textView.setText(string);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
