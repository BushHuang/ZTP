package com.xuehai.launcher.control.v2.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.xuehai.launcher.common.adapter.OnItemClickListener;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.ClassModeConfigResponse;
import com.xuehai.launcher.common.data.entity.ControlPolicy;
import com.xuehai.launcher.common.data.entity.ControlSwitchResponse;
import com.xuehai.launcher.common.data.entity.HolidaySwitchState;
import com.xuehai.launcher.common.data.entity.PackageListInfoEntity;
import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.pop.PopUtil;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.PackageControlAdapter;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.control.v2.ui.AppDetailActivity;
import com.xuehai.launcher.control.v2.ui.ControlModifyRecordAct;
import com.xuehai.launcher.control.v2.ui.SchoolControlDetailActivity;
import com.xuehai.launcher.control.v2.utils.DateTimeUtils;
import com.xuehai.launcher.control.v2.utils.OtherUtils;
import com.xuehai.launcher.control.v2.utils.RelieveCallback;
import com.xuehai.launcher.control.v2.utils.SelectControlTimeDialog;
import com.xuehai.launcher.control.v2.viewmodel.PackageListViewModel;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.VMStore;
import com.xuehai.launcher.data.util.ext.ViewModelFactory;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 S2\u00020\u00012\u00020\u0002:\u0001SB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u000203H\u0002J\b\u00107\u001a\u000203H\u0002J\b\u00108\u001a\u000203H\u0002J\b\u00109\u001a\u000203H\u0002J\b\u0010:\u001a\u000203H\u0002J\"\u0010;\u001a\u0002032\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020=2\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J&\u0010A\u001a\u0004\u0018\u00010\r2\u0006\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010GH\u0016J'\u0010H\u001a\u0002032\u0006\u0010I\u001a\u00020\u00042\u0006\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010MJ!\u0010N\u001a\u0002032\b\u0010J\u001a\u0004\u0018\u00010=2\b\u0010L\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010OJ\u0012\u0010P\u001a\u0002032\b\u0010Q\u001a\u0004\u0018\u00010RH\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b.\u0010/¨\u0006T"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/PackageListControlFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "Lcom/xuehai/launcher/control/v2/utils/RelieveCallback;", "viewModelScopeName", "", "(Ljava/lang/String;)V", "adapter", "Lcom/xuehai/launcher/control/v2/adapter/PackageControlAdapter;", "classId", "", "Ljava/lang/Long;", "className", "ivAppTip", "Landroid/view/View;", "ivContentMore", "Landroid/widget/ImageView;", "ivCurfewSwitch", "ivCurfewsTip", "ivHolidaySwitch", "llContentMore", "Landroid/widget/LinearLayout;", "llControl", "llHoliday", "llRecord", "refreshLayout", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "rlCurfews", "Landroid/widget/RelativeLayout;", "rootView", "rvContent", "Landroidx/recyclerview/widget/RecyclerView;", "schoolControl", "schoolControlRoot", "schoolControlSwitch", "schoolControlSwitchRoot", "schoolControlSwitchState", "Landroid/widget/TextView;", "schoolControlTip", "schoolHolidayRoot", "schoolHolidaySwitch", "tvContentMore", "tvControlCurfewTime", "tvCurfewControlStatus", "tvRecord", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/PackageListViewModel;", "getViewModel", "()Lcom/xuehai/launcher/control/v2/viewmodel/PackageListViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "dealData", "", "pageInfo", "Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity;", "dealIntent", "initData", "initEvent", "initObserve", "initView", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "switchStateCallback", "packageName", "status", "Lcom/xuehai/launcher/control/v2/data/ControlStatus;", "disableUntil", "(Ljava/lang/String;Lcom/xuehai/launcher/control/v2/data/ControlStatus;Ljava/lang/Long;)V", "updateCurfewsState", "(Ljava/lang/Integer;Ljava/lang/Long;)V", "updateSchoolControl", "classModeConfigResponse", "Lcom/xuehai/launcher/common/data/entity/ClassModeConfigResponse;", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PackageListControlFragment extends AbsFragment implements RelieveCallback {
    public static final String CLASS_ID = "class_id";
    public static final String CLASS_NAME = "class_name";

    public static final Companion INSTANCE = new Companion(null);
    public static final int PACKAGE_CONTROL_REQUEST_CODE = 1003;
    public Map<Integer, View> _$_findViewCache;
    private PackageControlAdapter adapter;
    private Long classId;
    private String className;
    private View ivAppTip;
    private ImageView ivContentMore;
    private ImageView ivCurfewSwitch;
    private ImageView ivCurfewsTip;
    private ImageView ivHolidaySwitch;
    private LinearLayout llContentMore;
    private LinearLayout llControl;
    private LinearLayout llHoliday;
    private LinearLayout llRecord;
    private SwipeRefreshLayout refreshLayout;
    private RelativeLayout rlCurfews;
    private View rootView;
    private RecyclerView rvContent;
    private LinearLayout schoolControl;
    private LinearLayout schoolControlRoot;
    private ImageView schoolControlSwitch;
    private LinearLayout schoolControlSwitchRoot;
    private TextView schoolControlSwitchState;
    private View schoolControlTip;
    private LinearLayout schoolHolidayRoot;
    private ImageView schoolHolidaySwitch;
    private TextView tvContentMore;
    private TextView tvControlCurfewTime;
    private TextView tvCurfewControlStatus;
    private TextView tvRecord;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/PackageListControlFragment$Companion;", "", "()V", "CLASS_ID", "", "CLASS_NAME", "PACKAGE_CONTROL_REQUEST_CODE", "", "newInstance", "Lcom/xuehai/launcher/control/v2/ui/fragment/PackageListControlFragment;", "classId", "", "className", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PackageListControlFragment newInstance(long classId, String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            Bundle bundle = new Bundle();
            bundle.putLong("class_id", classId);
            bundle.putString("class_name", className);
            PackageListControlFragment packageListControlFragment = new PackageListControlFragment("control_classes_" + classId);
            packageListControlFragment.setArguments(bundle);
            return packageListControlFragment;
        }
    }

    public PackageListControlFragment(String str) {
        final VMStore vMStore;
        Intrinsics.checkNotNullParameter(str, "viewModelScopeName");
        this._$_findViewCache = new LinkedHashMap();
        final PackageListControlFragment packageListControlFragment = this;
        final ViewModelFactory viewModelFactoryObtainViewModelFactory = ViewModelFactoryKt.obtainViewModelFactory();
        if (AppCompatActivityExtKt.getVMStores().keySet().contains(str)) {
            VMStore vMStore2 = AppCompatActivityExtKt.getVMStores().get(str);
            Intrinsics.checkNotNull(vMStore2);
            vMStore = vMStore2;
        } else {
            VMStore vMStore3 = new VMStore();
            AppCompatActivityExtKt.getVMStores().put(str, vMStore3);
            vMStore = vMStore3;
        }
        vMStore.register(packageListControlFragment);
        this.viewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return packageListControlFragment.getActivity();
            }
        }, Reflection.getOrCreateKotlinClass(PackageListViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                return vMStore.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory factory = viewModelFactoryObtainViewModelFactory;
                return factory == null ? new ViewModelProvider.NewInstanceFactory() : factory;
            }
        });
    }

    private final void dealData(PackageListInfoEntity pageInfo) {
        PackageControlAdapter packageControlAdapter = this.adapter;
        if (packageControlAdapter != null) {
            packageControlAdapter.setDataList(pageInfo.getApps());
        }
        List<PackageListInfoEntity.AppsBean> apps = pageInfo.getApps();
        boolean z = (apps != null ? apps.size() : 0) > PackageControlAdapter.INSTANCE.getLimit();
        LinearLayout linearLayout = this.llContentMore;
        if (linearLayout != null) {
            ViewExtKt.showView(linearLayout, Boolean.valueOf(z));
        }
        LinearLayout linearLayout2 = this.llRecord;
        if (linearLayout2 != null) {
            ViewExtKt.showView(linearLayout2, Boolean.valueOf(pageInfo.getLastTraceResponse() != null));
        }
        PackageListInfoEntity.LastTraceResponseBean lastTraceResponse = pageInfo.getLastTraceResponse();
        if (lastTraceResponse != null) {
            if (lastTraceResponse.getLastTime() == null && lastTraceResponse.getUserName() == null) {
                LinearLayout linearLayout3 = this.llRecord;
                if (linearLayout3 != null) {
                    ViewExtKt.showView(linearLayout3, false);
                }
            } else {
                LinearLayout linearLayout4 = this.llRecord;
                if (linearLayout4 != null) {
                    ViewExtKt.showView(linearLayout4, true);
                }
                String str = "最近修改: " + lastTraceResponse.getLastTime() + ' ' + lastTraceResponse.getUserName();
                TextView textView = this.tvRecord;
                if (textView != null) {
                    textView.setText(str);
                }
            }
        }
        ImageView imageView = this.ivHolidaySwitch;
        if (imageView != null) {
            Boolean autoDisableHolidayControl = pageInfo.getAutoDisableHolidayControl();
            imageView.setSelected(autoDisableHolidayControl != null ? autoDisableHolidayControl.booleanValue() : false);
        }
        PackageListInfoEntity.ClassCurfewResponseBean classCurfewResponse = pageInfo.getClassCurfewResponse();
        if (classCurfewResponse != null) {
            updateCurfewsState(classCurfewResponse.getStatus(), classCurfewResponse.getDisableUntil());
            if (classCurfewResponse.getStart() == null || classCurfewResponse.getEnd() == null) {
                TextView textView2 = this.tvControlCurfewTime;
                if (textView2 == null) {
                    return;
                }
                textView2.setText("");
                return;
            }
            StringBuilder sb = new StringBuilder();
            DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
            Long start = classCurfewResponse.getStart();
            sb.append(dateTimeUtils.transformDateTextToHHmm(start != null ? start.longValue() : 0L));
            sb.append('-');
            DateTimeUtils dateTimeUtils2 = DateTimeUtils.INSTANCE;
            Long end = classCurfewResponse.getEnd();
            sb.append(dateTimeUtils2.transformDateTextToHHmm(end != null ? end.longValue() : 0L));
            String string = sb.toString();
            TextView textView3 = this.tvControlCurfewTime;
            if (textView3 == null) {
                return;
            }
            textView3.setText(string);
        }
    }

    private final void dealIntent() {
        Bundle arguments = getArguments();
        this.classId = arguments != null ? Long.valueOf(arguments.getLong("class_id")) : null;
        Bundle arguments2 = getArguments();
        this.className = arguments2 != null ? arguments2.getString("class_name") : null;
        getViewModel().setClassId(this.classId);
    }

    private final PackageListViewModel getViewModel() {
        return (PackageListViewModel) this.viewModel.getValue();
    }

    private final void initData() {
        getViewModel().loadPackageInfo();
    }

    private final void initEvent() {
        PackageControlAdapter packageControlAdapter = this.adapter;
        if (packageControlAdapter != null) {
            packageControlAdapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public final void onItemClick(View view, Object obj, int i) {
                    PackageListControlFragment.m831initEvent$lambda1$lambda0(this.f$0, view, (PackageListInfoEntity.AppsBean) obj, i);
                }
            });
        }
        LinearLayout linearLayout = this.llRecord;
        if (linearLayout != null) {
            ViewExtKt.onClick(linearLayout, new Function1<View, Unit>() {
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
                    FragmentActivity activity = PackageListControlFragment.this.getActivity();
                    if (activity != null) {
                        PackageListControlFragment packageListControlFragment = PackageListControlFragment.this;
                        ControlModifyRecordAct.Companion companion = ControlModifyRecordAct.INSTANCE;
                        FragmentActivity fragmentActivity = activity;
                        Long l = packageListControlFragment.classId;
                        companion.startActivity(fragmentActivity, l != null ? l.longValue() : 0L, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
                    }
                }
            });
        }
        LinearLayout linearLayout2 = this.schoolControlRoot;
        if (linearLayout2 != null) {
            ViewExtKt.onClick(linearLayout2, new Function1<View, Unit>() {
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
                    SchoolControlDetailActivity.Companion companion = SchoolControlDetailActivity.INSTANCE;
                    Context contextRequireContext = PackageListControlFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                    Long l = PackageListControlFragment.this.classId;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    String str = PackageListControlFragment.this.className;
                    if (str == null) {
                        str = "";
                    }
                    companion.launch(contextRequireContext, jLongValue, str);
                }
            });
        }
        LinearLayout linearLayout3 = this.schoolControl;
        if (linearLayout3 != null) {
            ViewExtKt.onClick(linearLayout3, new Function1<View, Unit>() {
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
                    View view2 = PackageListControlFragment.this.schoolControlTip;
                    if (view2 != null) {
                        PopUtil.INSTANCE.getControlV2Explain(view2, PopUtil.INSTANCE.getCONTROL_V2_SCHOOL_EXPLAIN(), true);
                    }
                }
            });
        }
        ImageView imageView = this.schoolControlSwitch;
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
                    ClassModeConfigResponse classModeConfigResponse;
                    Intrinsics.checkNotNullParameter(view, "it");
                    PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(PackageListControlFragment.this.getViewModel().getPageInfo());
                    if (packageListInfoEntity == null || (classModeConfigResponse = packageListInfoEntity.getClassModeConfigResponse()) == null) {
                        return;
                    }
                    PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = packageListInfoEntity.getTeacherAuthResponse();
                    if (!(teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getSchoolModeSwitchEnabled(), (Object) true) : false)) {
                        PackageListControlFragment.this.showToast("暂无权限");
                        return;
                    }
                    if (Intrinsics.areEqual((Object) classModeConfigResponse.getLocked(), (Object) false)) {
                        PackageListControlFragment.this.getViewModel().requestSchoolControlState(true, null, ControlStatus.OPEN_CONTROL);
                        return;
                    }
                    OtherUtils otherUtils = OtherUtils.INSTANCE;
                    Context context = PackageListControlFragment.this.getContext();
                    View view2 = PackageListControlFragment.this.rootView;
                    final PackageListControlFragment packageListControlFragment = PackageListControlFragment.this;
                    otherUtils.showRelievePopWindow(context, view2, "", new RelieveCallback() {
                        @Override
                        public void switchStateCallback(String packageName, ControlStatus status, Long disableUntil) {
                            Intrinsics.checkNotNullParameter(packageName, "packageName");
                            Intrinsics.checkNotNullParameter(status, "status");
                            if (status == ControlStatus.OPEN_CONTROL) {
                                status = ControlStatus.PAUSE_CONTROL;
                            }
                            packageListControlFragment.getViewModel().requestSchoolControlState(false, disableUntil, status);
                        }
                    });
                }
            });
        }
        LinearLayout linearLayout4 = this.schoolHolidayRoot;
        if (linearLayout4 != null) {
            ViewExtKt.onClick(linearLayout4, new Function1<View, Unit>() {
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
                    PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(PackageListControlFragment.this.getViewModel().getPageInfo());
                    if (packageListInfoEntity == null) {
                        return;
                    }
                    PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = packageListInfoEntity.getTeacherAuthResponse();
                    if (!(teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getSchoolModeEditEnabled(), (Object) true) : false)) {
                        PackageListControlFragment.this.showToast("暂无权限");
                        return;
                    }
                    PackageListViewModel viewModel = PackageListControlFragment.this.getViewModel();
                    ImageView imageView2 = PackageListControlFragment.this.schoolHolidaySwitch;
                    viewModel.requestSchoolControlHolidayState(true ^ (imageView2 != null ? imageView2.isSelected() : false));
                }
            });
        }
        LinearLayout linearLayout5 = this.llControl;
        if (linearLayout5 != null) {
            ViewExtKt.onClick(linearLayout5, new Function1<View, Unit>() {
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
                    View view2 = PackageListControlFragment.this.ivAppTip;
                    if (view2 != null) {
                        PopUtil.INSTANCE.getControlV2Explain(view2, PopUtil.INSTANCE.getCONTROL_V2_EXPLAIN(), true);
                    }
                }
            });
        }
        ImageView imageView2 = this.ivCurfewsTip;
        if (imageView2 != null) {
            ViewExtKt.onClick(imageView2, new Function1<View, Unit>() {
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
                    RelativeLayout relativeLayout = PackageListControlFragment.this.rlCurfews;
                    if (relativeLayout != null) {
                        PopUtil.INSTANCE.getControlV2Explain(relativeLayout, PopUtil.INSTANCE.getCONTROL_V2_CURFEW(), false);
                    }
                }
            });
        }
        SwipeRefreshLayout swipeRefreshLayout = this.refreshLayout;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public final void onRefresh() {
                    PackageListControlFragment.m832initEvent$lambda2(this.f$0);
                }
            });
        }
        LinearLayout linearLayout6 = this.llContentMore;
        if (linearLayout6 != null) {
            ViewExtKt.onClick(linearLayout6, new Function1<View, Unit>() {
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
                    PackageControlAdapter packageControlAdapter2 = PackageListControlFragment.this.adapter;
                    if (packageControlAdapter2 != null) {
                        packageControlAdapter2.changeLoadMore();
                    }
                    TextView textView = PackageListControlFragment.this.tvContentMore;
                    if (textView != null) {
                        PackageControlAdapter packageControlAdapter3 = PackageListControlFragment.this.adapter;
                        textView.setText(packageControlAdapter3 != null && packageControlAdapter3.getLoadMore() ? "收起" : "查看更多");
                    }
                    ImageView imageView3 = PackageListControlFragment.this.ivContentMore;
                    if (imageView3 != null) {
                        PackageControlAdapter packageControlAdapter4 = PackageListControlFragment.this.adapter;
                        imageView3.setImageResource(packageControlAdapter4 != null && packageControlAdapter4.getLoadMore() ? R.mipmap.fold_icon : R.mipmap.unfold_icon);
                    }
                }
            });
        }
        RelativeLayout relativeLayout = this.rlCurfews;
        if (relativeLayout != null) {
            ViewExtKt.onClick(relativeLayout, new Function1<View, Unit>() {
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
                    PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(PackageListControlFragment.this.getViewModel().getPageInfo());
                    if (packageListInfoEntity == null) {
                        return;
                    }
                    PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = packageListInfoEntity.getTeacherAuthResponse();
                    if (teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getCurfewEditEnabled(), (Object) true) : false) {
                        PackageListControlFragment.this.getViewModel().reqControlPolicy();
                    } else {
                        PackageListControlFragment.this.showToast("暂无权限");
                    }
                }
            });
        }
        ImageView imageView3 = this.ivCurfewSwitch;
        if (imageView3 != null) {
            ViewExtKt.onClick(imageView3, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    PackageListInfoEntity.ClassCurfewResponseBean classCurfewResponse;
                    Intrinsics.checkNotNullParameter(view, "it");
                    PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(PackageListControlFragment.this.getViewModel().getPageInfo());
                    if (packageListInfoEntity == null || (classCurfewResponse = packageListInfoEntity.getClassCurfewResponse()) == null) {
                        return;
                    }
                    PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = packageListInfoEntity.getTeacherAuthResponse();
                    if (!(teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getCurfewSwitchEnabled(), (Object) true) : false)) {
                        PackageListControlFragment.this.showToast("暂无权限");
                        return;
                    }
                    Integer status = classCurfewResponse.getStatus();
                    int value = ControlStatus.CLOSE_CONTROL.getValue();
                    if (status != null && status.intValue() == value) {
                        PackageListControlFragment.this.getViewModel().requestChangeCurfewsState(null, ControlStatus.OPEN_CONTROL.getValue());
                        return;
                    }
                    OtherUtils otherUtils = OtherUtils.INSTANCE;
                    Context context = PackageListControlFragment.this.getContext();
                    View view2 = PackageListControlFragment.this.rootView;
                    final PackageListControlFragment packageListControlFragment = PackageListControlFragment.this;
                    otherUtils.showRelievePopWindow(context, view2, "", new RelieveCallback() {
                        @Override
                        public void switchStateCallback(String packageName, ControlStatus status2, Long disableUntil) {
                            Intrinsics.checkNotNullParameter(packageName, "packageName");
                            Intrinsics.checkNotNullParameter(status2, "status");
                            packageListControlFragment.getViewModel().requestChangeCurfewsState(disableUntil, status2.getValue());
                        }
                    });
                }
            });
        }
        LinearLayout linearLayout7 = this.llHoliday;
        if (linearLayout7 != null) {
            ViewExtKt.onClick(linearLayout7, new Function1<View, Unit>() {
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
                    PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(PackageListControlFragment.this.getViewModel().getPageInfo());
                    if (packageListInfoEntity == null) {
                        return;
                    }
                    PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = packageListInfoEntity.getTeacherAuthResponse();
                    if (!(teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getConfigEditEnabled(), (Object) true) : false)) {
                        PackageListControlFragment.this.showToast("暂无权限");
                        return;
                    }
                    PackageListViewModel viewModel = PackageListControlFragment.this.getViewModel();
                    ImageView imageView4 = PackageListControlFragment.this.ivHolidaySwitch;
                    viewModel.requestPkgChangeHolidayState(true ^ (imageView4 != null ? imageView4.isSelected() : false));
                }
            });
        }
    }

    private static final void m831initEvent$lambda1$lambda0(PackageListControlFragment packageListControlFragment, View view, PackageListInfoEntity.AppsBean appsBean, int i) {
        String packageName;
        String appName;
        String packageName2;
        String packageName3;
        Intrinsics.checkNotNullParameter(packageListControlFragment, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(appsBean, "value");
        String str = "";
        if (view.getId() != R.id.ivSwitch) {
            AppDetailActivity.Companion companion = AppDetailActivity.INSTANCE;
            PackageListControlFragment packageListControlFragment2 = packageListControlFragment;
            Long l = packageListControlFragment.classId;
            long jLongValue = l != null ? l.longValue() : 0L;
            String str2 = packageListControlFragment.className;
            String str3 = str2 == null ? "" : str2;
            PackageListInfoEntity.AppsBean.AppDetailDTOBean appDetailDTO = appsBean.getAppDetailDTO();
            String str4 = (appDetailDTO == null || (appName = appDetailDTO.getAppName()) == null) ? "" : appName;
            PackageListInfoEntity.AppsBean.AppDetailDTOBean appDetailDTO2 = appsBean.getAppDetailDTO();
            companion.startActivity(packageListControlFragment2, jLongValue, str3, str4, (appDetailDTO2 == null || (packageName = appDetailDTO2.getPackageName()) == null) ? "" : packageName);
            return;
        }
        PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(packageListControlFragment.getViewModel().getPageInfo());
        if (packageListInfoEntity == null) {
            return;
        }
        PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = packageListInfoEntity.getTeacherAuthResponse();
        boolean z = false;
        if (teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getConfigSwitchEnabled(), (Object) false) : false) {
            packageListControlFragment.showToast("暂无权限");
            return;
        }
        Integer status = appsBean.getStatus();
        int value = ControlStatus.PAUSE_CONTROL.getValue();
        if (status != null && status.intValue() == value) {
            z = true;
        } else {
            int value2 = ControlStatus.OPEN_CONTROL.getValue();
            if (status != null && status.intValue() == value2) {
            }
        }
        if (z) {
            OtherUtils otherUtils = OtherUtils.INSTANCE;
            FragmentActivity activity = packageListControlFragment.getActivity();
            View view2 = packageListControlFragment.rootView;
            PackageListInfoEntity.AppsBean.AppDetailDTOBean appDetailDTO3 = appsBean.getAppDetailDTO();
            if (appDetailDTO3 != null && (packageName3 = appDetailDTO3.getPackageName()) != null) {
                str = packageName3;
            }
            otherUtils.showRelievePopWindow(activity, view2, str, packageListControlFragment);
            return;
        }
        int value3 = ControlStatus.CLOSE_CONTROL.getValue();
        if (status != null && status.intValue() == value3) {
            PackageListViewModel viewModel = packageListControlFragment.getViewModel();
            PackageListInfoEntity.AppsBean.AppDetailDTOBean appDetailDTO4 = appsBean.getAppDetailDTO();
            if (appDetailDTO4 != null && (packageName2 = appDetailDTO4.getPackageName()) != null) {
                str = packageName2;
            }
            viewModel.requestChangeControlSwitchState(str, ControlStatus.OPEN_CONTROL.getValue(), null);
        }
    }

    private static final void m832initEvent$lambda2(PackageListControlFragment packageListControlFragment) {
        Intrinsics.checkNotNullParameter(packageListControlFragment, "this$0");
        packageListControlFragment.getViewModel().loadPackageInfo();
    }

    private final void initObserve() {
        getViewModel().getPageInfo().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PackageListControlFragment.m836initObserve$lambda3(this.f$0, (PackageListInfoEntity) obj);
            }
        });
        getViewModel().getClassModeConfigResponse().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PackageListControlFragment.m837initObserve$lambda4(this.f$0, (ClassModeConfigResponse) obj);
            }
        });
        getViewModel().getRefreshFlag().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PackageListControlFragment.m838initObserve$lambda5(this.f$0, (Boolean) obj);
            }
        });
        getViewModel().getChangeStateResponse().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PackageListControlFragment.m839initObserve$lambda7(this.f$0, (ControlSwitchResponse) obj);
            }
        });
        getViewModel().getChangeCurfewStateResponse().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PackageListControlFragment.m840initObserve$lambda9(this.f$0, (ControlSwitchResponse) obj);
            }
        });
        getViewModel().getHolidaySwitchState().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PackageListControlFragment.m833initObserve$lambda10(this.f$0, (HolidaySwitchState) obj);
            }
        });
        getViewModel().getCurfewTimePair().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PackageListControlFragment.m834initObserve$lambda11(this.f$0, (Pair) obj);
            }
        });
        getViewModel().getCurfewTimeRange().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PackageListControlFragment.m835initObserve$lambda12(this.f$0, (ControlPolicy.CurfewTimeRange) obj);
            }
        });
    }

    private static final void m833initObserve$lambda10(PackageListControlFragment packageListControlFragment, HolidaySwitchState holidaySwitchState) {
        Intrinsics.checkNotNullParameter(packageListControlFragment, "this$0");
        ImageView imageView = packageListControlFragment.ivHolidaySwitch;
        if (imageView == null) {
            return;
        }
        Boolean autoCancel = holidaySwitchState.getAutoCancel();
        imageView.setSelected(autoCancel != null ? autoCancel.booleanValue() : false);
    }

    private static final void m834initObserve$lambda11(PackageListControlFragment packageListControlFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(packageListControlFragment, "this$0");
        String str = DateTimeUtils.INSTANCE.transformDateTextToHHmm(((Number) pair.getFirst()).longValue()) + '-' + DateTimeUtils.INSTANCE.transformDateTextToHHmm(((Number) pair.getSecond()).longValue());
        TextView textView = packageListControlFragment.tvControlCurfewTime;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    private static final void m835initObserve$lambda12(final PackageListControlFragment packageListControlFragment, ControlPolicy.CurfewTimeRange curfewTimeRange) {
        PackageListInfoEntity.ClassCurfewResponseBean classCurfewResponse;
        Intrinsics.checkNotNullParameter(packageListControlFragment, "this$0");
        PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(packageListControlFragment.getViewModel().getPageInfo());
        if (packageListInfoEntity == null || (classCurfewResponse = packageListInfoEntity.getClassCurfewResponse()) == null) {
            return;
        }
        SelectControlTimeDialog.Companion companion = SelectControlTimeDialog.INSTANCE;
        Long start = classCurfewResponse.getStart();
        long jLongValue = start != null ? start.longValue() : 0L;
        Long end = classCurfewResponse.getEnd();
        SelectControlTimeDialog selectControlTimeDialogNewInstance = companion.newInstance("夜禁时段", jLongValue, end != null ? end.longValue() : 0L, curfewTimeRange.getBeginTime(), curfewTimeRange.getEndTime(), new SelectControlTimeDialog.IOnCallbackSelectTime() {
            @Override
            public void callbackTime(long startTime, long endTime) {
                if (startTime > endTime) {
                    endTime += 86400000;
                }
                this.this$0.getViewModel().requestChangeCurfewsTime(startTime, endTime);
            }
        });
        selectControlTimeDialogNewInstance.setCheckTimeRange(false);
        selectControlTimeDialogNewInstance.show(packageListControlFragment.getFragmentManager());
    }

    private static final void m836initObserve$lambda3(PackageListControlFragment packageListControlFragment, PackageListInfoEntity packageListInfoEntity) {
        Intrinsics.checkNotNullParameter(packageListControlFragment, "this$0");
        Intrinsics.checkNotNullExpressionValue(packageListInfoEntity, "pageInfo");
        packageListControlFragment.dealData(packageListInfoEntity);
    }

    private static final void m837initObserve$lambda4(PackageListControlFragment packageListControlFragment, ClassModeConfigResponse classModeConfigResponse) {
        Intrinsics.checkNotNullParameter(packageListControlFragment, "this$0");
        packageListControlFragment.updateSchoolControl(classModeConfigResponse);
    }

    private static final void m838initObserve$lambda5(PackageListControlFragment packageListControlFragment, Boolean bool) {
        Intrinsics.checkNotNullParameter(packageListControlFragment, "this$0");
        SwipeRefreshLayout swipeRefreshLayout = packageListControlFragment.refreshLayout;
        if (swipeRefreshLayout == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(bool, "it");
        swipeRefreshLayout.setRefreshing(bool.booleanValue());
    }

    private static final void m839initObserve$lambda7(PackageListControlFragment packageListControlFragment, ControlSwitchResponse controlSwitchResponse) {
        List<PackageListInfoEntity.AppsBean> dataList;
        Intrinsics.checkNotNullParameter(packageListControlFragment, "this$0");
        PackageControlAdapter packageControlAdapter = packageListControlFragment.adapter;
        if (packageControlAdapter == null || (dataList = packageControlAdapter.getDataList()) == null) {
            return;
        }
        int i = 0;
        for (Object obj : dataList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PackageListInfoEntity.AppsBean appsBean = (PackageListInfoEntity.AppsBean) obj;
            PackageListInfoEntity.AppsBean.AppDetailDTOBean appDetailDTO = appsBean.getAppDetailDTO();
            if (Intrinsics.areEqual(appDetailDTO != null ? appDetailDTO.getPackageName() : null, controlSwitchResponse.getPackageName()) && Intrinsics.areEqual(packageListControlFragment.classId, controlSwitchResponse.getClassId())) {
                appsBean.setStatus(controlSwitchResponse.getStatus());
                appsBean.setDisableUntil(controlSwitchResponse.getDisableUntil());
                PackageControlAdapter packageControlAdapter2 = packageListControlFragment.adapter;
                if (packageControlAdapter2 != null) {
                    packageControlAdapter2.notifyDataSetChanged();
                    return;
                }
                return;
            }
            i = i2;
        }
    }

    private static final void m840initObserve$lambda9(PackageListControlFragment packageListControlFragment, ControlSwitchResponse controlSwitchResponse) {
        PackageListInfoEntity.ClassCurfewResponseBean classCurfewResponse;
        Intrinsics.checkNotNullParameter(packageListControlFragment, "this$0");
        packageListControlFragment.updateCurfewsState(controlSwitchResponse.getStatus(), controlSwitchResponse.getDisableUntil());
        PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(packageListControlFragment.getViewModel().getPageInfo());
        if (packageListInfoEntity == null || (classCurfewResponse = packageListInfoEntity.getClassCurfewResponse()) == null) {
            return;
        }
        classCurfewResponse.setStatus(controlSwitchResponse.getStatus());
        classCurfewResponse.setDisableUntil(controlSwitchResponse.getDisableUntil());
    }

    private final void initView() {
        View view = this.rootView;
        this.schoolControlRoot = view != null ? (LinearLayout) view.findViewById(R.id.school_control_root) : null;
        View view2 = this.rootView;
        this.schoolControl = view2 != null ? (LinearLayout) view2.findViewById(R.id.school_control) : null;
        View view3 = this.rootView;
        this.schoolControlTip = view3 != null ? view3.findViewById(R.id.school_control_tip) : null;
        View view4 = this.rootView;
        this.schoolControlSwitchRoot = view4 != null ? (LinearLayout) view4.findViewById(R.id.school_control_switch_root) : null;
        View view5 = this.rootView;
        this.schoolControlSwitchState = view5 != null ? (TextView) view5.findViewById(R.id.school_control_switch_state) : null;
        View view6 = this.rootView;
        this.schoolControlSwitch = view6 != null ? (ImageView) view6.findViewById(R.id.school_control_switch) : null;
        View view7 = this.rootView;
        this.schoolHolidayRoot = view7 != null ? (LinearLayout) view7.findViewById(R.id.school_holiday_root) : null;
        View view8 = this.rootView;
        this.schoolHolidaySwitch = view8 != null ? (ImageView) view8.findViewById(R.id.school_holiday_switch) : null;
        View view9 = this.rootView;
        this.rvContent = view9 != null ? (RecyclerView) view9.findViewById(R.id.rvContent) : null;
        View view10 = this.rootView;
        this.llControl = view10 != null ? (LinearLayout) view10.findViewById(R.id.ll_controlLayout) : null;
        View view11 = this.rootView;
        this.refreshLayout = view11 != null ? (SwipeRefreshLayout) view11.findViewById(R.id.refreshLayout) : null;
        View view12 = this.rootView;
        this.llRecord = view12 != null ? (LinearLayout) view12.findViewById(R.id.ll_record) : null;
        View view13 = this.rootView;
        this.tvRecord = view13 != null ? (TextView) view13.findViewById(R.id.tv_record) : null;
        View view14 = this.rootView;
        this.llHoliday = view14 != null ? (LinearLayout) view14.findViewById(R.id.ll_holiday) : null;
        View view15 = this.rootView;
        this.ivHolidaySwitch = view15 != null ? (ImageView) view15.findViewById(R.id.iv_holiday_switch) : null;
        View view16 = this.rootView;
        this.tvControlCurfewTime = view16 != null ? (TextView) view16.findViewById(R.id.tv_control_curfew_time) : null;
        View view17 = this.rootView;
        this.tvCurfewControlStatus = view17 != null ? (TextView) view17.findViewById(R.id.tv_curfew_control_status) : null;
        View view18 = this.rootView;
        this.ivCurfewSwitch = view18 != null ? (ImageView) view18.findViewById(R.id.iv_curfew_switch) : null;
        View view19 = this.rootView;
        this.llContentMore = view19 != null ? (LinearLayout) view19.findViewById(R.id.ll_content_more) : null;
        View view20 = this.rootView;
        this.tvContentMore = view20 != null ? (TextView) view20.findViewById(R.id.tv_content_more) : null;
        View view21 = this.rootView;
        this.ivContentMore = view21 != null ? (ImageView) view21.findViewById(R.id.iv_content_more) : null;
        View view22 = this.rootView;
        this.rlCurfews = view22 != null ? (RelativeLayout) view22.findViewById(R.id.rl_curfews) : null;
        View view23 = this.rootView;
        this.ivCurfewsTip = view23 != null ? (ImageView) view23.findViewById(R.id.iv_curfew_tip) : null;
        View view24 = this.rootView;
        this.ivAppTip = view24 != null ? view24.findViewById(R.id.iv_app_tip) : null;
        RecyclerView recyclerView = this.rvContent;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        RecyclerView recyclerView2 = this.rvContent;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        PackageControlAdapter packageControlAdapter = new PackageControlAdapter(getActivity(), null);
        this.adapter = packageControlAdapter;
        RecyclerView recyclerView3 = this.rvContent;
        if (recyclerView3 == null) {
            return;
        }
        recyclerView3.setAdapter(packageControlAdapter);
    }

    private final void updateCurfewsState(Integer status, Long disableUntil) {
        String des;
        String des2;
        TextView textView = this.tvCurfewControlStatus;
        if (textView == null) {
            return;
        }
        int value = ControlStatus.OPEN_CONTROL.getValue();
        if (status != null && status.intValue() == value) {
            ImageView imageView = this.ivCurfewSwitch;
            if (imageView != null) {
                imageView.setSelected(true);
            }
            des = ControlStatus.OPEN_CONTROL.getDes();
        } else {
            int value2 = ControlStatus.CLOSE_CONTROL.getValue();
            if (status != null && status.intValue() == value2) {
                ImageView imageView2 = this.ivCurfewSwitch;
                if (imageView2 != null) {
                    imageView2.setSelected(false);
                }
                if (disableUntil != null) {
                    des2 = ControlStatus.PAUSE_CONTROL.getDes() + (char) 33267 + DateExtKt.toCloseTemporaryText(disableUntil.longValue());
                } else {
                    des2 = ControlStatus.CLOSE_CONTROL.getDes();
                }
                des = des2;
            }
        }
        textView.setText(des);
    }

    private final void updateSchoolControl(ClassModeConfigResponse classModeConfigResponse) {
        LinearLayout linearLayout = this.schoolControlRoot;
        if (linearLayout != null) {
            ViewExtKt.showView(linearLayout, Boolean.valueOf(classModeConfigResponse != null));
        }
        if (classModeConfigResponse != null) {
            if (Intrinsics.areEqual((Object) classModeConfigResponse.getLocked(), (Object) true)) {
                ImageView imageView = this.schoolControlSwitch;
                if (imageView != null) {
                    imageView.setSelected(true);
                }
                TextView textView = this.schoolControlSwitchState;
                if (textView != null) {
                    textView.setText("开启管控");
                }
            } else {
                ImageView imageView2 = this.schoolControlSwitch;
                if (imageView2 != null) {
                    imageView2.setSelected(false);
                }
                TextView textView2 = this.schoolControlSwitchState;
                if (textView2 != null) {
                    Long unlockUntil = classModeConfigResponse.getUnlockUntil();
                    if (unlockUntil != null) {
                        String str = "临时解禁至" + DateExtKt.toCloseTemporaryText(unlockUntil.longValue());
                        String str2 = str != null ? str : "未启用";
                        textView2.setText(str2);
                    }
                }
            }
            ImageView imageView3 = this.schoolHolidaySwitch;
            if (imageView3 == null) {
                return;
            }
            imageView3.setSelected(Intrinsics.areEqual((Object) classModeConfigResponse.getHolidayCancel(), (Object) true));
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
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1003) {
            SwipeRefreshLayout swipeRefreshLayout = this.refreshLayout;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setRefreshing(true);
            }
            getViewModel().loadPackageInfo();
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.rootView == null) {
            ViewModelFactoryKt.initAbsViewModel(requireActivity(), getViewModel());
            this.rootView = inflater.inflate(R.layout.fragment_package_list_control, container, false);
            dealIntent();
            initView();
            initEvent();
        }
        initObserve();
        initData();
        return this.rootView;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void switchStateCallback(String packageName, ControlStatus status, Long disableUntil) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(status, "status");
        getViewModel().requestChangeControlSwitchState(packageName, status.getValue(), disableUntil);
    }
}
