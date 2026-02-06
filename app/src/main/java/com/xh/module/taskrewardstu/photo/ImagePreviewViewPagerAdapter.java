package com.xh.module.taskrewardstu.photo;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SimpleTarget;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.xh.module.taskrewardstu.R;
import com.xh.xhcore.common.http.strategy.LogUtils;
import java.io.File;
import java.io.Serializable;
import java.util.List;

public class ImagePreviewViewPagerAdapter extends PagerAdapter {
    private static final String TAG = "ViewPagerAdapter";
    private final Context mContext;
    private final FrameLayout.LayoutParams mParams = new FrameLayout.LayoutParams(-1, -1);
    private final OnItemSelected onItemSelected;
    private final List<ImageItem> views;

    public static class ImageItem implements Serializable {
        private static final long serialVersionUID = 3334502243878189205L;
        private int height;
        private String msgToken;
        private String url;
        private int width;

        public ImageItem() {
        }

        public ImageItem(int i, int i2, String str, String str2) {
            this.width = i;
            this.height = i2;
            this.url = str;
            this.msgToken = str2;
        }

        public int getHeight() {
            return this.height;
        }

        public String getMsgToken() {
            return this.msgToken;
        }

        public String getUrl() {
            return this.url;
        }

        public int getWidth() {
            return this.width;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public void setMsgToken(String str) {
            this.msgToken = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void setWidth(int i) {
            this.width = i;
        }
    }

    public interface OnItemSelected {
        void onClick();
    }

    public ImagePreviewViewPagerAdapter(Context context, List<ImageItem> list, OnItemSelected onItemSelected) {
        this.mContext = context;
        this.views = list;
        this.onItemSelected = onItemSelected;
    }

    @Override
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt == obj) {
                viewGroup.removeView(childAt);
                return;
            }
        }
    }

    @Override
    public int getCount() {
        List<ImageItem> list = this.views;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        List<ImageItem> list = this.views;
        if (list == null || i >= list.size()) {
            return new IllegalArgumentException("views == null || position >= views.size()");
        }
        FrameLayout frameLayout = new FrameLayout(this.mContext);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        final SubsamplingScaleImageView subsamplingScaleImageView = new SubsamplingScaleImageView(this.mContext);
        subsamplingScaleImageView.setVisibility(8);
        subsamplingScaleImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                this.f$0.lambda$instantiateItem$0$ImagePreviewViewPagerAdapter(view);
            }
        });
        frameLayout.addView(subsamplingScaleImageView, this.mParams);
        final String url = this.views.get(i).getUrl();
        if (TextUtils.isEmpty(url)) {
            subsamplingScaleImageView.setImage(ImageSource.resource(R.drawable.taskrewardstu_pic_error));
        } else {
            Glide.with(this.mContext).load((RequestManager) (StringExtKt.startsWithHttp(url) ? url : Uri.fromFile(new File(url)))).downloadOnly(new SimpleTarget<File>() {
                @Override
                public void onLoadFailed(Exception exc, Drawable drawable) {
                    super.onLoadFailed(exc, drawable);
                    LogUtils.d("ViewPagerAdapter", "resource onLoadFailed url = " + url);
                    subsamplingScaleImageView.setVisibility(0);
                    subsamplingScaleImageView.setImage(ImageSource.resource(R.drawable.taskrewardstu_pic_error));
                }

                @Override
                public void onLoadStarted(Drawable drawable) {
                    super.onLoadStarted(drawable);
                    LogUtils.d("ViewPagerAdapter", "resource onLoadStarted url = " + url);
                }

                public void onResourceReady(File file, GlideAnimation<? super File> glideAnimation) {
                    if (file != null) {
                        String absolutePath = file.getAbsolutePath();
                        subsamplingScaleImageView.setOrientation(-1);
                        subsamplingScaleImageView.setImage(ImageSource.uri(absolutePath));
                        subsamplingScaleImageView.setVisibility(0);
                    }
                }

                @Override
                public void onResourceReady(Object obj, GlideAnimation glideAnimation) {
                    onResourceReady((File) obj, (GlideAnimation<? super File>) glideAnimation);
                }
            });
        }
        viewGroup.addView(frameLayout, 0);
        return frameLayout;
    }

    @Override
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public void lambda$instantiateItem$0$ImagePreviewViewPagerAdapter(View view) {
        OnItemSelected onItemSelected = this.onItemSelected;
        if (onItemSelected != null) {
            onItemSelected.onClick();
        }
    }
}
