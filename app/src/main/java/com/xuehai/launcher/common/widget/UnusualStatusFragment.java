package com.xuehai.launcher.common.widget;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.component.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000e\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\f2\b\b\u0001\u0010\u0012\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/common/widget/UnusualStatusFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setBackground", "color", "", "setImage", "res", "setText", "text", "", "setUi", "unusualStatus", "Lcom/xuehai/launcher/common/widget/UnusualStatusFragment$UnusualStatus;", "Companion", "UnusualStatus", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UnusualStatusFragment extends AbsFragment {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J/\u0010\u0003\u001a\u00020\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/common/widget/UnusualStatusFragment$Companion;", "", "()V", "getInstance", "Lcom/xuehai/launcher/common/widget/UnusualStatusFragment;", "unusualStatus", "Lcom/xuehai/launcher/common/widget/UnusualStatusFragment$UnusualStatus;", "res", "", "text", "", "backgroundColor", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lcom/xuehai/launcher/common/widget/UnusualStatusFragment;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static UnusualStatusFragment getInstance$default(Companion companion, Integer num, String str, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = null;
            }
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                num2 = null;
            }
            return companion.getInstance(num, str, num2);
        }

        public final UnusualStatusFragment getInstance(UnusualStatus unusualStatus) {
            Intrinsics.checkNotNullParameter(unusualStatus, "unusualStatus");
            return getInstance(unusualStatus.getRes(), unusualStatus.getText(), unusualStatus.getBackgroundColor());
        }

        public final UnusualStatusFragment getInstance(Integer res, String text, Integer backgroundColor) {
            UnusualStatusFragment unusualStatusFragment = new UnusualStatusFragment();
            Bundle bundle = new Bundle();
            if (res != null) {
                bundle.putInt("image", res.intValue());
            }
            if (text != null) {
                bundle.putString("text", text);
            }
            if (backgroundColor != null) {
                bundle.putInt("backgroundColor", backgroundColor.intValue());
            }
            unusualStatusFragment.setArguments(bundle);
            return unusualStatusFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/common/widget/UnusualStatusFragment$UnusualStatus;", "", "res", "", "text", "", "backgroundColor", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "getBackgroundColor", "()Ljava/lang/Integer;", "setBackgroundColor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getRes", "setRes", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UnusualStatus {
        private Integer backgroundColor;
        private Integer res;
        private String text;

        public UnusualStatus() {
            this(null, null, null, 7, null);
        }

        public UnusualStatus(Integer num, String str, Integer num2) {
            this.res = num;
            this.text = str;
            this.backgroundColor = num2;
        }

        public UnusualStatus(Integer num, String str, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num2);
        }

        public final Integer getBackgroundColor() {
            return this.backgroundColor;
        }

        public final Integer getRes() {
            return this.res;
        }

        public final String getText() {
            return this.text;
        }

        public final void setBackgroundColor(Integer num) {
            this.backgroundColor = num;
        }

        public final void setRes(Integer num) {
            this.res = num;
        }

        public final void setText(String str) {
            this.text = str;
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_unusual_status, container, false);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            setImage(arguments.getInt("image", R.drawable.empty_cucuo_img));
            String string = arguments.getString("text");
            if (string != null) {
                Intrinsics.checkNotNullExpressionValue(string, "this");
                setText(string);
            }
            setBackground(arguments.getInt("backgroundColor", R.color.color_f0f0f0));
        }
    }

    public final void setBackground(int color) {
        View view = getView();
        if (view != null) {
            view.setBackgroundResource(color);
        }
    }

    public final void setImage(int res) {
        ((ImageView) _$_findCachedViewById(R.id.ivUnusualStatus)).setImageResource(res);
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((TextView) _$_findCachedViewById(R.id.tvUnusualStatus)).setText(text);
    }

    public final void setUi(UnusualStatus unusualStatus) {
        Intrinsics.checkNotNullParameter(unusualStatus, "unusualStatus");
        Integer res = unusualStatus.getRes();
        if (res != null) {
            setImage(res.intValue());
        }
        String text = unusualStatus.getText();
        if (text != null) {
            setText(text);
        }
        Integer backgroundColor = unusualStatus.getBackgroundColor();
        if (backgroundColor != null) {
            setBackground(backgroundColor.intValue());
        }
    }
}
