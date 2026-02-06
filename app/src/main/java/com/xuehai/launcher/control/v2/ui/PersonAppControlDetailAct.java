package com.xuehai.launcher.control.v2.ui;

import android.content.Context;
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
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.AppDetailBean;
import com.xuehai.launcher.common.data.entity.PackageListInfoEntity;
import com.xuehai.launcher.common.data.entity.PersonAppDetailBean;
import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.glide.GlideUtils;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.AppControlRuleAdapter;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import com.xuehai.launcher.control.v2.data.ProgramType;
import com.xuehai.launcher.control.v2.ui.ControlModifyRecordAct;
import com.xuehai.launcher.control.v2.ui.PersonalAppControlTimeActivity;
import com.xuehai.launcher.control.v2.utils.OtherUtils;
import com.xuehai.launcher.control.v2.utils.PersonChangeCallBack;
import com.xuehai.launcher.control.v2.utils.RelieveCallback;
import com.xuehai.launcher.control.v2.viewmodel.PackageListViewModel;
import com.xuehai.launcher.control.v2.viewmodel.PersonAppControlViewModel;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.VMStore;
import com.xuehai.launcher.data.util.ext.ViewModelFactory;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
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
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0002J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0002J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\"H\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/PersonAppControlDetailAct;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/control/v2/adapter/AppControlRuleAdapter;", "getAdapter", "()Lcom/xuehai/launcher/control/v2/adapter/AppControlRuleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "packageListViewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/PackageListViewModel;", "getPackageListViewModel", "()Lcom/xuehai/launcher/control/v2/viewmodel/PackageListViewModel;", "packageListViewModel$delegate", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/PersonAppControlViewModel;", "addFooterView", "", "dealData", "bean", "Lcom/xuehai/launcher/common/data/entity/PersonAppDetailBean;", "dealIntent", "getClassId", "", "init", "savedInstanceState", "Landroid/os/Bundle;", "initData", "initObserve", "initView", "setControlStatusText", "stateEnum", "Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum;", "statusBarColor", "", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonAppControlDetailAct extends AbsActivity {
    public static final String APP_NAME = "app_name";
    public static final String CLASS_NAME = "class_name";

    public static final Companion INSTANCE = new Companion(null);
    public static final String PACKAGE_ID = "package_id";
    public static final String USER_ID = "user_id";
    public static final String USER_NAME = "user_name";
    private static Long sClassId;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy adapter;

    private final Lazy packageListViewModel;
    private PersonAppControlViewModel viewModel;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/PersonAppControlDetailAct$Companion;", "", "()V", "APP_NAME", "", "CLASS_NAME", "PACKAGE_ID", "USER_ID", "USER_NAME", "sClassId", "", "Ljava/lang/Long;", "startPersonAppControlDetail", "", "context", "Landroid/content/Context;", "userId", "userName", "packageId", "classId", "className", "appName", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startPersonAppControlDetail(Context context, long userId, String userName, String packageId, long classId, String className, String appName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(userName, "userName");
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(appName, "appName");
            PersonAppControlDetailAct.sClassId = Long.valueOf(classId);
            Intent intent = new Intent(context, (Class<?>) PersonAppControlDetailAct.class);
            intent.putExtra("user_id", userId);
            intent.putExtra("user_name", userName);
            intent.putExtra("package_id", packageId);
            intent.putExtra("class_name", className);
            intent.putExtra("app_name", appName);
            context.startActivity(intent);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PersonControlStateEnum.values().length];
            iArr[PersonControlStateEnum.PERSON_CLOSE.ordinal()] = 1;
            iArr[PersonControlStateEnum.PERSON_CLOSE_TEMPORARY.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PersonAppControlDetailAct() {
        final VMStore vMStore;
        final PersonAppControlDetailAct personAppControlDetailAct = this;
        String str = "control_classes_" + sClassId;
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
        vMStore.register(personAppControlDetailAct);
        this.packageListViewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return personAppControlDetailAct;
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
        this.adapter = LazyKt.lazy(new Function0<AppControlRuleAdapter>() {
            @Override
            public final AppControlRuleAdapter invoke() {
                return new AppControlRuleAdapter();
            }
        });
    }

    private final void addFooterView() {
        if (((SwipeRecyclerView) _$_findCachedViewById(R.id.rv_control_rule_list)).getFooterCount() > 0) {
            return;
        }
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_person_app_control_details_footer, (ViewGroup) _$_findCachedViewById(R.id.rv_control_rule_list), false);
        ((SwipeRecyclerView) _$_findCachedViewById(R.id.rv_control_rule_list)).addFooterView(viewInflate);
        if (viewInflate != null) {
            ViewExtKt.onClick(viewInflate, new Function1<View, Unit>() {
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
                    PersonalAppControlTimeActivity.Companion companion = PersonalAppControlTimeActivity.INSTANCE;
                    PersonAppControlDetailAct personAppControlDetailAct = PersonAppControlDetailAct.this;
                    PersonAppControlDetailAct personAppControlDetailAct2 = personAppControlDetailAct;
                    PersonAppControlViewModel personAppControlViewModel = personAppControlDetailAct.viewModel;
                    PersonAppControlViewModel personAppControlViewModel2 = null;
                    if (personAppControlViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        personAppControlViewModel = null;
                    }
                    Long userId = personAppControlViewModel.getUserId();
                    long jLongValue = userId != null ? userId.longValue() : 0L;
                    PersonAppControlViewModel personAppControlViewModel3 = PersonAppControlDetailAct.this.viewModel;
                    if (personAppControlViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        personAppControlViewModel3 = null;
                    }
                    String userName = personAppControlViewModel3.getUserName();
                    if (userName == null) {
                        userName = "";
                    }
                    PersonAppControlViewModel personAppControlViewModel4 = PersonAppControlDetailAct.this.viewModel;
                    if (personAppControlViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        personAppControlViewModel4 = null;
                    }
                    String packageName = personAppControlViewModel4.getPackageName();
                    if (packageName == null) {
                        packageName = "";
                    }
                    PersonAppControlViewModel personAppControlViewModel5 = PersonAppControlDetailAct.this.viewModel;
                    if (personAppControlViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        personAppControlViewModel2 = personAppControlViewModel5;
                    }
                    String appName = personAppControlViewModel2.getAppName();
                    if (appName == null) {
                        appName = "";
                    }
                    companion.start(personAppControlDetailAct2, jLongValue, userName, packageName, appName);
                }
            });
        }
    }

    private final void dealData(PersonAppDetailBean bean) {
        String des;
        AppDetailBean.AppDTO appDetailDTO = bean.getAppDetailDTO();
        if (appDetailDTO != null) {
            String beautifyIcon = appDetailDTO.getBeautifyIcon();
            if (beautifyIcon == null) {
                beautifyIcon = appDetailDTO.getIcon();
            }
            GlideUtils glideUtils = GlideUtils.INSTANCE;
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_app_icon);
            Intrinsics.checkNotNullExpressionValue(imageView, "iv_app_icon");
            glideUtils.loadImage(imageView, beautifyIcon);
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
        Integer forceAll = bean.getForceAll();
        long closeTemporaryTime$default = PersonControlStateEnum.Companion.getCloseTemporaryTime$default(PersonControlStateEnum.INSTANCE, forceAll, Long.valueOf(bean.getPersonDisableUntil()), 0L, false, 8, null);
        PersonControlStateEnum enumByCode = closeTemporaryTime$default > 0 ? PersonControlStateEnum.PERSON_CLOSE_TEMPORARY : PersonControlStateEnum.INSTANCE.getEnumByCode(forceAll);
        setControlStatusText(enumByCode);
        boolean z = true;
        if (!Intrinsics.areEqual((Object) bean.getUnderControl(), (Object) true)) {
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_controlLayout);
            if (linearLayout != null) {
                ViewExtKt.showView(linearLayout, false);
            }
            FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_noNeedControl);
            if (frameLayout != null) {
                ViewExtKt.showView(frameLayout, true);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.ll_controlLayout);
        if (linearLayout2 != null) {
            ViewExtKt.showView(linearLayout2, true);
        }
        FrameLayout frameLayout2 = (FrameLayout) _$_findCachedViewById(R.id.fl_noNeedControl);
        if (frameLayout2 != null) {
            ViewExtKt.showView(frameLayout2, false);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[enumByCode.ordinal()];
        if (i == 1) {
            TextView textView4 = (TextView) _$_findCachedViewById(R.id.tv_empty_control_text);
            if (textView4 != null) {
                textView4.setTextColor(ContextCompat.getColor(textView4.getContext(), R.color.black_opaque_80));
                textView4.setText("当前未受管控");
                ViewExtKt.showView(textView4, true);
            }
            getAdapter().clear();
            addFooterView();
            return;
        }
        if (i == 2) {
            TextView textView5 = (TextView) _$_findCachedViewById(R.id.tv_empty_control_text);
            if (textView5 != null) {
                textView5.setTextColor(ContextCompat.getColor(textView5.getContext(), R.color.black_opaque_80));
                textView5.setText("临时解禁至" + DateExtKt.toCloseTemporaryText(closeTemporaryTime$default));
                ViewExtKt.showView(textView5, true);
            }
            getAdapter().clear();
            addFooterView();
            return;
        }
        if (closeTemporaryTime$default > 0) {
            TextView textView6 = (TextView) _$_findCachedViewById(R.id.tv_empty_control_text);
            if (textView6 != null) {
                textView6.setTextColor(ContextCompat.getColor(textView6.getContext(), R.color.black_opaque_80));
                textView6.setText("临时解禁至" + DateExtKt.toCloseTemporaryText(closeTemporaryTime$default));
                ViewExtKt.showView(textView6, true);
            }
            getAdapter().clear();
            addFooterView();
            return;
        }
        List<AppDetailBean.Configs> affectConfigs = bean.getAffectConfigs();
        TextView textView7 = (TextView) _$_findCachedViewById(R.id.tv_empty_control_text);
        if (textView7 != null) {
            textView7.setTextColor(ContextCompat.getColor(textView7.getContext(), R.color.black_opaque_40));
            textView7.setText("暂无管控规则");
            List<AppDetailBean.Configs> list = affectConfigs;
            ViewExtKt.showView(textView7, Boolean.valueOf(list == null || list.isEmpty()));
        }
        getAdapter().clear();
        List<AppDetailBean.Configs> list2 = affectConfigs;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        }
        if (!z) {
            PersonAppControlViewModel personAppControlViewModel = this.viewModel;
            if (personAppControlViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                personAppControlViewModel = null;
            }
            Intrinsics.checkNotNullExpressionValue(affectConfigs, "configs");
            personAppControlViewModel.dealConfigData(affectConfigs);
            getAdapter().setDataList(affectConfigs);
            getAdapter().notifyDataSetChanged();
        }
        addFooterView();
    }

    private final void dealIntent() {
        PersonAppControlViewModel personAppControlViewModel = this.viewModel;
        PersonAppControlViewModel personAppControlViewModel2 = null;
        if (personAppControlViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            personAppControlViewModel = null;
        }
        personAppControlViewModel.setUserId(Long.valueOf(getIntent().getLongExtra("user_id", 0L)));
        PersonAppControlViewModel personAppControlViewModel3 = this.viewModel;
        if (personAppControlViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            personAppControlViewModel3 = null;
        }
        personAppControlViewModel3.setUserName(getIntent().getStringExtra("user_name"));
        PersonAppControlViewModel personAppControlViewModel4 = this.viewModel;
        if (personAppControlViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            personAppControlViewModel4 = null;
        }
        personAppControlViewModel4.setClassName(getIntent().getStringExtra("class_name"));
        PersonAppControlViewModel personAppControlViewModel5 = this.viewModel;
        if (personAppControlViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            personAppControlViewModel5 = null;
        }
        personAppControlViewModel5.setPackageName(getIntent().getStringExtra("package_id"));
        PersonAppControlViewModel personAppControlViewModel6 = this.viewModel;
        if (personAppControlViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            personAppControlViewModel2 = personAppControlViewModel6;
        }
        personAppControlViewModel2.setAppName(getIntent().getStringExtra("app_name"));
    }

    private final AppControlRuleAdapter getAdapter() {
        return (AppControlRuleAdapter) this.adapter.getValue();
    }

    private final long getClassId() {
        Long l = sClassId;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    private final PackageListViewModel getPackageListViewModel() {
        return (PackageListViewModel) this.packageListViewModel.getValue();
    }

    private final void initData() {
        PersonAppControlViewModel personAppControlViewModel = this.viewModel;
        if (personAppControlViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            personAppControlViewModel = null;
        }
        personAppControlViewModel.initData();
    }

    private final void initObserve() {
        PersonAppControlViewModel personAppControlViewModel = this.viewModel;
        PersonAppControlViewModel personAppControlViewModel2 = null;
        if (personAppControlViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            personAppControlViewModel = null;
        }
        PersonAppControlDetailAct personAppControlDetailAct = this;
        personAppControlViewModel.getTitle().observe(personAppControlDetailAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PersonAppControlDetailAct.m785initObserve$lambda2(this.f$0, (String) obj);
            }
        });
        PersonAppControlViewModel personAppControlViewModel3 = this.viewModel;
        if (personAppControlViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            personAppControlViewModel3 = null;
        }
        personAppControlViewModel3.getDetailInfo().observe(personAppControlDetailAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PersonAppControlDetailAct.m786initObserve$lambda3(this.f$0, (PersonAppDetailBean) obj);
            }
        });
        PersonAppControlViewModel personAppControlViewModel4 = this.viewModel;
        if (personAppControlViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            personAppControlViewModel2 = personAppControlViewModel4;
        }
        personAppControlViewModel2.getChangePersonControlState().observe(personAppControlDetailAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PersonAppControlDetailAct.m787initObserve$lambda4(this.f$0, (PersonControlStateEnum) obj);
            }
        });
    }

    private static final void m785initObserve$lambda2(PersonAppControlDetailAct personAppControlDetailAct, String str) {
        Intrinsics.checkNotNullParameter(personAppControlDetailAct, "this$0");
        TextView textView = (TextView) personAppControlDetailAct._$_findCachedViewById(R.id.tv_title);
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    private static final void m786initObserve$lambda3(PersonAppControlDetailAct personAppControlDetailAct, PersonAppDetailBean personAppDetailBean) {
        Intrinsics.checkNotNullParameter(personAppControlDetailAct, "this$0");
        Intrinsics.checkNotNullExpressionValue(personAppDetailBean, "it");
        personAppControlDetailAct.dealData(personAppDetailBean);
    }

    private static final void m787initObserve$lambda4(PersonAppControlDetailAct personAppControlDetailAct, PersonControlStateEnum personControlStateEnum) {
        Intrinsics.checkNotNullParameter(personAppControlDetailAct, "this$0");
        Intrinsics.checkNotNullExpressionValue(personControlStateEnum, "it");
        personAppControlDetailAct.setControlStatusText(personControlStateEnum);
    }

    private final void initView() {
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.toolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        AppCompatActivityExtKt.setupActionBar(this, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
                actionBar.setDisplayHomeAsUpEnabled(true);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        Toolbar toolbar2 = (Toolbar) _$_findCachedViewById(R.id.toolbar);
        toolbar2.setNavigationIcon(R.drawable.nav_back_grey_selector);
        toolbar2.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                PersonAppControlDetailAct.m788initView$lambda1$lambda0(this.f$0, view);
            }
        });
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_control_status);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_control_status");
        ViewExtKt.onClick(textView, new Function1<View, Unit>() {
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
                PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(PersonAppControlDetailAct.this.getPackageListViewModel().getPageInfo());
                if (packageListInfoEntity == null) {
                    return;
                }
                PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = packageListInfoEntity.getTeacherAuthResponse();
                if (teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getConfigSwitchEnabled(), (Object) false) : false) {
                    PersonAppControlDetailAct.this.showToast("暂无权限");
                    return;
                }
                OtherUtils otherUtils = OtherUtils.INSTANCE;
                PersonAppControlDetailAct personAppControlDetailAct = PersonAppControlDetailAct.this;
                PersonAppControlDetailAct personAppControlDetailAct2 = personAppControlDetailAct;
                ConstraintLayout constraintLayout = (ConstraintLayout) personAppControlDetailAct._$_findCachedViewById(R.id.root_view);
                final PersonAppControlDetailAct personAppControlDetailAct3 = PersonAppControlDetailAct.this;
                otherUtils.singlePersonControlPopWindow(personAppControlDetailAct2, constraintLayout, new PersonChangeCallBack() {
                    @Override
                    public void changePersonState(int forceAll) {
                        PersonAppControlViewModel personAppControlViewModel = null;
                        if (forceAll != PersonControlStateEnum.PERSON_CLOSE_TEMPORARY.getCode()) {
                            PersonAppControlViewModel personAppControlViewModel2 = personAppControlDetailAct3.viewModel;
                            if (personAppControlViewModel2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                personAppControlViewModel2 = null;
                            }
                            PersonAppControlViewModel.requestChangePersonControlState$default(personAppControlViewModel2, forceAll, null, 2, null);
                            return;
                        }
                        OtherUtils otherUtils2 = OtherUtils.INSTANCE;
                        PersonAppControlDetailAct personAppControlDetailAct4 = personAppControlDetailAct3;
                        PersonAppControlDetailAct personAppControlDetailAct5 = personAppControlDetailAct4;
                        PersonAppControlViewModel personAppControlViewModel3 = personAppControlDetailAct4.viewModel;
                        if (personAppControlViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            personAppControlViewModel = personAppControlViewModel3;
                        }
                        String packageName = personAppControlViewModel.getPackageName();
                        if (packageName == null) {
                            packageName = "";
                        }
                        final PersonAppControlDetailAct personAppControlDetailAct6 = personAppControlDetailAct3;
                        otherUtils2.showPauseSelectTimeDialog(personAppControlDetailAct5, packageName, new RelieveCallback() {
                            @Override
                            public void switchStateCallback(String packageName2, ControlStatus status, Long disableUntil) {
                                Intrinsics.checkNotNullParameter(packageName2, "packageName");
                                Intrinsics.checkNotNullParameter(status, "status");
                                PersonAppControlViewModel personAppControlViewModel4 = personAppControlDetailAct6.viewModel;
                                if (personAppControlViewModel4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    personAppControlViewModel4 = null;
                                }
                                personAppControlViewModel4.requestChangePersonControlState(PersonControlStateEnum.PERSON_OBEY.getCode(), disableUntil);
                            }
                        });
                    }
                });
            }
        });
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tvViewOperationRecords);
        Intrinsics.checkNotNullExpressionValue(textView2, "tvViewOperationRecords");
        ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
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
                ControlModifyRecordAct.Companion companion = ControlModifyRecordAct.INSTANCE;
                PersonAppControlDetailAct personAppControlDetailAct = PersonAppControlDetailAct.this;
                PersonAppControlDetailAct personAppControlDetailAct2 = personAppControlDetailAct;
                long classId = personAppControlDetailAct.getClassId();
                PersonAppControlViewModel personAppControlViewModel = PersonAppControlDetailAct.this.viewModel;
                PersonAppControlViewModel personAppControlViewModel2 = null;
                if (personAppControlViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    personAppControlViewModel = null;
                }
                Long userId = personAppControlViewModel.getUserId();
                PersonAppControlViewModel personAppControlViewModel3 = PersonAppControlDetailAct.this.viewModel;
                if (personAppControlViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    personAppControlViewModel3 = null;
                }
                String userName = personAppControlViewModel3.getUserName();
                PersonAppControlViewModel personAppControlViewModel4 = PersonAppControlDetailAct.this.viewModel;
                if (personAppControlViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    personAppControlViewModel2 = personAppControlViewModel4;
                }
                companion.startActivity(personAppControlDetailAct2, classId, userId, userName, personAppControlViewModel2.getPackageName());
            }
        });
        ((SwipeRecyclerView) _$_findCachedViewById(R.id.rv_control_rule_list)).setLayoutManager(new LinearLayoutManager(this));
        ((SwipeRecyclerView) _$_findCachedViewById(R.id.rv_control_rule_list)).setAdapter(getAdapter());
    }

    private static final void m788initView$lambda1$lambda0(PersonAppControlDetailAct personAppControlDetailAct, View view) {
        Intrinsics.checkNotNullParameter(personAppControlDetailAct, "this$0");
        personAppControlDetailAct.onBackPressed();
    }

    private final void setControlStatusText(PersonControlStateEnum stateEnum) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_control_status);
        int i = WhenMappings.$EnumSwitchMapping$0[stateEnum.ordinal()];
        textView.setTextColor(ContextCompat.getColor(textView.getContext(), (i == 1 || i == 2) ? R.color.red : R.color.color_BBBBBB));
        textView.setText(stateEnum.getDec());
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        setContentView(R.layout.act_person_app_control_detail);
        this.viewModel = (PersonAppControlViewModel) ViewModelFactoryKt.obtainViewModel(this, PersonAppControlViewModel.class);
        dealIntent();
        initView();
        initObserve();
        initData();
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
