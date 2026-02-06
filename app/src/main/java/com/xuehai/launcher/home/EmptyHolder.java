package com.xuehai.launcher.home;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xuehai.launcher.platform.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/home/EmptyHolder;", "Lcom/xuehai/launcher/home/HomeViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "setup", "", "homeItem", "Lcom/xuehai/launcher/home/HomeItem;", "tint", "themeResId", "", "Companion", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EmptyHolder extends HomeViewHolder {

    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/home/EmptyHolder$Companion;", "", "()V", "create", "Lcom/xuehai/launcher/home/EmptyHolder;", "viewGroup", "Landroid/view/ViewGroup;", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EmptyHolder create(ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            TextView textView = new TextView(viewGroup.getContext());
            textView.setBackgroundResource(R.drawable.transparent);
            return new EmptyHolder(textView);
        }
    }

    public EmptyHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
    }

    @Override
    public void setup(HomeItem homeItem) {
        Intrinsics.checkNotNullParameter(homeItem, "homeItem");
    }

    @Override
    public void tint(int themeResId) {
    }
}
