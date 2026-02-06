package com.xuehai.launcher.plugin;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.util.RippleUtil;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.plugin.ShareApp;
import com.zaze.utils.DisplayUtil;
import com.zaze.utils.ZOnClickHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J(\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\nH\u0002J&\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0018\u0010!\u001a\u00020\u001f2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010#H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/plugin/ShareFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "sceneGroupWidth", "", "sceneIconWidth", "", "viewModel", "Lcom/xuehai/launcher/plugin/EntryViewModel;", "createAppSceneGroup", "Landroid/view/View;", "shareApp", "Lcom/xuehai/launcher/plugin/ShareApp;", "sceneItemWidth", "margin", "showTitle", "", "createAppSceneItem", "scene", "Lcom/xuehai/launcher/plugin/ShareApp$Scene;", "onClick", "Landroid/view/View$OnClickListener;", "createSplitLine", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "refreshShareApp", "appList", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ShareFragment extends AbsFragment {
    private EntryViewModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final int sceneIconWidth = (int) DisplayUtil.pxFromDp$default(80.0f, null, 2, null);
    private final float sceneGroupWidth = DisplayUtil.pxFromDp$default(480.0f, null, 2, null);

    private final View createAppSceneGroup(final ShareApp shareApp, int sceneItemWidth, int margin, boolean showTitle) {
        View viewInflate = View.inflate(getActivity(), R.layout.share_group_layout, null);
        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(((margin * 2) + sceneItemWidth) * shareApp.getScenes().size(), -2));
        TextView textView = (TextView) viewInflate.findViewById(R.id.shareAppNameTv);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.shareAppIconIv);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.shareAppSceneLayout);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.shareAppInfoLayout);
        if (showTitle) {
            linearLayout2.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(((sceneItemWidth - this.sceneIconWidth) / 2) + margin, 0, 0, (int) DisplayUtil.pxFromDp$default(16.0f, null, 2, null));
            linearLayout2.setLayoutParams(layoutParams);
        } else {
            linearLayout2.setVisibility(8);
        }
        imageView.setImageBitmap(shareApp.getAppIcon());
        textView.setText(shareApp.getAppName());
        for (final ShareApp.Scene scene : shareApp.getScenes()) {
            linearLayout.addView(createAppSceneItem(scene, sceneItemWidth, margin, new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    ShareFragment.m1147createAppSceneGroup$lambda11$lambda10(this.f$0, shareApp, scene, view);
                }
            }));
        }
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        return viewInflate;
    }

    private static final void m1147createAppSceneGroup$lambda11$lambda10(ShareFragment shareFragment, ShareApp shareApp, ShareApp.Scene scene, View view) {
        Intrinsics.checkNotNullParameter(shareFragment, "this$0");
        Intrinsics.checkNotNullParameter(shareApp, "$shareApp");
        Intrinsics.checkNotNullParameter(scene, "$scene");
        EntryViewModel entryViewModel = shareFragment.viewModel;
        if (entryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            entryViewModel = null;
        }
        entryViewModel.share(shareApp.getPackageName(), shareApp.getAction(), scene);
    }

    private final View createAppSceneItem(ShareApp.Scene scene, int sceneItemWidth, int margin, View.OnClickListener onClick) {
        View viewInflate = View.inflate(getActivity(), R.layout.share_item_layout, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(sceneItemWidth, -2);
        layoutParams.setMargins(margin, 0, margin, 0);
        viewInflate.setLayoutParams(layoutParams);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.shareAppSceneIconIv);
        TextView textView = (TextView) viewInflate.findViewById(R.id.shareAppSceneNameTv);
        viewInflate.setBackground(RippleUtil.getRippleDrawable(R.drawable.bg_white_radius_8, R.color.ripple_color_white));
        viewInflate.setOnClickListener(onClick);
        imageView.setImageBitmap(scene.getSceneIcon());
        textView.setText(scene.getSceneName());
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        return viewInflate;
    }

    private final View createSplitLine() {
        View view = new View(getActivity());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) DisplayUtil.pxFromDp$default(1.0f, null, 2, null), (int) DisplayUtil.pxFromDp$default(40.0f, null, 2, null));
        layoutParams.setMargins((int) DisplayUtil.pxFromDp$default(24.0f, null, 2, null), 0, (int) DisplayUtil.pxFromDp$default(23.0f, null, 2, null), 0);
        view.setLayoutParams(layoutParams);
        view.setBackground(new ColorDrawable(Color.parseColor("#1A000000")));
        return view;
    }

    private static final void m1150onViewCreated$lambda4$lambda0(ShareFragment shareFragment, List list) {
        Intrinsics.checkNotNullParameter(shareFragment, "this$0");
        ((LinearLayout) shareFragment._$_findCachedViewById(R.id.shareRefreshLayout)).setVisibility(8);
        shareFragment.refreshShareApp(list);
    }

    private static final void m1151onViewCreated$lambda4$lambda2(ShareFragment shareFragment, Intent intent) {
        Intrinsics.checkNotNullParameter(shareFragment, "this$0");
        if (intent != null) {
            try {
                shareFragment.startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
                shareFragment.showToast("分享失败");
            }
        }
    }

    private static final void m1152onViewCreated$lambda4$lambda3(ShareFragment shareFragment, Void r1) {
        Intrinsics.checkNotNullParameter(shareFragment, "this$0");
        ((LinearLayout) shareFragment._$_findCachedViewById(R.id.shareRefreshLayout)).setVisibility(0);
    }

    private static final void m1153onViewCreated$lambda5(ShareFragment shareFragment, View view) {
        Intrinsics.checkNotNullParameter(shareFragment, "this$0");
        EntryViewModel entryViewModel = shareFragment.viewModel;
        if (entryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            entryViewModel = null;
        }
        entryViewModel.userCancel();
    }

    private static final void m1154onViewCreated$lambda6(ShareFragment shareFragment, View view) {
        Intrinsics.checkNotNullParameter(shareFragment, "this$0");
        EntryViewModel entryViewModel = shareFragment.viewModel;
        if (entryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            entryViewModel = null;
        }
        entryViewModel.reqShareConfig();
    }

    private final void refreshShareApp(List<ShareApp> appList) {
        int i;
        int iPxFromDp$default;
        int iPxFromDp$default2;
        ((LinearLayout) _$_findCachedViewById(R.id.shareAppGroupLayout)).removeAllViews();
        List<ShareApp> list = appList;
        if (list == null || list.isEmpty()) {
            return;
        }
        MyLog.i("[Lc]::Debug", "refreshShareApp: " + appList);
        List<ShareApp> list2 = appList;
        Iterator<T> it = list2.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((ShareApp) it.next()).getScenes().size();
        }
        if (size > 3) {
            iPxFromDp$default2 = (int) DisplayUtil.pxFromDp$default(20.0f, null, 2, null);
            iPxFromDp$default = ((int) DisplayUtil.pxFromDp$default(40.0f, null, 2, null)) + this.sceneIconWidth;
            i = 0;
        } else {
            int iPxFromDp$default3 = (int) DisplayUtil.pxFromDp$default(40.0f, null, 2, null);
            int i2 = (int) ((this.sceneGroupWidth - (iPxFromDp$default3 * 2)) / 3);
            i = (((3 - size) * i2) / size) / 2;
            iPxFromDp$default = i2;
            iPxFromDp$default2 = iPxFromDp$default3;
        }
        ((LinearLayout) _$_findCachedViewById(R.id.shareAppGroupLayout)).setPadding(iPxFromDp$default2, ((LinearLayout) _$_findCachedViewById(R.id.shareAppGroupLayout)).getPaddingTop(), iPxFromDp$default2, ((LinearLayout) _$_findCachedViewById(R.id.shareAppGroupLayout)).getPaddingBottom());
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            ((LinearLayout) _$_findCachedViewById(R.id.shareAppGroupLayout)).addView(createAppSceneGroup((ShareApp) it2.next(), iPxFromDp$default, i, appList.size() > 1));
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
        return inflater.inflate(R.layout.share_frag, container, false);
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
        EntryViewModel entryViewModel = (EntryViewModel) ViewModelFactoryKt.obtainViewModel(this, EntryViewModel.class);
        entryViewModel.getSupportEntriesData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ShareFragment.m1150onViewCreated$lambda4$lambda0(this.f$0, (List) obj);
            }
        });
        ShareFragment shareFragment = this;
        entryViewModel.getShareAction().observe(shareFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ShareFragment.m1151onViewCreated$lambda4$lambda2(this.f$0, (Intent) obj);
            }
        });
        entryViewModel.getReloadAction().observe(shareFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ShareFragment.m1152onViewCreated$lambda4$lambda3(this.f$0, (Void) obj);
            }
        });
        this.viewModel = entryViewModel;
        ZOnClickHelper.setOnClickListener((TextView) _$_findCachedViewById(R.id.shareCancelTv), new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                ShareFragment.m1153onViewCreated$lambda5(this.f$0, view2);
            }
        });
        ZOnClickHelper.setOnClickListener((TextView) _$_findCachedViewById(R.id.shareRefreshTv), new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                ShareFragment.m1154onViewCreated$lambda6(this.f$0, view2);
            }
        });
    }
}
