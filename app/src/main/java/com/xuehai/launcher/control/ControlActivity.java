package com.xuehai.launcher.control;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.common.adapter.OnItemClickListener;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.event.EventObject;
import com.xuehai.launcher.common.widget.UnusualStatusFragment;
import com.xuehai.launcher.common.widget.refresh.PullToRefreshView;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.adapter.ChoiceClassAdapter;
import com.xuehai.launcher.control.conflict.ChoiceStudentActivity;
import com.xuehai.launcher.control.databinding.ControlActBinding;
import com.xuehai.launcher.control.setting.ControlSettingActivity;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0014J\u0018\u0010\u0013\u001a\u00020\f2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002J\b\u0010\u0017\u001a\u00020\fH\u0002J\b\u0010\u0018\u001a\u00020\fH\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/control/ControlActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "dataBinding", "Lcom/xuehai/launcher/control/databinding/ControlActBinding;", "viewModel", "Lcom/xuehai/launcher/control/ControlViewModel;", "getViewModel", "()Lcom/xuehai/launcher/control/ControlViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "dealControlModeEvent", "", "event", "Lcom/xuehai/launcher/common/event/EventObject$RefreshControlMode;", "init", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "showChooseClass", "classList", "", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "showPopChoiceClassAndStuList", "showUpdateDialog", "statusBarColor", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ControlActBinding dataBinding;

    private final Lazy viewModel;

    public ControlActivity() {
        final ControlActivity controlActivity = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return controlActivity;
            }
        }, Reflection.getOrCreateKotlinClass(ControlViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = controlActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = controlActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
    }

    private final ControlViewModel getViewModel() {
        return (ControlViewModel) this.viewModel.getValue();
    }

    private static final void m607init$lambda1(ControlActivity controlActivity, UnusualStatusFragment.UnusualStatus unusualStatus) {
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        ControlActBinding controlActBinding = null;
        if (unusualStatus == null) {
            ControlActBinding controlActBinding2 = controlActivity.dataBinding;
            if (controlActBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            } else {
                controlActBinding = controlActBinding2;
            }
            controlActBinding.controlFlFindNothing.setVisibility(8);
            return;
        }
        ControlActBinding controlActBinding3 = controlActivity.dataBinding;
        if (controlActBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            controlActBinding = controlActBinding3;
        }
        controlActBinding.controlFlFindNothing.setVisibility(0);
        Fragment fragmentFindFragmentById = controlActivity.getSupportFragmentManager().findFragmentById(R.id.controlFragmentUnusual);
        if (fragmentFindFragmentById != null) {
            ((UnusualStatusFragment) fragmentFindFragmentById).setUi(unusualStatus);
        }
    }

    private static final void m608init$lambda10(ControlActivity controlActivity) {
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        controlActivity.getViewModel().load();
    }

    private static final void m609init$lambda2(ControlActivity controlActivity, List list) {
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        controlActivity.showChooseClass(list);
    }

    private static final void m610init$lambda3(ControlActivity controlActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        controlActivity.progress(bool);
    }

    private static final void m611init$lambda4(ControlActivity controlActivity, ClassEntity classEntity) {
        String className;
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        ControlActBinding controlActBinding = controlActivity.dataBinding;
        if (controlActBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlActBinding = null;
        }
        TextView textView = controlActBinding.controlToolbarTitle;
        if (classEntity == null || (className = classEntity.getClassName()) == null) {
            className = "请选择班级";
        }
        textView.setText(className);
    }

    private static final void m612init$lambda5(ControlActivity controlActivity, View view) {
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        controlActivity.showPopChoiceClassAndStuList();
    }

    private static final void m613init$lambda7$lambda6(ControlActivity controlActivity, View view) {
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        controlActivity.onBackPressed();
    }

    private static final void m614init$lambda9(ControlActivity controlActivity) {
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        controlActivity.getViewModel().load();
    }

    private final void showChooseClass(List<? extends ClassEntity> classList) {
        BuryDetail.onClick("10141");
        List<? extends ClassEntity> list = classList;
        if (list == null || list.isEmpty()) {
            showToast("没有可选择的班级");
            return;
        }
        ControlActivity controlActivity = this;
        final PopupWindow popupWindow = new PopupWindow(-1, DisplayUtil.dp2px(controlActivity, RangesKt.coerceAtMost(classList.size() * 64, 352)));
        ControlActBinding controlActBinding = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.control_choice_class_pop, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "layoutInflater.inflate(R…l_choice_class_pop, null)");
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.controlRvChoiceClassPop);
        recyclerView.setLayoutManager(new LinearLayoutManager(controlActivity));
        ChoiceClassAdapter choiceClassAdapter = new ChoiceClassAdapter(controlActivity, classList);
        choiceClassAdapter.tryToSetChoice((ClassEntity) LiveDataExtKt.get(getViewModel().getSelectedClassData()));
        choiceClassAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(View view, Object obj, int i) {
                ControlActivity.m622showChooseClass$lambda13$lambda12(this.f$0, popupWindow, view, (ClassEntity) obj, i);
            }
        });
        recyclerView.setAdapter(choiceClassAdapter);
        popupWindow.setContentView(viewInflate);
        popupWindow.setFocusable(true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        ControlActBinding controlActBinding2 = this.dataBinding;
        if (controlActBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            controlActBinding = controlActBinding2;
        }
        popupWindow.showAsDropDown(controlActBinding.controlToolbar, 0, DisplayUtil.dp2px(controlActivity, 1.0f));
    }

    private static final void m622showChooseClass$lambda13$lambda12(ControlActivity controlActivity, PopupWindow popupWindow, View view, ClassEntity classEntity, int i) {
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(classEntity, "value");
        controlActivity.getViewModel().updateSelectedClass(classEntity);
        popupWindow.dismiss();
    }

    private final void showPopChoiceClassAndStuList() {
        ControlActivity controlActivity = this;
        final PopupWindow popupWindow = new PopupWindow(DisplayUtil.dp2px(controlActivity, 154.0f), -2);
        ControlActBinding controlActBinding = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.control_more_info_pop, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.controlMoreStuListTv)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ControlActivity.m623showPopChoiceClassAndStuList$lambda14(this.f$0, popupWindow, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.controlMoreSettingTv)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ControlActivity.m624showPopChoiceClassAndStuList$lambda16(this.f$0, popupWindow, view);
            }
        });
        popupWindow.setContentView(viewInflate);
        popupWindow.setFocusable(true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        ControlActBinding controlActBinding2 = this.dataBinding;
        if (controlActBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            controlActBinding = controlActBinding2;
        }
        popupWindow.showAsDropDown(controlActBinding.controlToolbarClass, DisplayUtil.dp2px(controlActivity, -88.0f), DisplayUtil.dp2px(controlActivity, 16.0f));
    }

    private static final void m623showPopChoiceClassAndStuList$lambda14(ControlActivity controlActivity, PopupWindow popupWindow, View view) {
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        ChoiceStudentActivity.Companion companion = ChoiceStudentActivity.INSTANCE;
        ControlActivity controlActivity2 = controlActivity;
        ClassEntity classEntity = (ClassEntity) LiveDataExtKt.get(controlActivity.getViewModel().getSelectedClassData());
        companion.skipToThis(controlActivity2, classEntity != null ? classEntity.getClassId() : -1L);
        popupWindow.dismiss();
    }

    private static final void m624showPopChoiceClassAndStuList$lambda16(ControlActivity controlActivity, PopupWindow popupWindow, View view) {
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        ClassEntity classEntity = (ClassEntity) LiveDataExtKt.get(controlActivity.getViewModel().getSelectedClassData());
        if (classEntity != null) {
            ControlSettingActivity.INSTANCE.startActivity(controlActivity, classEntity.getClassId());
        }
        popupWindow.dismiss();
    }

    private final void showUpdateDialog() {
        ControlActivity controlActivity = this;
        final Dialog dialog = new Dialog(controlActivity, R.style.TransparentDialog);
        View viewInflate = View.inflate(controlActivity, R.layout.control_explain_dialog, null);
        ((TextView) viewInflate.findViewById(R.id.tvIknow)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ControlActivity.m625showUpdateDialog$lambda11(this.f$0, dialog, view);
            }
        });
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        dialog.show();
    }

    private static final void m625showUpdateDialog$lambda11(ControlActivity controlActivity, Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(controlActivity, "this$0");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        controlActivity.getViewModel().load();
        dialog.dismiss();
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void dealControlModeEvent(EventObject.RefreshControlMode event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().load();
    }

    @Override
    public void init(Bundle savedInstanceState) {
        EventBus.getDefault().register(this);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.control_act);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.layout.control_act)");
        ControlActBinding controlActBinding = (ControlActBinding) contentView;
        this.dataBinding = controlActBinding;
        ControlActBinding controlActBinding2 = null;
        if (controlActBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlActBinding = null;
        }
        ControlActivity controlActivity = this;
        controlActBinding.setLifecycleOwner(controlActivity);
        ControlActBinding controlActBinding3 = this.dataBinding;
        if (controlActBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlActBinding3 = null;
        }
        controlActBinding3.setViewModel(getViewModel());
        getViewModel().getUnusualStatusData().observe(controlActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlActivity.m607init$lambda1(this.f$0, (UnusualStatusFragment.UnusualStatus) obj);
            }
        });
        getViewModel().getChooseClassCommand().observe(controlActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlActivity.m609init$lambda2(this.f$0, (List) obj);
            }
        });
        getViewModel().getDataLoading().observe(controlActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlActivity.m610init$lambda3(this.f$0, (Boolean) obj);
            }
        });
        getViewModel().getSelectedClassData().observe(controlActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlActivity.m611init$lambda4(this.f$0, (ClassEntity) obj);
            }
        });
        ControlActBinding controlActBinding4 = this.dataBinding;
        if (controlActBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlActBinding4 = null;
        }
        controlActBinding4.controlToolbarClass.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ControlActivity.m612init$lambda5(this.f$0, view);
            }
        });
        ControlActBinding controlActBinding5 = this.dataBinding;
        if (controlActBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlActBinding5 = null;
        }
        Toolbar toolbar = controlActBinding5.controlToolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "this");
        AppCompatActivityExtKt.setupActionBar(this, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
                actionBar.setDisplayHomeAsUpEnabled(false);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        toolbar.setNavigationIcon(R.drawable.nav_back_grey_selector);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ControlActivity.m613init$lambda7$lambda6(this.f$0, view);
            }
        });
        ControlActBinding controlActBinding6 = this.dataBinding;
        if (controlActBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlActBinding6 = null;
        }
        TextView textView = controlActBinding6.controlToolbarTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "dataBinding.controlToolbarTitle");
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
                ControlActivity.this.getViewModel().trySelectClass(true);
            }
        });
        ControlActivity controlActivity2 = this;
        Drawable drawable = ContextCompat.getDrawable(controlActivity2, R.drawable.nav_more_btn);
        if (drawable != null) {
            DrawableCompat.setTint(drawable, ContextCompat.getColor(controlActivity2, R.color.black_dark));
            ControlActBinding controlActBinding7 = this.dataBinding;
            if (controlActBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                controlActBinding7 = null;
            }
            controlActBinding7.controlToolbarClass.setImageDrawable(drawable);
        }
        ControlActBinding controlActBinding8 = this.dataBinding;
        if (controlActBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlActBinding8 = null;
        }
        controlActBinding8.controlRefreshLayout.setOnRefreshListener(new PullToRefreshView.OnRefreshListener() {
            @Override
            public final void onRefresh() {
                ControlActivity.m614init$lambda9(this.f$0);
            }
        });
        if (getViewModel().isUpdate()) {
            showUpdateDialog();
            return;
        }
        ControlActBinding controlActBinding9 = this.dataBinding;
        if (controlActBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            controlActBinding2 = controlActBinding9;
        }
        controlActBinding2.controlRefreshLayout.post(new Runnable() {
            @Override
            public final void run() {
                ControlActivity.m608init$lambda10(this.f$0);
            }
        });
    }

    @Override
    protected void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
