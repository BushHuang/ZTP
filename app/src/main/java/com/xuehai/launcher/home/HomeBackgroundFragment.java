package com.xuehai.launcher.home;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.widget.TextBannerView;
import com.xuehai.launcher.data.CountDown;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.platform.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/home/HomeBackgroundFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "tvExamTime", "Lcom/xuehai/launcher/common/widget/TextBannerView;", "viewModel", "Lcom/xuehai/launcher/home/HomeViewModel;", "getViewModel", "()Lcom/xuehai/launcher/home/HomeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HomeBackgroundFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private TextBannerView tvExamTime;

    private final Lazy viewModel;

    public HomeBackgroundFragment() {
        final HomeBackgroundFragment homeBackgroundFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return homeBackgroundFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = FragmentExtKt.createMyViewModelLazy(homeBackgroundFragment, function0, Reflection.getOrCreateKotlinClass(HomeViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = homeBackgroundFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = homeBackgroundFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final HomeViewModel getViewModel() {
        return (HomeViewModel) this.viewModel.getValue();
    }

    private static final void m1000onViewCreated$lambda2(HomeBackgroundFragment homeBackgroundFragment, View view, Integer num) {
        Context context;
        TypedArray typedArrayObtainStyledAttributes;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(homeBackgroundFragment, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        if (num == null || (context = homeBackgroundFragment.getContext()) == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(num.intValue(), new int[]{R.attr.mainBackground})) == null || (drawable = typedArrayObtainStyledAttributes.getDrawable(0)) == null) {
            return;
        }
        view.setBackground(drawable);
    }

    private static final void m1001onViewCreated$lambda5(HomeBackgroundFragment homeBackgroundFragment, List list) {
        Intrinsics.checkNotNullParameter(homeBackgroundFragment, "this$0");
        if (list == null) {
            ViewExtendKt.gone(homeBackgroundFragment.tvExamTime);
            return;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((CountDown) obj).isEnabled()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            ViewExtendKt.gone(homeBackgroundFragment.tvExamTime);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            CountDown countDown = (CountDown) obj2;
            if (countDown.isEnabled() && countDown.isPersonalSwitchEnabled()) {
                arrayList2.add(obj2);
            }
        }
        StudentExtKt.startCountDown$default(homeBackgroundFragment.tvExamTime, arrayList2, null, 2, null);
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
        TextBannerView textBannerView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.home_background_frag, container, false);
        this.tvExamTime = (TextBannerView) viewInflate.findViewById(R.id.tvExamTime);
        if (DeviceSupportCompat.INSTANCE.isSamSungSupportDevice() && (textBannerView = this.tvExamTime) != null) {
            ViewGroup.LayoutParams layoutParams = textBannerView.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).bottomMargin = 0;
                textBannerView.setLayoutParams(layoutParams);
            }
        }
        return viewInflate;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewModel().getThemeData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                HomeBackgroundFragment.m1000onViewCreated$lambda2(this.f$0, view, (Integer) obj);
            }
        });
        getViewModel().getCountDown().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                HomeBackgroundFragment.m1001onViewCreated$lambda5(this.f$0, (List) obj);
            }
        });
    }
}
