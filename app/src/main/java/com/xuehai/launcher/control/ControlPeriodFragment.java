package com.xuehai.launcher.control;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.event.ControlSettingEvent;
import com.xuehai.launcher.component.pop.PopUtil;
import com.xuehai.launcher.control.adapter.ControlPeriodAppAdapter;
import com.xuehai.launcher.control.databinding.ControlPeriodFragBinding;
import com.xuehai.launcher.control.period.ControlAppPeriodActivity;
import com.xuehai.launcher.control.setting.ControlSettingActivity;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J&\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/control/ControlPeriodFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "dataBinding", "Lcom/xuehai/launcher/control/databinding/ControlPeriodFragBinding;", "viewModel", "Lcom/xuehai/launcher/control/ControlViewModel;", "onControlSettingEvent", "", "event", "Lcom/xuehai/launcher/common/event/ControlSettingEvent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "updateControlModelName", "controlModelName", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlPeriodFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ControlPeriodFragBinding dataBinding;
    private ControlViewModel viewModel;

    private static final void m637onCreateView$lambda3$lambda0(ControlPeriodFragment controlPeriodFragment, String str) {
        Intrinsics.checkNotNullParameter(controlPeriodFragment, "this$0");
        ((TextView) controlPeriodFragment._$_findCachedViewById(R.id.controlTvRefreshTime)).setText(str);
    }

    private static final void m638onCreateView$lambda3$lambda1(ControlPeriodFragment controlPeriodFragment, String str) {
        Intrinsics.checkNotNullParameter(controlPeriodFragment, "this$0");
        controlPeriodFragment.updateControlModelName(str);
    }

    private static final void m639onCreateView$lambda3$lambda2(ControlPeriodFragment controlPeriodFragment, Boolean bool) {
        Intrinsics.checkNotNullParameter(controlPeriodFragment, "this$0");
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            ((ImageView) controlPeriodFragment._$_findCachedViewById(R.id.controlPeriodStatusIv)).setImageResource(R.mipmap.toggle_on_ic);
            ((RecyclerView) controlPeriodFragment._$_findCachedViewById(R.id.controlPeriodRecyclerView)).setVisibility(0);
        } else {
            ((ImageView) controlPeriodFragment._$_findCachedViewById(R.id.controlPeriodStatusIv)).setImageResource(R.mipmap.toggle_off_ic);
            ((RecyclerView) controlPeriodFragment._$_findCachedViewById(R.id.controlPeriodRecyclerView)).setVisibility(8);
        }
    }

    private static final void m640onViewCreated$lambda7$lambda6$lambda5(ControlPeriodFragment controlPeriodFragment, RecyclerView recyclerView, String str, String str2) {
        Intrinsics.checkNotNullParameter(controlPeriodFragment, "this$0");
        ControlViewModel controlViewModel = controlPeriodFragment.viewModel;
        if (controlViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlViewModel = null;
        }
        ClassEntity classEntity = (ClassEntity) LiveDataExtKt.get(controlViewModel.getSelectedClassData());
        if (classEntity != null) {
            ControlAppPeriodActivity.Companion companion = ControlAppPeriodActivity.INSTANCE;
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Intrinsics.checkNotNullExpressionValue(str, "appName");
            Intrinsics.checkNotNullExpressionValue(str2, "packageName");
            companion.start(context, str, str2, classEntity);
        }
    }

    private static final void m641onViewCreated$lambda8(ControlPeriodFragment controlPeriodFragment, View view) {
        Intrinsics.checkNotNullParameter(controlPeriodFragment, "this$0");
        ControlViewModel controlViewModel = controlPeriodFragment.viewModel;
        if (controlViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlViewModel = null;
        }
        controlViewModel.periodStatusChanged();
    }

    private static final void m642onViewCreated$lambda9(ControlPeriodFragment controlPeriodFragment, View view) {
        Intrinsics.checkNotNullParameter(controlPeriodFragment, "this$0");
        TextView textView = (TextView) controlPeriodFragment._$_findCachedViewById(R.id.controlPeriodHintTv);
        Intrinsics.checkNotNullExpressionValue(textView, "controlPeriodHintTv");
        PopUtil.getControlExplain(textView);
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onControlSettingEvent(ControlSettingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ControlViewModel controlViewModel = this.viewModel;
        ControlViewModel controlViewModel2 = null;
        if (controlViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlViewModel = null;
        }
        ClassEntity classEntity = (ClassEntity) LiveDataExtKt.get(controlViewModel.getSelectedClassData());
        if (classEntity != null) {
            long classId = classEntity.getClassId();
            ControlViewModel controlViewModel3 = this.viewModel;
            if (controlViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                controlViewModel2 = controlViewModel3;
            }
            controlViewModel2.loadControlModelList(classId);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ControlPeriodFragBinding controlPeriodFragBindingInflate = ControlPeriodFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(controlPeriodFragBindingInflate, "inflate(inflater, container, false)");
        this.dataBinding = controlPeriodFragBindingInflate;
        ControlPeriodFragBinding controlPeriodFragBinding = null;
        if (controlPeriodFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlPeriodFragBindingInflate = null;
        }
        ControlViewModel controlViewModel = (ControlViewModel) ViewModelFactoryKt.obtainViewModel(this, ControlViewModel.class);
        ControlPeriodFragment controlPeriodFragment = this;
        controlViewModel.getLastChangeMessageData().observe(controlPeriodFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlPeriodFragment.m637onCreateView$lambda3$lambda0(this.f$0, (String) obj);
            }
        });
        controlViewModel.getControlModelNameData().observe(controlPeriodFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlPeriodFragment.m638onCreateView$lambda3$lambda1(this.f$0, (String) obj);
            }
        });
        controlViewModel.getPeriodIsOpen().observe(controlPeriodFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlPeriodFragment.m639onCreateView$lambda3$lambda2(this.f$0, (Boolean) obj);
            }
        });
        this.viewModel = controlViewModel;
        controlPeriodFragBindingInflate.setViewModel(controlViewModel);
        ControlPeriodFragBinding controlPeriodFragBinding2 = this.dataBinding;
        if (controlPeriodFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            controlPeriodFragBinding = controlPeriodFragBinding2;
        }
        return controlPeriodFragBinding.getRoot();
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
        final RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.controlPeriodRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Context context = recyclerView.getContext();
        ControlViewModel controlViewModel = this.viewModel;
        if (controlViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlViewModel = null;
        }
        ControlPeriodAppAdapter controlPeriodAppAdapter = new ControlPeriodAppAdapter(context, controlViewModel.getPeriodAppList());
        controlPeriodAppAdapter.addOnItemClickListener(new ControlPeriodAppAdapter.OnItemClickListener() {
            @Override
            public final void onClick(String str, String str2) {
                ControlPeriodFragment.m640onViewCreated$lambda7$lambda6$lambda5(this.f$0, recyclerView, str, str2);
            }
        });
        recyclerView.setAdapter(controlPeriodAppAdapter);
        ((ImageView) _$_findCachedViewById(R.id.controlPeriodStatusIv)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                ControlPeriodFragment.m641onViewCreated$lambda8(this.f$0, view2);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.controlPeriodHintTv)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                ControlPeriodFragment.m642onViewCreated$lambda9(this.f$0, view2);
            }
        });
    }

    public final void updateControlModelName(String controlModelName) {
        if (controlModelName == null) {
            ((TextView) _$_findCachedViewById(R.id.controlPeriodModeTv)).setText("");
            return;
        }
        SpannableString spannableString = new SpannableString("管控开启，应用已被管控，当前模式为「" + controlModelName + (char) 12301);
        spannableString.setSpan(new ClickableSpan() {
            @Override
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                ControlViewModel controlViewModel = ControlPeriodFragment.this.viewModel;
                if (controlViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    controlViewModel = null;
                }
                ClassEntity classEntity = (ClassEntity) LiveDataExtKt.get(controlViewModel.getSelectedClassData());
                if (classEntity != null) {
                    ControlPeriodFragment controlPeriodFragment = ControlPeriodFragment.this;
                    ControlSettingActivity.Companion companion = ControlSettingActivity.INSTANCE;
                    Context context = controlPeriodFragment.getContext();
                    Intrinsics.checkNotNull(context);
                    companion.startActivity(context, classEntity.getClassId());
                }
            }

            @Override
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(ds.linkColor);
            }
        }, 18, controlModelName.length() + 18, 33);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.subject_color)), 18, controlModelName.length() + 18, 33);
        ((TextView) _$_findCachedViewById(R.id.controlPeriodModeTv)).setMovementMethod(LinkMovementMethod.getInstance());
        ((TextView) _$_findCachedViewById(R.id.controlPeriodModeTv)).setText(spannableString);
    }
}
