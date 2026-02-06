package com.xuehai.launcher.user.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.UserCenterItemBinding;
import com.zaze.utils.DisplayUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/user/utils/UserCenterItem;", "", "()V", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "DataItem", "EmptyItem", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class UserCenterItem {

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010%\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\u0013\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001a\u0010\u0017\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lcom/xuehai/launcher/user/utils/UserCenterItem$DataItem;", "Lcom/xuehai/launcher/user/utils/UserCenterItem;", "nameRes", "", "iconRes", "statusStr", "", "click", "Landroid/view/View$OnClickListener;", "(IILjava/lang/String;Landroid/view/View$OnClickListener;)V", "arrowEnable", "", "getArrowEnable", "()Z", "setArrowEnable", "(Z)V", "getClick", "()Landroid/view/View$OnClickListener;", "setClick", "(Landroid/view/View$OnClickListener;)V", "groupBottom", "getGroupBottom", "setGroupBottom", "groupTop", "getGroupTop", "setGroupTop", "getIconRes", "()I", "getNameRes", "getStatusStr", "()Ljava/lang/String;", "setStatusStr", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "equals", "other", "", "hashCode", "toString", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DataItem extends UserCenterItem {
        private boolean arrowEnable;
        private View.OnClickListener click;
        private boolean groupBottom;
        private boolean groupTop;
        private final int iconRes;
        private final int nameRes;
        private String statusStr;

        public DataItem(int i, int i2, String str, View.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(str, "statusStr");
            this.nameRes = i;
            this.iconRes = i2;
            this.statusStr = str;
            this.click = onClickListener;
            this.arrowEnable = true;
        }

        public DataItem(int i, int i2, String str, View.OnClickListener onClickListener, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? null : onClickListener);
        }

        public static DataItem copy$default(DataItem dataItem, int i, int i2, String str, View.OnClickListener onClickListener, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = dataItem.nameRes;
            }
            if ((i3 & 2) != 0) {
                i2 = dataItem.iconRes;
            }
            if ((i3 & 4) != 0) {
                str = dataItem.statusStr;
            }
            if ((i3 & 8) != 0) {
                onClickListener = dataItem.click;
            }
            return dataItem.copy(i, i2, str, onClickListener);
        }

        public final int getNameRes() {
            return this.nameRes;
        }

        public final int getIconRes() {
            return this.iconRes;
        }

        public final String getStatusStr() {
            return this.statusStr;
        }

        public final View.OnClickListener getClick() {
            return this.click;
        }

        public final DataItem copy(int nameRes, int iconRes, String statusStr, View.OnClickListener click) {
            Intrinsics.checkNotNullParameter(statusStr, "statusStr");
            return new DataItem(nameRes, iconRes, statusStr, click);
        }

        @Override
        public View create(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            UserCenterItemBinding userCenterItemBindingInflate = UserCenterItemBinding.inflate(LayoutInflater.from(context), null, false);
            Intrinsics.checkNotNullExpressionValue(userCenterItemBindingInflate, "inflate(\n               …      false\n            )");
            View root = userCenterItemBindingInflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "binding.root");
            root.setTag(this.nameRes, userCenterItemBindingInflate.userCenterItemArrowTv);
            root.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DisplayUtil.pxFromDp$default(80.0f, null, 2, null)));
            if (this.click == null) {
                root.setClickable(false);
            } else {
                root.setClickable(true);
                ViewExtKt.onClick(root, new Function1<View, Unit>() {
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
                        View.OnClickListener click = this.this$0.getClick();
                        if (click != null) {
                            click.onClick(view);
                        }
                    }
                });
            }
            userCenterItemBindingInflate.userCenterItemIconIv.setImageResource(this.iconRes);
            userCenterItemBindingInflate.userCenterItemNameTv.setText(context.getString(this.nameRes));
            userCenterItemBindingInflate.userCenterItemArrowTv.setText(this.statusStr);
            if (this.arrowEnable) {
                userCenterItemBindingInflate.userCenterItemArrowTv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.arrow_next_ic, 0);
            } else {
                userCenterItemBindingInflate.userCenterItemArrowTv.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            return root;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataItem)) {
                return false;
            }
            DataItem dataItem = (DataItem) other;
            return this.nameRes == dataItem.nameRes && this.iconRes == dataItem.iconRes && Intrinsics.areEqual(this.statusStr, dataItem.statusStr) && Intrinsics.areEqual(this.click, dataItem.click);
        }

        public final boolean getArrowEnable() {
            return this.arrowEnable;
        }

        public final View.OnClickListener getClick() {
            return this.click;
        }

        public final boolean getGroupBottom() {
            return this.groupBottom;
        }

        public final boolean getGroupTop() {
            return this.groupTop;
        }

        public final int getIconRes() {
            return this.iconRes;
        }

        public final int getNameRes() {
            return this.nameRes;
        }

        public final String getStatusStr() {
            return this.statusStr;
        }

        public int hashCode() {
            int iHashCode = ((((this.nameRes * 31) + this.iconRes) * 31) + this.statusStr.hashCode()) * 31;
            View.OnClickListener onClickListener = this.click;
            return iHashCode + (onClickListener == null ? 0 : onClickListener.hashCode());
        }

        public final void setArrowEnable(boolean z) {
            this.arrowEnable = z;
        }

        public final void setClick(View.OnClickListener onClickListener) {
            this.click = onClickListener;
        }

        public final void setGroupBottom(boolean z) {
            this.groupBottom = z;
        }

        public final void setGroupTop(boolean z) {
            this.groupTop = z;
        }

        public final void setStatusStr(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.statusStr = str;
        }

        public String toString() {
            return "DataItem(nameRes=" + this.nameRes + ", iconRes=" + this.iconRes + ", statusStr=" + this.statusStr + ", click=" + this.click + ')';
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/user/utils/UserCenterItem$EmptyItem;", "Lcom/xuehai/launcher/user/utils/UserCenterItem;", "height", "", "(I)V", "getHeight", "()I", "component1", "copy", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "equals", "", "other", "", "hashCode", "toString", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class EmptyItem extends UserCenterItem {
        private final int height;

        public EmptyItem() {
            this(0, 1, null);
        }

        public EmptyItem(int i) {
            this.height = i;
        }

        public EmptyItem(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i);
        }

        public static EmptyItem copy$default(EmptyItem emptyItem, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = emptyItem.height;
            }
            return emptyItem.copy(i);
        }

        public final int getHeight() {
            return this.height;
        }

        public final EmptyItem copy(int height) {
            return new EmptyItem(height);
        }

        @Override
        public View create(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Space space = new Space(context);
            space.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DisplayUtil.pxFromDp$default(this.height, null, 2, null)));
            return space;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EmptyItem) && this.height == ((EmptyItem) other).height;
        }

        public final int getHeight() {
            return this.height;
        }

        public int hashCode() {
            return this.height;
        }

        public String toString() {
            return "EmptyItem(height=" + this.height + ')';
        }
    }

    public View create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new View(context);
    }
}
