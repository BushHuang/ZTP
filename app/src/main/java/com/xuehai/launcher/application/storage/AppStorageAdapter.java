package com.xuehai.launcher.application.storage;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.application.detail.AppDetailActivity;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.AppStorage;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/application/storage/AppStorageAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/AppStorage;", "Lcom/xuehai/launcher/application/storage/AppStorageAdapter$AppStorageHolder;", "context", "Landroid/content/Context;", "dataList", "", "(Landroid/content/Context;Ljava/util/Collection;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "AppStorageHolder", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppStorageAdapter extends BaseRecyclerAdapter<AppStorage, AppStorageHolder> {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0019\u0010\u0010\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/application/storage/AppStorageAdapter$AppStorageHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "appStorageDesc", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getAppStorageDesc", "()Landroid/widget/TextView;", "appStorageIcon", "Landroid/widget/ImageView;", "getAppStorageIcon", "()Landroid/widget/ImageView;", "appStorageName", "getAppStorageName", "appStorageNextArrows", "getAppStorageNextArrows", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AppStorageHolder extends RecyclerView.ViewHolder {
        private final TextView appStorageDesc;
        private final ImageView appStorageIcon;
        private final TextView appStorageName;
        private final ImageView appStorageNextArrows;

        public AppStorageHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.appStorageIcon = (ImageView) view.findViewById(R.id.appStorageIcon);
            this.appStorageName = (TextView) view.findViewById(R.id.appStorageName);
            this.appStorageNextArrows = (ImageView) view.findViewById(R.id.appStorageNextArrows);
            this.appStorageDesc = (TextView) view.findViewById(R.id.appStorageDesc);
        }

        public final TextView getAppStorageDesc() {
            return this.appStorageDesc;
        }

        public final ImageView getAppStorageIcon() {
            return this.appStorageIcon;
        }

        public final TextView getAppStorageName() {
            return this.appStorageName;
        }

        public final ImageView getAppStorageNextArrows() {
            return this.appStorageNextArrows;
        }
    }

    public AppStorageAdapter(Context context, Collection<? extends AppStorage> collection) {
        super(context, collection);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private static final void m442onBindView$lambda1(AppStorage appStorage, AppStorageAdapter appStorageAdapter, View view) {
        Intrinsics.checkNotNullParameter(appStorage, "$value");
        Intrinsics.checkNotNullParameter(appStorageAdapter, "this$0");
        if (appStorage.isSearching()) {
            return;
        }
        Context context = appStorageAdapter.getContext();
        Intent intent = new Intent(appStorageAdapter.getContext(), (Class<?>) AppDetailActivity.class);
        intent.putExtra("package_name", appStorage.getPackageName());
        context.startActivity(intent);
    }

    @Override
    public AppStorageHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new AppStorageHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.app_storage_item;
    }

    @Override
    public void onBindView(AppStorageHolder holder, final AppStorage value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getAppStorageIcon().setImageBitmap(ApplicationManager.getAppIconHasDefault(value.getPackageName()));
        holder.getAppStorageName().setText(ApplicationManager.getAppNameHasDefault(value.getPackageName(), value.getAppName()));
        holder.getAppStorageDesc().setText(value.getDetail());
        holder.getAppStorageNextArrows().setVisibility(value.isSearching() ? 4 : 0);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppStorageAdapter.m442onBindView$lambda1(value, this, view);
            }
        });
    }
}
