package com.xuehai.launcher.control.v2.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.widget.UseTimeChartView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007\b\u0016¢\u0006\u0002\u0010\u0002B-\b\u0016\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J*\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/ChartViewFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "data", "", "", "defaultSelectDay", "listener", "Lcom/xuehai/launcher/control/v2/widget/UseTimeChartView$IOnCallbackClickChart;", "(Ljava/util/Map;ILcom/xuehai/launcher/control/v2/widget/UseTimeChartView$IOnCallbackClickChart;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "updateData", "defaultSelectIndex", "isOpenControl", "", "columnData", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChartViewFragment extends AbsFragment {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache;
    private Map<Integer, Integer> data;
    private int defaultSelectDay;
    private UseTimeChartView.IOnCallbackClickChart listener;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/ChartViewFragment$Companion;", "", "()V", "newInstance", "Lcom/xuehai/launcher/control/v2/ui/fragment/ChartViewFragment;", "data", "", "", "defaultSelectDay", "listener", "Lcom/xuehai/launcher/control/v2/widget/UseTimeChartView$IOnCallbackClickChart;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ChartViewFragment newInstance(Map<Integer, Integer> data, int defaultSelectDay, UseTimeChartView.IOnCallbackClickChart listener) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new ChartViewFragment(data, defaultSelectDay, listener);
        }
    }

    public ChartViewFragment() {
        this._$_findViewCache = new LinkedHashMap();
        this.data = new LinkedHashMap();
    }

    public ChartViewFragment(Map<Integer, Integer> map, int i, UseTimeChartView.IOnCallbackClickChart iOnCallbackClickChart) {
        Intrinsics.checkNotNullParameter(map, "data");
        this._$_findViewCache = new LinkedHashMap();
        this.data = new LinkedHashMap();
        this.data = map;
        this.listener = iOnCallbackClickChart;
        this.defaultSelectDay = i;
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
        return inflater.inflate(R.layout.fra_chartview, container, false);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((UseTimeChartView) _$_findCachedViewById(R.id.chartView)).setShowData(this.defaultSelectDay, true, this.data, this.listener);
    }

    public final void updateData(int defaultSelectIndex, boolean isOpenControl, Map<Integer, Integer> columnData) {
        Intrinsics.checkNotNullParameter(columnData, "columnData");
        ((UseTimeChartView) _$_findCachedViewById(R.id.chartView)).setShowData(defaultSelectIndex, isOpenControl, columnData, this.listener);
    }
}
