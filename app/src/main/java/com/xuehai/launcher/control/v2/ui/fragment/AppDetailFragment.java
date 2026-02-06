package com.xuehai.launcher.control.v2.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.AppDetailBean;
import com.xuehai.launcher.common.data.entity.ControlSwitchResponse;
import com.xuehai.launcher.common.data.entity.PackageListInfoEntity;
import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.glide.GlideUtils;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.AppControlRuleAdapter;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.control.v2.data.ProgramType;
import com.xuehai.launcher.control.v2.ui.ControlRuleAct;
import com.xuehai.launcher.control.v2.utils.OtherUtils;
import com.xuehai.launcher.control.v2.utils.RelieveCallback;
import com.xuehai.launcher.control.v2.viewmodel.AppDetailViewModel;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.yanzhenjie.recyclerview.OnItemClickListener;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001<B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0018H\u0002J\b\u0010\u001d\u001a\u00020\u0018H\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\"\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J&\u0010$\u001a\u0004\u0018\u00010\u00132\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u001a\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u00132\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\"\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\b\u00101\u001a\u0004\u0018\u000102H\u0002J'\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u0002062\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u00107J\b\u00108\u001a\u00020\u0018H\u0002J\u0017\u00109\u001a\u00020\u00182\b\u0010:\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0002\u0010;R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/AppDetailFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "Lcom/xuehai/launcher/control/v2/utils/RelieveCallback;", "()V", "adapter", "Lcom/xuehai/launcher/control/v2/adapter/AppControlRuleAdapter;", "getAdapter", "()Lcom/xuehai/launcher/control/v2/adapter/AppControlRuleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "appPackageName", "", "classId", "", "Ljava/lang/Long;", "controlStatus", "", "disableUntil", "footerView", "Landroid/view/View;", "tempStatus", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/AppDetailViewModel;", "dealIntent", "", "dealView", "bean", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean;", "initEvent", "initObserve", "initView", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "skip", "isNewAdd", "", "isHaveEveryDay", "clickItem", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean$Configs;", "switchStateCallback", "packageName", "status", "Lcom/xuehai/launcher/control/v2/data/ControlStatus;", "(Ljava/lang/String;Lcom/xuehai/launcher/control/v2/data/ControlStatus;Ljava/lang/Long;)V", "updateControlStatus", "updateFooter", "auth", "(Ljava/lang/Boolean;)V", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppDetailFragment extends AbsFragment implements RelieveCallback {
    public static final String CLASS_ID = "class_id";

    public static final Companion INSTANCE = new Companion(null);
    public static final String PACKAGE_ID = "package_id";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy adapter = LazyKt.lazy(new Function0<AppControlRuleAdapter>() {
        @Override
        public final AppControlRuleAdapter invoke() {
            return new AppControlRuleAdapter();
        }
    });
    private String appPackageName;
    private Long classId;
    private int controlStatus;
    private Long disableUntil;
    private View footerView;
    private int tempStatus;
    private AppDetailViewModel viewModel;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/AppDetailFragment$Companion;", "", "()V", "CLASS_ID", "", "PACKAGE_ID", "newInstance", "Lcom/xuehai/launcher/control/v2/ui/fragment/AppDetailFragment;", "classID", "", "packageId", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AppDetailFragment newInstance(long classID, String packageId) {
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Bundle bundle = new Bundle();
            bundle.putLong("class_id", classID);
            bundle.putString("package_id", packageId);
            AppDetailFragment appDetailFragment = new AppDetailFragment();
            appDetailFragment.setArguments(bundle);
            return appDetailFragment;
        }
    }

    private final void dealIntent() {
        Bundle arguments = getArguments();
        this.appPackageName = arguments != null ? arguments.getString("package_id") : null;
        Bundle arguments2 = getArguments();
        this.classId = arguments2 != null ? Long.valueOf(arguments2.getLong("class_id")) : null;
    }

    private final void dealView(AppDetailBean bean) {
        String des;
        AppDetailBean.AppDTO appDetailDTO = bean.getAppDetailDTO();
        AppDetailBean.DetailDTO controlConfigResponse = bean.getControlConfigResponse();
        PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = bean.getTeacherAuthResponse();
        boolean underControl = controlConfigResponse != null ? controlConfigResponse.getUnderControl() : false;
        if (appDetailDTO != null) {
            String beautifyIcon = appDetailDTO.getBeautifyIcon();
            if (beautifyIcon == null) {
                beautifyIcon = appDetailDTO.getIcon();
            }
            if (getActivity() != null) {
                GlideUtils glideUtils = GlideUtils.INSTANCE;
                ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_app_icon);
                Intrinsics.checkNotNullExpressionValue(imageView, "iv_app_icon");
                glideUtils.loadImage(imageView, beautifyIcon);
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_app_name);
            if (textView != null) {
                textView.setText(appDetailDTO.getAppName());
            }
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_app_describe);
            if (textView2 != null) {
                textView2.setText(TextUtils.isEmpty(appDetailDTO.getDescription()) ? "暂无描述" : appDetailDTO.getDescription());
            }
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.tv_app_type);
            if (textView3 != null) {
                Integer programType = appDetailDTO.getProgramType();
                int value = ProgramType.APP.getValue();
                if (programType != null && programType.intValue() == value) {
                    des = ProgramType.APP.getDes();
                } else {
                    int value2 = ProgramType.PLUGIN.getValue();
                    if (programType != null && programType.intValue() == value2) {
                        des = ProgramType.PLUGIN.getDes();
                    } else {
                        des = (programType != null && programType.intValue() == ProgramType.EXTERNAL.getValue()) ? ProgramType.EXTERNAL.getDes() : ProgramType.APP.getDes();
                    }
                }
                textView3.setText(des);
            }
        }
        this.controlStatus = controlConfigResponse.getStatus();
        this.disableUntil = controlConfigResponse.getDisableUntil();
        this.tempStatus = this.controlStatus;
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_controlLayout);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_controlLayout");
        ViewExtKt.showView(linearLayout, Boolean.valueOf(underControl));
        TextView textView4 = (TextView) _$_findCachedViewById(R.id.tv_no_control_text);
        Intrinsics.checkNotNullExpressionValue(textView4, "tv_no_control_text");
        ViewExtKt.showView(textView4, Boolean.valueOf(!underControl));
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_noNeedControl);
        Intrinsics.checkNotNullExpressionValue(frameLayout, "fl_noNeedControl");
        ViewExtKt.showView(frameLayout, Boolean.valueOf(!underControl));
        if (underControl) {
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.switchButton);
            Intrinsics.checkNotNullExpressionValue(imageView2, "switchButton");
            ViewExtKt.showView(imageView2, true);
            TextView textView5 = (TextView) _$_findCachedViewById(R.id.tv_control_status);
            Intrinsics.checkNotNullExpressionValue(textView5, "tv_control_status");
            ViewExtKt.showView(textView5, true);
            updateControlStatus();
            List<AppDetailBean.Configs> configs = controlConfigResponse.getConfigs();
            List<AppDetailBean.Configs> list = configs;
            boolean z = list == null || list.isEmpty();
            FrameLayout frameLayout2 = (FrameLayout) _$_findCachedViewById(R.id.fl_add_control);
            if (frameLayout2 != null) {
                ViewExtKt.showView(frameLayout2, Boolean.valueOf(z));
            }
            if (teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getConfigEditEnabled(), (Object) true) : false) {
                ((TextView) _$_findCachedViewById(R.id.tv_add_control)).setText("+ 添加管控规则");
                ((TextView) _$_findCachedViewById(R.id.tv_add_control)).setSelected(false);
                ((FrameLayout) _$_findCachedViewById(R.id.fl_add_control)).setEnabled(true);
            } else {
                ((TextView) _$_findCachedViewById(R.id.tv_add_control)).setText("暂无管控规则");
                ((TextView) _$_findCachedViewById(R.id.tv_add_control)).setSelected(true);
                ((FrameLayout) _$_findCachedViewById(R.id.fl_add_control)).setEnabled(false);
            }
            if (z) {
                getAdapter().getDataList().clear();
                SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) _$_findCachedViewById(R.id.rv_control_rule_list);
                if (swipeRecyclerView != null) {
                    ViewExtKt.showView(swipeRecyclerView, false);
                }
            } else {
                SwipeRecyclerView swipeRecyclerView2 = (SwipeRecyclerView) _$_findCachedViewById(R.id.rv_control_rule_list);
                if (swipeRecyclerView2 != null) {
                    ViewExtKt.showView(swipeRecyclerView2, true);
                }
                AppDetailViewModel appDetailViewModel = this.viewModel;
                if (appDetailViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    appDetailViewModel = null;
                }
                Intrinsics.checkNotNullExpressionValue(configs, "configs");
                appDetailViewModel.dealConfigData(configs);
                getAdapter().setDataList(configs);
            }
            getAdapter().setShowSkip(true);
            getAdapter().notifyDataSetChanged();
            updateFooter(teacherAuthResponse != null ? teacherAuthResponse.getConfigEditEnabled() : null);
        }
    }

    private final AppControlRuleAdapter getAdapter() {
        return (AppControlRuleAdapter) this.adapter.getValue();
    }

    private final void initEvent() {
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) _$_findCachedViewById(R.id.rv_control_rule_list);
        if (swipeRecyclerView != null) {
            View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.item_add_rule, (ViewGroup) swipeRecyclerView, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(activity).inflate(R…item_add_rule, it, false)");
            this.footerView = viewInflate;
            if (viewInflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("footerView");
                viewInflate = null;
            }
            viewInflate.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    AppDetailFragment.m820initEvent$lambda2$lambda0(this.f$0, view);
                }
            });
            swipeRecyclerView.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public final void onItemClick(View view, int i) {
                    AppDetailFragment.m821initEvent$lambda2$lambda1(this.f$0, view, i);
                }
            });
        }
        SwipeRecyclerView swipeRecyclerView2 = (SwipeRecyclerView) _$_findCachedViewById(R.id.rv_control_rule_list);
        if (swipeRecyclerView2 != null) {
            swipeRecyclerView2.setAdapter(getAdapter());
        }
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_add_control);
        if (frameLayout != null) {
            ViewExtKt.onClick(frameLayout, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    AppDetailFragment.this.skip(true, true, null);
                }
            });
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.switchButton);
        if (imageView != null) {
            ViewExtKt.onClick(imageView, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    AppDetailViewModel appDetailViewModel;
                    Intrinsics.checkNotNullParameter(view, "it");
                    AppDetailViewModel appDetailViewModel2 = AppDetailFragment.this.viewModel;
                    if (appDetailViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        appDetailViewModel2 = null;
                    }
                    AppDetailBean appDetailBean = (AppDetailBean) LiveDataExtKt.get(appDetailViewModel2.getAppDetailInfo());
                    if (appDetailBean == null) {
                        return;
                    }
                    PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = appDetailBean.getTeacherAuthResponse();
                    if (teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getConfigSwitchEnabled(), (Object) false) : false) {
                        AppDetailFragment.this.showToast("暂无权限");
                        return;
                    }
                    int i = AppDetailFragment.this.controlStatus;
                    if (i == ControlStatus.PAUSE_CONTROL.getValue() || i == ControlStatus.OPEN_CONTROL.getValue()) {
                        OtherUtils otherUtils = OtherUtils.INSTANCE;
                        FragmentActivity activity = AppDetailFragment.this.getActivity();
                        ConstraintLayout constraintLayout = (ConstraintLayout) AppDetailFragment.this._$_findCachedViewById(R.id.root_view);
                        String str = AppDetailFragment.this.appPackageName;
                        otherUtils.showRelievePopWindow(activity, constraintLayout, str != null ? str : "", AppDetailFragment.this);
                        return;
                    }
                    if (i == ControlStatus.CLOSE_CONTROL.getValue()) {
                        AppDetailViewModel appDetailViewModel3 = AppDetailFragment.this.viewModel;
                        if (appDetailViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            appDetailViewModel = null;
                        } else {
                            appDetailViewModel = appDetailViewModel3;
                        }
                        Long l = AppDetailFragment.this.classId;
                        long jLongValue = l != null ? l.longValue() : 0L;
                        String str2 = AppDetailFragment.this.appPackageName;
                        appDetailViewModel.requestChangeControlSwitchState(jLongValue, str2 == null ? "" : str2, ControlStatus.OPEN_CONTROL.getValue(), null);
                    }
                }
            });
        }
    }

    private static final void m820initEvent$lambda2$lambda0(AppDetailFragment appDetailFragment, View view) {
        Intrinsics.checkNotNullParameter(appDetailFragment, "this$0");
        appDetailFragment.skip(true, false, null);
    }

    private static final void m821initEvent$lambda2$lambda1(AppDetailFragment appDetailFragment, View view, int i) {
        Intrinsics.checkNotNullParameter(appDetailFragment, "this$0");
        appDetailFragment.skip(false, false, appDetailFragment.getAdapter().getDataList().get(i));
    }

    private final void initObserve() {
        AppDetailViewModel appDetailViewModel = this.viewModel;
        AppDetailViewModel appDetailViewModel2 = null;
        if (appDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appDetailViewModel = null;
        }
        appDetailViewModel.getAppDetailInfo().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppDetailFragment.m822initObserve$lambda3(this.f$0, (AppDetailBean) obj);
            }
        });
        AppDetailViewModel appDetailViewModel3 = this.viewModel;
        if (appDetailViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            appDetailViewModel2 = appDetailViewModel3;
        }
        appDetailViewModel2.getChangeStatusResponse().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppDetailFragment.m823initObserve$lambda6(this.f$0, (ControlSwitchResponse) obj);
            }
        });
    }

    private static final void m822initObserve$lambda3(AppDetailFragment appDetailFragment, AppDetailBean appDetailBean) {
        Intrinsics.checkNotNullParameter(appDetailFragment, "this$0");
        Intrinsics.checkNotNullExpressionValue(appDetailBean, "appDetail");
        appDetailFragment.dealView(appDetailBean);
    }

    private static final void m823initObserve$lambda6(AppDetailFragment appDetailFragment, ControlSwitchResponse controlSwitchResponse) {
        Intrinsics.checkNotNullParameter(appDetailFragment, "this$0");
        Integer status = controlSwitchResponse.getStatus();
        if (status != null) {
            appDetailFragment.controlStatus = status.intValue();
        }
        Long disableUntil = controlSwitchResponse.getDisableUntil();
        if (disableUntil != null) {
            appDetailFragment.disableUntil = Long.valueOf(disableUntil.longValue());
        }
        appDetailFragment.updateControlStatus();
    }

    private final void initView() {
    }

    private final void skip(boolean isNewAdd, boolean isHaveEveryDay, AppDetailBean.Configs clickItem) {
        ArrayList<Integer> hasCheckDays;
        AppDetailViewModel appDetailViewModel = this.viewModel;
        if (appDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appDetailViewModel = null;
        }
        AppDetailBean appDetailBean = (AppDetailBean) LiveDataExtKt.get(appDetailViewModel.getAppDetailInfo());
        if (appDetailBean == null) {
            return;
        }
        PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = appDetailBean.getTeacherAuthResponse();
        if (!(teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getConfigEditEnabled(), (Object) true) : false)) {
            showToast("暂无权限");
            return;
        }
        AppDetailViewModel appDetailViewModel2 = this.viewModel;
        if (appDetailViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appDetailViewModel2 = null;
        }
        ArrayList<Integer> disableDays = appDetailViewModel2.getDisableDays(getAdapter().getDataList());
        String configId = clickItem != null ? clickItem.getConfigId() : null;
        if (clickItem == null) {
            hasCheckDays = new ArrayList<>();
        } else {
            AppDetailViewModel appDetailViewModel3 = this.viewModel;
            if (appDetailViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                appDetailViewModel3 = null;
            }
            hasCheckDays = appDetailViewModel3.getHasCheckDays(clickItem);
        }
        ArrayList<Integer> arrayList = hasCheckDays;
        if (!isNewAdd) {
            disableDays.removeAll(arrayList);
        }
        ControlRuleAct.Companion companion = ControlRuleAct.INSTANCE;
        FragmentActivity activity = getActivity();
        String str = this.appPackageName;
        Long l = this.classId;
        AppDetailViewModel appDetailViewModel4 = this.viewModel;
        if (appDetailViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appDetailViewModel4 = null;
        }
        companion.toAddEditRuleAct(activity, isNewAdd, isHaveEveryDay, disableDays, arrayList, configId, str, l, appDetailViewModel4.getPeriodJson(clickItem != null ? clickItem.getPeriods() : null));
    }

    private final void updateControlStatus() {
        String des;
        String des2;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_control_status);
        int i = this.controlStatus;
        if (i == ControlStatus.OPEN_CONTROL.getValue()) {
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.switchButton);
            if (imageView != null) {
                imageView.setSelected(true);
            }
            des = ControlStatus.OPEN_CONTROL.getDes();
        } else if (i == ControlStatus.CLOSE_CONTROL.getValue()) {
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.switchButton);
            if (imageView2 != null) {
                imageView2.setSelected(false);
            }
            Long l = this.disableUntil;
            if (l != null) {
                des2 = ControlStatus.PAUSE_CONTROL.getDes() + (char) 33267 + DateExtKt.toCloseTemporaryText(l.longValue());
            } else {
                des2 = ControlStatus.CLOSE_CONTROL.getDes();
            }
            des = des2;
        }
        textView.setText(des);
    }

    private final void updateFooter(Boolean auth) {
        Iterator<T> it = getAdapter().getDataList().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((AppDetailBean.Configs) it.next()).getDays().size();
        }
        View view = null;
        if (!(size < 7) || !Intrinsics.areEqual((Object) auth, (Object) true)) {
            SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) _$_findCachedViewById(R.id.rv_control_rule_list);
            View view2 = this.footerView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("footerView");
            } else {
                view = view2;
            }
            swipeRecyclerView.removeFooterView(view);
            return;
        }
        SwipeRecyclerView swipeRecyclerView2 = (SwipeRecyclerView) _$_findCachedViewById(R.id.rv_control_rule_list);
        View view3 = this.footerView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("footerView");
            view3 = null;
        }
        swipeRecyclerView2.removeFooterView(view3);
        SwipeRecyclerView swipeRecyclerView3 = (SwipeRecyclerView) _$_findCachedViewById(R.id.rv_control_rule_list);
        View view4 = this.footerView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("footerView");
        } else {
            view = view4;
        }
        swipeRecyclerView3.addFooterView(view);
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
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == -1) {
            AppDetailViewModel appDetailViewModel = this.viewModel;
            if (appDetailViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                appDetailViewModel = null;
            }
            Long l = this.classId;
            long jLongValue = l != null ? l.longValue() : 0L;
            String str = this.appPackageName;
            if (str == null) {
                str = "";
            }
            appDetailViewModel.loadAppDetailInfo(jLongValue, str);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.viewModel = (AppDetailViewModel) ViewModelFactoryKt.obtainViewModel(this, AppDetailViewModel.class);
        return inflater.inflate(R.layout.app_detail_fragment, container, false);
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
        dealIntent();
        initView();
        initEvent();
        initObserve();
        AppDetailViewModel appDetailViewModel = this.viewModel;
        if (appDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appDetailViewModel = null;
        }
        Long l = this.classId;
        long jLongValue = l != null ? l.longValue() : 0L;
        String str = this.appPackageName;
        if (str == null) {
            str = "";
        }
        appDetailViewModel.loadAppDetailInfo(jLongValue, str);
    }

    @Override
    public void switchStateCallback(String packageName, ControlStatus status, Long disableUntil) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(status, "status");
        AppDetailViewModel appDetailViewModel = this.viewModel;
        if (appDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appDetailViewModel = null;
        }
        AppDetailViewModel appDetailViewModel2 = appDetailViewModel;
        Long l = this.classId;
        appDetailViewModel2.requestChangeControlSwitchState(l != null ? l.longValue() : 0L, packageName, status.getValue(), disableUntil);
    }
}
