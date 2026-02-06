package com.xh.module.taskrewardstu.photo;

import android.content.res.Resources;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.photo.ImagePreviewViewPagerAdapter;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.view.base.ext.ListExtensionKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/photo/ImagePreviewActivity;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "imageCurIndex", "", "imageList", "", "", "items", "Lcom/xh/module/taskrewardstu/photo/ImagePreviewViewPagerAdapter$ImageItem;", "mAdapter", "Lcom/xh/module/taskrewardstu/photo/ImagePreviewViewPagerAdapter;", "getMAdapter", "()Lcom/xh/module/taskrewardstu/photo/ImagePreviewViewPagerAdapter;", "setMAdapter", "(Lcom/xh/module/taskrewardstu/photo/ImagePreviewViewPagerAdapter;)V", "getLayoutResId", "initView", "", "statusBarColor", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ImagePreviewActivity extends BaseActivity<BaseViewModel> {
    public int imageCurIndex;
    public List<String> imageList;
    public ImagePreviewViewPagerAdapter mAdapter;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private List<? extends ImagePreviewViewPagerAdapter.ImageItem> items = new ArrayList();

    private static final void m241initView$lambda0(ImagePreviewActivity imagePreviewActivity) {
        Intrinsics.checkNotNullParameter(imagePreviewActivity, "this$0");
        imagePreviewActivity.finish();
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
    public int getLayoutResId() {
        return R.layout.taskrewardstu_act_image_preview;
    }

    public final ImagePreviewViewPagerAdapter getMAdapter() {
        ImagePreviewViewPagerAdapter imagePreviewViewPagerAdapter = this.mAdapter;
        if (imagePreviewViewPagerAdapter != null) {
            return imagePreviewViewPagerAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        return null;
    }

    @Override
    public void initView() throws Resources.NotFoundException {
        int i;
        List<String> list = this.imageList;
        if (list == null || list.isEmpty()) {
            i = 0;
        } else {
            List<String> list2 = this.imageList;
            Intrinsics.checkNotNull(list2);
            this.items = ListExtensionKt.transformList(list2, new Function1<String, ImagePreviewViewPagerAdapter.ImageItem>() {
                @Override
                public final ImagePreviewViewPagerAdapter.ImageItem invoke(String str) {
                    Intrinsics.checkNotNullParameter(str, "it");
                    return new ImagePreviewViewPagerAdapter.ImageItem(0, 0, str, "");
                }
            });
            i = this.imageCurIndex;
        }
        if (this.items.isEmpty()) {
            ToastExtendKt.toast$default("参数异常", false, 1, (Object) null);
            finish();
            return;
        }
        setMAdapter(new ImagePreviewViewPagerAdapter(this, this.items, new ImagePreviewViewPagerAdapter.OnItemSelected() {
            @Override
            public final void onClick() {
                ImagePreviewActivity.m241initView$lambda0(this.f$0);
            }
        }));
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.viewPager);
        if (viewPager == null) {
            return;
        }
        viewPager.setAdapter(getMAdapter());
        viewPager.setCurrentItem(i);
    }

    public final void setMAdapter(ImagePreviewViewPagerAdapter imagePreviewViewPagerAdapter) {
        Intrinsics.checkNotNullParameter(imagePreviewViewPagerAdapter, "<set-?>");
        this.mAdapter = imagePreviewViewPagerAdapter;
    }

    @Override
    public int statusBarColor() {
        return -16777216;
    }
}
