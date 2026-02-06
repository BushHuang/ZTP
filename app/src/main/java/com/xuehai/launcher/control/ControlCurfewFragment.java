package com.xuehai.launcher.control;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.common.data.entity.ControlPolicy;
import com.xuehai.launcher.common.widget.TimePickerWidget;
import com.xuehai.launcher.component.pop.PopUtil;
import com.xuehai.launcher.control.databinding.ControlCurfewFragBinding;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/control/ControlCurfewFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "dataBinding", "Lcom/xuehai/launcher/control/databinding/ControlCurfewFragBinding;", "timePickerWidget", "Lcom/xuehai/launcher/common/widget/TimePickerWidget;", "viewModel", "Lcom/xuehai/launcher/control/ControlViewModel;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "onViewCreated", "view", "showCurfewTimePicker", "timeRange", "Lcom/xuehai/launcher/common/data/entity/ControlPolicy$CurfewTimeRange;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlCurfewFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ControlCurfewFragBinding dataBinding;
    private TimePickerWidget timePickerWidget;
    private ControlViewModel viewModel;

    private static final void m630onCreateView$lambda2$lambda0(ControlCurfewFragment controlCurfewFragment, ControlEntity.AuthBean authBean) {
        Intrinsics.checkNotNullParameter(controlCurfewFragment, "this$0");
        ((TextView) controlCurfewFragment._$_findCachedViewById(R.id.controlCurfewTimeTv)).setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.arrow_next_ic, 0);
    }

    private static final void m631onCreateView$lambda2$lambda1(ControlCurfewFragment controlCurfewFragment, ControlPolicy.CurfewTimeRange curfewTimeRange) {
        Intrinsics.checkNotNullParameter(controlCurfewFragment, "this$0");
        controlCurfewFragment.showCurfewTimePicker(curfewTimeRange);
    }

    private static final void m632onViewCreated$lambda3(ControlCurfewFragment controlCurfewFragment, View view) {
        Intrinsics.checkNotNullParameter(controlCurfewFragment, "this$0");
        ControlViewModel controlViewModel = controlCurfewFragment.viewModel;
        if (controlViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlViewModel = null;
        }
        controlViewModel.reqControlPolicy();
    }

    private static final void m633onViewCreated$lambda4(ControlCurfewFragment controlCurfewFragment, View view) {
        Intrinsics.checkNotNullParameter(controlCurfewFragment, "this$0");
        TextView textView = (TextView) controlCurfewFragment._$_findCachedViewById(R.id.controlCurfewTimeTag);
        Intrinsics.checkNotNullExpressionValue(textView, "controlCurfewTimeTag");
        PopUtil.getForbiddenExplain(textView);
    }

    private final void showCurfewTimePicker(ControlPolicy.CurfewTimeRange timeRange) {
        BuryDetail.onClick("10140");
        if (timeRange != null) {
            TimePickerWidget timePickerWidget = this.timePickerWidget;
            if (timePickerWidget != null) {
                timePickerWidget.dismiss();
            }
            TimePickerWidget.Builder builderCheckTimeRange = new TimePickerWidget.Builder().title("设置时间").checkTimeRange(false);
            ControlViewModel controlViewModel = this.viewModel;
            if (controlViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                controlViewModel = null;
            }
            String[] curfewTimeArray = controlViewModel.getCurfewTimeArray();
            if (curfewTimeArray != null) {
                builderCheckTimeRange.beginAt(curfewTimeArray[0]).endAt(curfewTimeArray[1]);
            }
            TimePickerWidget timePickerWidgetBuild = builderCheckTimeRange.startPicker(timeRange.getBeginTimeStr(), "23:59").endPicker("00:00", timeRange.getEndTimeStr()).build(getActivity(), new TimePickerWidget.TimePickerListener() {
                @Override
                public void onCancel() {
                }

                @Override
                public void onSure(Dialog dialog, long beginTime, long endTime) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    ControlViewModel controlViewModel2 = this.this$0.viewModel;
                    if (controlViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        controlViewModel2 = null;
                    }
                    controlViewModel2.modifyCurfew(beginTime, endTime);
                    dialog.dismiss();
                }
            });
            this.timePickerWidget = timePickerWidgetBuild;
            timePickerWidgetBuild.show();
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
        ControlCurfewFragBinding controlCurfewFragBindingInflate = ControlCurfewFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(controlCurfewFragBindingInflate, "inflate(inflater, container, false)");
        this.dataBinding = controlCurfewFragBindingInflate;
        ControlCurfewFragBinding controlCurfewFragBinding = null;
        if (controlCurfewFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlCurfewFragBindingInflate = null;
        }
        ControlCurfewFragment controlCurfewFragment = this;
        controlCurfewFragBindingInflate.setLifecycleOwner(controlCurfewFragment);
        ControlCurfewFragBinding controlCurfewFragBinding2 = this.dataBinding;
        if (controlCurfewFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlCurfewFragBinding2 = null;
        }
        ControlViewModel controlViewModel = (ControlViewModel) ViewModelFactoryKt.obtainViewModel(this, ControlViewModel.class);
        controlViewModel.getControlAuthData().observe(controlCurfewFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlCurfewFragment.m630onCreateView$lambda2$lambda0(this.f$0, (ControlEntity.AuthBean) obj);
            }
        });
        controlViewModel.getCurfewTimeRange().observe(controlCurfewFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlCurfewFragment.m631onCreateView$lambda2$lambda1(this.f$0, (ControlPolicy.CurfewTimeRange) obj);
            }
        });
        this.viewModel = controlViewModel;
        controlCurfewFragBinding2.setViewModel(controlViewModel);
        ControlCurfewFragBinding controlCurfewFragBinding3 = this.dataBinding;
        if (controlCurfewFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            controlCurfewFragBinding = controlCurfewFragBinding3;
        }
        return controlCurfewFragBinding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        TimePickerWidget timePickerWidget = this.timePickerWidget;
        if (timePickerWidget != null) {
            timePickerWidget.dismiss();
        }
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((TextView) _$_findCachedViewById(R.id.controlCurfewTimeTv)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                ControlCurfewFragment.m632onViewCreated$lambda3(this.f$0, view2);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.controlCurfewTimeTag)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                ControlCurfewFragment.m633onViewCreated$lambda4(this.f$0, view2);
            }
        });
    }
}
