package com.xuehai.launcher.user;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.user.adapter.ApplicationTabAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0014J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0002J\b\u0010\u0017\u001a\u00020\bH\u0002J\b\u0010\u0018\u001a\u00020\u000fH\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/user/ApplicationNewActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "()V", "fragments", "", "Landroidx/fragment/app/Fragment;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "initTab", "onDestroy", "onPageScrollStateChanged", "p0", "", "onPageScrolled", "p1", "", "p2", "onPageSelected", "position", "onSelectedPersonalAppTab", "onSelectedZtyAppTab", "statusBarColor", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationNewActivity extends AbsActivity implements ViewPager.OnPageChangeListener {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private List<? extends Fragment> fragments;

    private final void initTab() throws Resources.NotFoundException {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llZtyApp);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "llZtyApp");
        ViewExtKt.onClick(linearLayout, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) throws Resources.NotFoundException {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(view, "it");
                ((ViewPager) ApplicationNewActivity.this._$_findCachedViewById(R.id.vpViewPager)).setCurrentItem(0);
            }
        });
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.llPersonalApp);
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "llPersonalApp");
        ViewExtKt.onClick(linearLayout2, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) throws Resources.NotFoundException {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(view, "it");
                ((ViewPager) ApplicationNewActivity.this._$_findCachedViewById(R.id.vpViewPager)).setCurrentItem(1);
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add(ZtyApplicationFragment.INSTANCE.newInstance());
        arrayList.add(PersonalApplicationFragment.INSTANCE.newInstance());
        this.fragments = arrayList;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        List<? extends Fragment> list = this.fragments;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragments");
            list = null;
        }
        ((ViewPager) _$_findCachedViewById(R.id.vpViewPager)).setAdapter(new ApplicationTabAdapter(supportFragmentManager, list));
        ((ViewPager) _$_findCachedViewById(R.id.vpViewPager)).addOnPageChangeListener(this);
        onSelectedZtyAppTab();
        ((ViewPager) _$_findCachedViewById(R.id.vpViewPager)).setCurrentItem(0);
    }

    private final void onSelectedPersonalAppTab() {
        ((TextView) _$_findCachedViewById(R.id.tvZtyApp)).setSelected(false);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.viewZtyAppLine);
        Intrinsics.checkNotNullExpressionValue(view_$_findCachedViewById, "viewZtyAppLine");
        ViewExtKt.gone(view_$_findCachedViewById);
        ((TextView) _$_findCachedViewById(R.id.tvPersonalApp)).setSelected(true);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.viewPersonalAppLine);
        Intrinsics.checkNotNullExpressionValue(view_$_findCachedViewById2, "viewPersonalAppLine");
        ViewExtKt.visible(view_$_findCachedViewById2);
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivRightAddApp);
        Intrinsics.checkNotNullExpressionValue(imageView, "ivRightAddApp");
        ViewExtKt.visible(imageView);
    }

    private final void onSelectedZtyAppTab() {
        ((TextView) _$_findCachedViewById(R.id.tvZtyApp)).setSelected(true);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.viewZtyAppLine);
        Intrinsics.checkNotNullExpressionValue(view_$_findCachedViewById, "viewZtyAppLine");
        ViewExtKt.visible(view_$_findCachedViewById);
        ((TextView) _$_findCachedViewById(R.id.tvPersonalApp)).setSelected(false);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.viewPersonalAppLine);
        Intrinsics.checkNotNullExpressionValue(view_$_findCachedViewById2, "viewPersonalAppLine");
        ViewExtKt.gone(view_$_findCachedViewById2);
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivRightAddApp);
        Intrinsics.checkNotNullExpressionValue(imageView, "ivRightAddApp");
        ViewExtKt.invisible(imageView);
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
    public void init(Bundle savedInstanceState) throws Resources.NotFoundException {
        setContentView(R.layout.activity_application_new);
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivBack);
        Intrinsics.checkNotNullExpressionValue(imageView, "ivBack");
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
                Intrinsics.checkNotNullParameter(view, "it");
                ApplicationNewActivity.this.onBackPressed();
            }
        });
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.ivRightAddApp);
        Intrinsics.checkNotNullExpressionValue(imageView2, "ivRightAddApp");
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
                EditPersonalApplicationAct.INSTANCE.start(ApplicationNewActivity.this);
            }
        });
        ImageView imageView3 = (ImageView) _$_findCachedViewById(R.id.ivUseHelp);
        Intrinsics.checkNotNullExpressionValue(imageView3, "ivUseHelp");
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
                Intrinsics.checkNotNullParameter(view, "it");
                PersonalApplicationHelpAct.INSTANCE.start(ApplicationNewActivity.this);
            }
        });
        initTab();
    }

    @Override
    protected void onDestroy() {
        ((ViewPager) _$_findCachedViewById(R.id.vpViewPager)).removeOnPageChangeListener(this);
        super.onDestroy();
    }

    @Override
    public void onPageScrollStateChanged(int p0) {
    }

    @Override
    public void onPageScrolled(int p0, float p1, int p2) {
    }

    @Override
    public void onPageSelected(int position) {
        if (position == 1) {
            onSelectedPersonalAppTab();
        } else {
            onSelectedZtyAppTab();
        }
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
