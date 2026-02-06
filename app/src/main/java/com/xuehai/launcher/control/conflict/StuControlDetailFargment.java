package com.xuehai.launcher.control.conflict;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.ControlDetailEntity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.pop.PopUtil;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.adapter.ApplicationListAdapter;
import com.xuehai.launcher.control.adapter.ControlDetailAdapter;
import com.xuehai.launcher.control.adapter.ControlEffectAdapter;
import com.xuehai.launcher.control.databinding.ControlStuControlDetailFragmentBinding;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\"\u0010\u001a\u001a\u00020\u00182\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d0\u001cH\u0002J(\u0010\u001f\u001a\u00020\u00182\u001e\u0010 \u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001d0!H\u0002J\u0016\u0010#\u001a\u00020\u00182\f\u0010 \u001a\b\u0012\u0004\u0012\u00020$0!H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006%"}, d2 = {"Lcom/xuehai/launcher/control/conflict/StuControlDetailFargment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "appAdapter", "Lcom/xuehai/launcher/control/adapter/ApplicationListAdapter;", "detailAdapter", "Lcom/xuehai/launcher/control/adapter/ControlDetailAdapter;", "effectAdapter", "Lcom/xuehai/launcher/control/adapter/ControlEffectAdapter;", "viewModel", "Lcom/xuehai/launcher/control/conflict/ConflictViewModel;", "getViewModel", "()Lcom/xuehai/launcher/control/conflict/ConflictViewModel;", "setViewModel", "(Lcom/xuehai/launcher/control/conflict/ConflictViewModel;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "refreshApplicationList", "it", "", "", "", "refreshDetailList", "list", "", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity$FullPeriodsBean;", "refrshEffectList", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity$AffectPeriodsBean;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StuControlDetailFargment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ApplicationListAdapter appAdapter;
    private ControlDetailAdapter detailAdapter;
    private ControlEffectAdapter effectAdapter;
    public ConflictViewModel viewModel;

    private static final void m662onCreateView$lambda7$lambda0(StuControlDetailFargment stuControlDetailFargment, List list) {
        Intrinsics.checkNotNullParameter(stuControlDetailFargment, "this$0");
        if (list == null) {
            list = new ArrayList();
        }
        stuControlDetailFargment.refreshApplicationList(list);
    }

    private static final void m663onCreateView$lambda7$lambda1(StuControlDetailFargment stuControlDetailFargment, List list) {
        Intrinsics.checkNotNullParameter(stuControlDetailFargment, "this$0");
        if (list == null) {
            list = new ArrayList();
        }
        stuControlDetailFargment.refrshEffectList(list);
    }

    private static final void m664onCreateView$lambda7$lambda2(StuControlDetailFargment stuControlDetailFargment, List list) {
        Intrinsics.checkNotNullParameter(stuControlDetailFargment, "this$0");
        if (list == null) {
            list = new ArrayList();
        }
        stuControlDetailFargment.refreshDetailList(list);
    }

    private static final void m665onCreateView$lambda7$lambda3(StuControlDetailFargment stuControlDetailFargment, Map.Entry entry) {
        Intrinsics.checkNotNullParameter(stuControlDetailFargment, "this$0");
        ApplicationListAdapter applicationListAdapter = stuControlDetailFargment.appAdapter;
        if (applicationListAdapter != null) {
            applicationListAdapter.setChoice(entry);
        }
    }

    private static final void m666onCreateView$lambda7$lambda4(StuControlDetailFargment stuControlDetailFargment, Boolean bool) {
        Intrinsics.checkNotNullParameter(stuControlDetailFargment, "this$0");
        ((TextView) stuControlDetailFargment._$_findCachedViewById(R.id.tvEffectiveShowAll)).setSelected(Intrinsics.areEqual((Object) bool, (Object) false));
        if (!Intrinsics.areEqual((Object) bool, (Object) false) || Build.VERSION.SDK_INT < 17) {
            return;
        }
        ((TextView) stuControlDetailFargment._$_findCachedViewById(R.id.tvEffectiveShowAll)).setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.control_stu_detail_down, 0);
    }

    private static final void m667onCreateView$lambda7$lambda5(StuControlDetailFargment stuControlDetailFargment, Boolean bool) {
        Intrinsics.checkNotNullParameter(stuControlDetailFargment, "this$0");
        ((TextView) stuControlDetailFargment._$_findCachedViewById(R.id.tvListShowAll)).setSelected(Intrinsics.areEqual((Object) bool, (Object) false));
        if (!Intrinsics.areEqual((Object) bool, (Object) false) || Build.VERSION.SDK_INT < 17) {
            return;
        }
        ((TextView) stuControlDetailFargment._$_findCachedViewById(R.id.tvListShowAll)).setCompoundDrawablesRelative(null, null, stuControlDetailFargment.getResources().getDrawable(R.drawable.control_stu_detail_down), null);
    }

    private static final void m668onCreateView$lambda7$lambda6(StuControlDetailFargment stuControlDetailFargment, Boolean bool) {
        Intrinsics.checkNotNullParameter(stuControlDetailFargment, "this$0");
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            ((ImageView) stuControlDetailFargment._$_findCachedViewById(R.id.controlStuDetailForceToggleIv)).setImageResource(R.mipmap.toggle_on_ic);
        } else {
            ((ImageView) stuControlDetailFargment._$_findCachedViewById(R.id.controlStuDetailForceToggleIv)).setImageResource(R.mipmap.toggle_off_ic);
        }
    }

    private static final void m669onViewCreated$lambda8(StuControlDetailFargment stuControlDetailFargment, View view) {
        Intrinsics.checkNotNullParameter(stuControlDetailFargment, "this$0");
        PopUtil popUtil = PopUtil.INSTANCE;
        TextView textView = (TextView) stuControlDetailFargment._$_findCachedViewById(R.id.tvEffectiveTimeExplain);
        Intrinsics.checkNotNullExpressionValue(textView, "tvEffectiveTimeExplain");
        popUtil.getEffectiveControl(textView);
    }

    private static final void m670onViewCreated$lambda9(StuControlDetailFargment stuControlDetailFargment, View view) {
        Intrinsics.checkNotNullParameter(stuControlDetailFargment, "this$0");
        PopUtil popUtil = PopUtil.INSTANCE;
        TextView textView = (TextView) stuControlDetailFargment._$_findCachedViewById(R.id.tvTimeListExplain);
        Intrinsics.checkNotNullExpressionValue(textView, "tvTimeListExplain");
        popUtil.getDetailControl(textView);
    }

    private final void refreshApplicationList(List<Map.Entry<String, String>> it) {
        Unit unit;
        ApplicationListAdapter applicationListAdapter = this.appAdapter;
        if (applicationListAdapter != null) {
            applicationListAdapter.setDataList(it);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            ApplicationListAdapter applicationListAdapter2 = new ApplicationListAdapter(contextRequireContext, it);
            applicationListAdapter2.setOnChoiceListener(new Function1<Map.Entry<? extends String, ? extends String>, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(Map.Entry<? extends String, ? extends String> entry) {
                    invoke2((Map.Entry<String, String>) entry);
                    return Unit.INSTANCE;
                }

                public final void invoke2(Map.Entry<String, String> entry) {
                    Intrinsics.checkNotNullParameter(entry, "packageName");
                    this.this$0.getViewModel().changeApp(entry);
                }
            });
            ((RecyclerView) _$_findCachedViewById(R.id.rvApplication)).setAdapter(applicationListAdapter2);
            this.appAdapter = applicationListAdapter2;
        }
    }

    private final void refreshDetailList(List<? extends Map.Entry<String, ? extends List<? extends ControlDetailEntity.FullPeriodsBean>>> list) {
        Unit unit;
        ControlDetailAdapter controlDetailAdapter = this.detailAdapter;
        if (controlDetailAdapter != null) {
            controlDetailAdapter.setDatas(list);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            ControlDetailAdapter controlDetailAdapter2 = new ControlDetailAdapter(list);
            ((RecyclerView) _$_findCachedViewById(R.id.rvDetailList)).setAdapter(controlDetailAdapter2);
            this.detailAdapter = controlDetailAdapter2;
        }
    }

    private final void refrshEffectList(List<? extends ControlDetailEntity.AffectPeriodsBean> list) {
        Unit unit;
        ControlEffectAdapter controlEffectAdapter = this.effectAdapter;
        if (controlEffectAdapter != null) {
            controlEffectAdapter.setDataList(list);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            ControlEffectAdapter controlEffectAdapter2 = new ControlEffectAdapter(activity, list);
            ((RecyclerView) _$_findCachedViewById(R.id.rvEffectiveList)).setAdapter(controlEffectAdapter2);
            this.effectAdapter = controlEffectAdapter2;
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
        ControlStuControlDetailFragmentBinding controlStuControlDetailFragmentBindingInflate = ControlStuControlDetailFragmentBinding.inflate(inflater, container, true);
        Intrinsics.checkNotNullExpressionValue(controlStuControlDetailFragmentBindingInflate, "inflate(inflater, container, true)");
        StuControlDetailFargment stuControlDetailFargment = this;
        controlStuControlDetailFragmentBindingInflate.setLifecycleOwner(stuControlDetailFargment);
        ConflictViewModel conflictViewModel = (ConflictViewModel) ViewModelFactoryKt.obtainViewModel(this, ConflictViewModel.class);
        conflictViewModel.getApplicationList().observe(stuControlDetailFargment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StuControlDetailFargment.m662onCreateView$lambda7$lambda0(this.f$0, (List) obj);
            }
        });
        conflictViewModel.getControlEffectList().observe(stuControlDetailFargment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StuControlDetailFargment.m663onCreateView$lambda7$lambda1(this.f$0, (List) obj);
            }
        });
        conflictViewModel.getControlDetailList().observe(stuControlDetailFargment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StuControlDetailFargment.m664onCreateView$lambda7$lambda2(this.f$0, (List) obj);
            }
        });
        conflictViewModel.getCurrentChoicePackageName().observe(stuControlDetailFargment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StuControlDetailFargment.m665onCreateView$lambda7$lambda3(this.f$0, (Map.Entry) obj);
            }
        });
        conflictViewModel.getEffectControlClickable().observe(stuControlDetailFargment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StuControlDetailFargment.m666onCreateView$lambda7$lambda4(this.f$0, (Boolean) obj);
            }
        });
        conflictViewModel.getAllControlClickable().observe(stuControlDetailFargment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StuControlDetailFargment.m667onCreateView$lambda7$lambda5(this.f$0, (Boolean) obj);
            }
        });
        conflictViewModel.getForceAllData().observe(stuControlDetailFargment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StuControlDetailFargment.m668onCreateView$lambda7$lambda6(this.f$0, (Boolean) obj);
            }
        });
        setViewModel(conflictViewModel);
        controlStuControlDetailFragmentBindingInflate.setViewModel(conflictViewModel);
        return controlStuControlDetailFragmentBindingInflate.getRoot();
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
                StuControlDetailFargment.m669onViewCreated$lambda8(this.f$0, view2);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tvTimeListExplain)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                StuControlDetailFargment.m670onViewCreated$lambda9(this.f$0, view2);
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.rvApplication)).setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.rvEffectiveList)).setLayoutManager(new GridLayoutManager(getActivity(), 4));
        ((RecyclerView) _$_findCachedViewById(R.id.rvDetailList)).setLayoutManager(new LinearLayoutManager(getActivity()));
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvEffectiveShowAll);
        Intrinsics.checkNotNullExpressionValue(textView, "tvEffectiveShowAll");
        ViewExtKt.onClick(textView, new Function1<View, Unit>() {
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
                if (((TextView) StuControlDetailFargment.this._$_findCachedViewById(R.id.tvEffectiveShowAll)).isSelected()) {
                    StuControlDetailFargment.this.showToast("没有更多了");
                } else {
                    StuControlDetailFargment.this.getViewModel().changeEffectControl();
                }
            }
        });
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tvListShowAll);
        Intrinsics.checkNotNullExpressionValue(textView2, "tvListShowAll");
        ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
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
                if (((TextView) StuControlDetailFargment.this._$_findCachedViewById(R.id.tvListShowAll)).isSelected()) {
                    StuControlDetailFargment.this.showToast("没有更多了");
                } else {
                    StuControlDetailFargment.this.getViewModel().changeDetailControl();
                }
            }
        });
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.controlStuDetailForceToggleIv);
        Intrinsics.checkNotNullExpressionValue(imageView, "controlStuDetailForceToggleIv");
        ViewExtKt.onClick(imageView, new Function1<View, Unit>() {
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
                StuControlDetailFargment.this.getViewModel().toggleStudentForceControlStatus();
            }
        });
    }

    public final void setViewModel(ConflictViewModel conflictViewModel) {
        Intrinsics.checkNotNullParameter(conflictViewModel, "<set-?>");
        this.viewModel = conflictViewModel;
    }
}
