package com.xuehai.launcher.application.applock.locklist;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.model.AppLockModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.widget.dialog.CustomDialogFragment;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.DialogUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.widget.ConfirmAppLockDialogViewHolder;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002$%B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0016J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002J\u0018\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0013H\u0002J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0002R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006&"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockListAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/application/applock/locklist/AppLockBean;", "Lcom/xuehai/launcher/application/applock/locklist/AppLockListAdapter$AppLockListViewHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/Collection;)V", "appLockModel", "Lcom/xuehai/launcher/common/model/AppLockModel;", "getAppLockModel", "()Lcom/xuehai/launcher/common/model/AppLockModel;", "appLockModel$delegate", "Lkotlin/Lazy;", "createViewHolder", "convertView", "Landroid/view/View;", "getVersionCode", "", "packageName", "", "getViewLayoutId", "onBindView", "", "holder", "value", "position", "roundCrop", "Landroid/graphics/Bitmap;", "source", "showConfirmDialog", "verifyVersionCode", "", "versionCode", "minCanLockVersion", "AppLockListViewHolder", "Companion", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppLockListAdapter extends BaseRecyclerAdapter<AppLockBean, AppLockListViewHolder> {

    private final Lazy appLockModel;

    public static final Companion INSTANCE = new Companion(null);
    private static final int COLOR_DEF = Color.parseColor("#999999");
    private static final int COLOR_LOCKED = Color.parseColor("#666666");

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockListAdapter$AppLockListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "ivAppIcon", "Landroid/widget/ImageView;", "getIvAppIcon", "()Landroid/widget/ImageView;", "tvAppLockDesc", "Landroid/widget/TextView;", "getTvAppLockDesc", "()Landroid/widget/TextView;", "tvAppName", "getTvAppName", "tvVersionHint", "getTvVersionHint", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AppLockListViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivAppIcon;
        private final TextView tvAppLockDesc;
        private final TextView tvAppName;
        private final TextView tvVersionHint;

        public AppLockListViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.ivAppIcon);
            Intrinsics.checkNotNull(viewFindViewById);
            this.ivAppIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tvAppName);
            Intrinsics.checkNotNull(viewFindViewById2);
            this.tvAppName = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tvVersionHint);
            Intrinsics.checkNotNull(viewFindViewById3);
            this.tvVersionHint = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.tvAppLockDesc);
            Intrinsics.checkNotNull(viewFindViewById4);
            this.tvAppLockDesc = (TextView) viewFindViewById4;
        }

        public final ImageView getIvAppIcon() {
            return this.ivAppIcon;
        }

        public final TextView getTvAppLockDesc() {
            return this.tvAppLockDesc;
        }

        public final TextView getTvAppName() {
            return this.tvAppName;
        }

        public final TextView getTvVersionHint() {
            return this.tvVersionHint;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockListAdapter$Companion;", "", "()V", "COLOR_DEF", "", "getCOLOR_DEF", "()I", "COLOR_LOCKED", "getCOLOR_LOCKED", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getCOLOR_DEF() {
            return AppLockListAdapter.COLOR_DEF;
        }

        public final int getCOLOR_LOCKED() {
            return AppLockListAdapter.COLOR_LOCKED;
        }
    }

    public AppLockListAdapter(Context context, Collection<AppLockBean> collection) {
        super(context, collection);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(collection, "data");
        this.appLockModel = LazyKt.lazy(new Function0<AppLockModel>() {
            @Override
            public final AppLockModel invoke() {
                return ModelFactory.getAppLockModel();
            }
        });
    }

    private final AppLockModel getAppLockModel() {
        return (AppLockModel) this.appLockModel.getValue();
    }

    private final int getVersionCode(String packageName) {
        try {
            return getContext().getPackageManager().getPackageInfo(packageName, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    private final Bitmap roundCrop(Bitmap source) {
        if (source == null) {
            return null;
        }
        int width = source.getWidth();
        int height = source.getHeight();
        int iMin = Math.min(width, height) / 5;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        paint.setShader(new BitmapShader(source, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
        paint.setAntiAlias(true);
        RectF rectF = new RectF(1.0f, 1.0f, width - 1, height - 1);
        float f = iMin;
        canvas.drawRoundRect(rectF, f, f, paint);
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#EEEEEE"));
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(Paint.Style.STROKE);
        canvas.drawRoundRect(rectF, f, f, paint2);
        return bitmapCreateBitmap;
    }

    private final void showConfirmDialog(final AppLockBean value, final int position) {
        boolean z;
        DialogProvider.Builder builderApplicationOverlay = new DialogProvider.Builder().tag("confirmAppLock").applicationOverlay(true);
        Integer minCanLockAlwaysVersion = value.getMinCanLockAlwaysVersion();
        if (minCanLockAlwaysVersion != null && minCanLockAlwaysVersion.intValue() == 0) {
            z = false;
        } else {
            Integer appVersionCode = value.getAppVersionCode();
            Intrinsics.checkNotNull(appVersionCode);
            int iIntValue = appVersionCode.intValue();
            Integer minCanLockAlwaysVersion2 = value.getMinCanLockAlwaysVersion();
            Intrinsics.checkNotNull(minCanLockAlwaysVersion2);
            if (iIntValue >= minCanLockAlwaysVersion2.intValue()) {
                z = true;
            }
        }
        CustomDialogFragment customDialogFragmentBuild = builderApplicationOverlay.build(new ConfirmAppLockDialogViewHolder(builderApplicationOverlay, z, null, new Function1<Integer, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                String packageName = value.getPackageName();
                if (packageName == null) {
                    packageName = "";
                }
                Integer minCanLockVersion = value.getMinCanLockVersion();
                int iIntValue2 = minCanLockVersion != null ? minCanLockVersion.intValue() : Integer.MAX_VALUE;
                if (i == 0) {
                    this.getAppLockModel().removeAppLockList(packageName);
                    this.getAppLockModel().removeAlwaysVerifyAppLockList(packageName);
                } else {
                    AppLockListAdapter appLockListAdapter = this;
                    if (appLockListAdapter.verifyVersionCode(appLockListAdapter.getVersionCode(packageName), iIntValue2)) {
                        BuryDetail.lockApp(1);
                        if (i == 1) {
                            this.getAppLockModel().addAppLockList(packageName);
                            this.getAppLockModel().removeAlwaysVerifyAppLockList(packageName);
                        } else if (i != 2) {
                            MyLog.w("[Lc]::App", "未知应用锁类型 >>> " + i);
                        } else {
                            this.getAppLockModel().addAlwaysVerifyAppLockList(packageName);
                            this.getAppLockModel().removeAppLockList(packageName);
                        }
                    } else {
                        BuryDetail.lockApp(0);
                    }
                }
                value.setLockStatus(i);
                this.notifyItemChanged(position);
            }
        }, 4, null));
        Context context = getContext();
        if (context == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "context as FragmentActiv…y).supportFragmentManager");
        customDialogFragmentBuild.show(supportFragmentManager);
    }

    private final boolean verifyVersionCode(int versionCode, int minCanLockVersion) {
        if (versionCode == -1) {
            DialogUtil.showNoCallBackDialog(getContext(), "应用暂未安装");
            return false;
        }
        if (versionCode >= minCanLockVersion) {
            return true;
        }
        DialogUtil.showNoCallBackDialog(getContext(), "当前应用版本暂不支持应用锁");
        return false;
    }

    @Override
    public AppLockListViewHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new AppLockListViewHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_lock_list;
    }

    @Override
    public void onBindView(AppLockListViewHolder holder, final AppLockBean value, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getIvAppIcon().setImageBitmap(roundCrop(ApplicationManager.getAppIconHasDefault(value.getPackageName())));
        holder.getTvAppName().setText(value.getAppName());
        holder.getTvVersionHint().setText((char) 20165 + value.getMinCanLockVersionName() + "及以上版本支持该功能");
        TextView tvAppLockDesc = holder.getTvAppLockDesc();
        tvAppLockDesc.setText(value.getLockDesc());
        tvAppLockDesc.setTextColor(value.isLocked() ? COLOR_LOCKED : COLOR_DEF);
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        ViewExtKt.onClick(view, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                AppLockListAdapter.this.showConfirmDialog(value, position);
            }
        });
    }
}
