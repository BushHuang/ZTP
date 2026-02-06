package com.xuehai.launcher.control.conflict;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.ControlDetailEntity;
import com.xuehai.launcher.component.pop.PopUtil;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.adapter.CurfewDetailAdapter;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0016\u0010\u001a\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/control/conflict/StuCurfewDetailFargment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "adapter", "Lcom/xuehai/launcher/control/adapter/CurfewDetailAdapter;", "getAdapter", "()Lcom/xuehai/launcher/control/adapter/CurfewDetailAdapter;", "setAdapter", "(Lcom/xuehai/launcher/control/adapter/CurfewDetailAdapter;)V", "viewModel", "Lcom/xuehai/launcher/control/conflict/ConflictViewModel;", "getViewModel", "()Lcom/xuehai/launcher/control/conflict/ConflictViewModel;", "setViewModel", "(Lcom/xuehai/launcher/control/conflict/ConflictViewModel;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setData", "list", "", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity$FullCurfewsBean;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StuCurfewDetailFargment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private CurfewDetailAdapter adapter;
    public ConflictViewModel viewModel;

    private static final void m673onCreateView$lambda2$lambda0(StuCurfewDetailFargment stuCurfewDetailFargment, String str) {
        Intrinsics.checkNotNullParameter(stuCurfewDetailFargment, "this$0");
        ((TextView) stuCurfewDetailFargment._$_findCachedViewById(R.id.tvEffectiveCurfew)).setText(str);
    }

    private static final void m674onCreateView$lambda2$lambda1(StuCurfewDetailFargment stuCurfewDetailFargment, List list) {
        Intrinsics.checkNotNullParameter(stuCurfewDetailFargment, "this$0");
        if (list == null) {
            list = new ArrayList();
        }
        stuCurfewDetailFargment.setData(list);
    }

    private static final void m675onViewCreated$lambda3(StuCurfewDetailFargment stuCurfewDetailFargment, View view) {
        Intrinsics.checkNotNullParameter(stuCurfewDetailFargment, "this$0");
        PopUtil popUtil = PopUtil.INSTANCE;
        TextView textView = (TextView) stuCurfewDetailFargment._$_findCachedViewById(R.id.tvEffectiveTimeExplain);
        Intrinsics.checkNotNullExpressionValue(textView, "tvEffectiveTimeExplain");
        popUtil.getEffectiveControl(textView);
    }

    private static final void m676onViewCreated$lambda4(StuCurfewDetailFargment stuCurfewDetailFargment, View view) {
        Intrinsics.checkNotNullParameter(stuCurfewDetailFargment, "this$0");
        PopUtil popUtil = PopUtil.INSTANCE;
        TextView textView = (TextView) stuCurfewDetailFargment._$_findCachedViewById(R.id.tvTimeListExplain);
        Intrinsics.checkNotNullExpressionValue(textView, "tvTimeListExplain");
        popUtil.getDetailControl(textView);
    }

    private final void setData(List<? extends ControlDetailEntity.FullCurfewsBean> list) {
        Unit unit;
        CurfewDetailAdapter curfewDetailAdapter = this.adapter;
        if (curfewDetailAdapter != null) {
            curfewDetailAdapter.setDataList(list);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            CurfewDetailAdapter curfewDetailAdapter2 = new CurfewDetailAdapter(activity, list);
            ((RecyclerView) _$_findCachedViewById(R.id.rvDetailList)).setAdapter(curfewDetailAdapter2);
            this.adapter = curfewDetailAdapter2;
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

    public final CurfewDetailAdapter getAdapter() {
        return this.adapter;
    }

    public final ConflictViewModel getViewModel() {
        ConflictViewModel conflictViewModel = this.viewModel;
        if (conflictViewModel != null) {
            return conflictViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ConflictViewModel conflictViewModel = (ConflictViewModel) ViewModelFactoryKt.obtainViewModel(this, ConflictViewModel.class);
        StuCurfewDetailFargment stuCurfewDetailFargment = this;
        conflictViewModel.getEffectCurfewTime().observe(stuCurfewDetailFargment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StuCurfewDetailFargment.m673onCreateView$lambda2$lambda0(this.f$0, (String) obj);
            }
        });
        conflictViewModel.getCurfewDetailList().observe(stuCurfewDetailFargment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StuCurfewDetailFargment.m674onCreateView$lambda2$lambda1(this.f$0, (List) obj);
            }
        });
        setViewModel(conflictViewModel);
        return inflater.inflate(R.layout.control_curfew_detail_fragment, container, false);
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
        ((TextView) _$_findCachedViewById(R.id.tvEffectiveTimeExplain)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                StuCurfewDetailFargment.m675onViewCreated$lambda3(this.f$0, view2);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tvTimeListExplain)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                StuCurfewDetailFargment.m676onViewCreated$lambda4(this.f$0, view2);
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.rvDetailList)).setLayoutManager(new LinearLayoutManager(getActivity()));
    }

    public final void setAdapter(CurfewDetailAdapter curfewDetailAdapter) {
        this.adapter = curfewDetailAdapter;
    }

    public final void setViewModel(ConflictViewModel conflictViewModel) {
        Intrinsics.checkNotNullParameter(conflictViewModel, "<set-?>");
        this.viewModel = conflictViewModel;
    }
}
