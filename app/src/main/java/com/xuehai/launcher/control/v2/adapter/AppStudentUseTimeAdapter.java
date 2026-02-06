package com.xuehai.launcher.control.v2.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import com.xuehai.launcher.control.v2.utils.CustomAvatarDrawable;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/AppStudentUseTimeAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity;", "Lcom/xuehai/launcher/control/v2/adapter/AppStudentUseTimeAdapter$AppStudentUserTimeHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/Collection;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "AppStudentUserTimeHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppStudentUseTimeAdapter extends BaseRecyclerAdapter<StudentControlInfoEntity, AppStudentUserTimeHolder> {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/AppStudentUseTimeAdapter$AppStudentUserTimeHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "ivHeader", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "getIvHeader", "()Landroid/widget/ImageView;", "tvDec", "Landroid/widget/TextView;", "getTvDec", "()Landroid/widget/TextView;", "tvName", "getTvName", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AppStudentUserTimeHolder extends RecyclerView.ViewHolder {
        private final ImageView ivHeader;
        private final TextView tvDec;
        private final TextView tvName;

        public AppStudentUserTimeHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.tvName = (TextView) view.findViewById(R.id.tv_student_name);
            this.ivHeader = (ImageView) view.findViewById(R.id.iv_student_header);
            this.tvDec = (TextView) view.findViewById(R.id.tv_switch_dec);
        }

        public final ImageView getIvHeader() {
            return this.ivHeader;
        }

        public final TextView getTvDec() {
            return this.tvDec;
        }

        public final TextView getTvName() {
            return this.tvName;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PersonControlStateEnum.values().length];
            iArr[PersonControlStateEnum.PERSON_CLOSE.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AppStudentUseTimeAdapter(Context context, Collection<StudentControlInfoEntity> collection) {
        super(context, collection);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override
    public AppStudentUserTimeHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new AppStudentUserTimeHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_student_use_time;
    }

    @Override
    public void onBindView(AppStudentUserTimeHolder holder, StudentControlInfoEntity value, int position) {
        StudentControlInfoEntity.UserAuthResponse userAuthResponse;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        ImageView ivHeader = holder.getIvHeader();
        String userName = value.getUserName();
        Long userId = value.getUserId();
        ivHeader.setImageDrawable(new CustomAvatarDrawable(userName, userId != null ? userId.longValue() : 0L));
        holder.getTvName().setText(value.getUserName());
        holder.getTvDec().setText("");
        List<StudentControlInfoEntity.UserAuthResponse> userAuthResponses = value.getUserAuthResponses();
        if (userAuthResponses == null || (userAuthResponse = (StudentControlInfoEntity.UserAuthResponse) CollectionsKt.firstOrNull((List) userAuthResponses)) == null) {
            return;
        }
        PersonControlStateEnum.Companion companion = PersonControlStateEnum.INSTANCE;
        Integer forceAll = userAuthResponse.getForceAll();
        PersonControlStateEnum enumByCode = companion.getEnumByCode(Integer.valueOf(forceAll != null ? forceAll.intValue() : 0));
        TextView tvDec = holder.getTvDec();
        tvDec.setTextColor(ContextCompat.getColor(tvDec.getContext(), WhenMappings.$EnumSwitchMapping$0[enumByCode.ordinal()] == 1 ? R.color.red : R.color.color_BBBBBB));
        tvDec.setText(enumByCode == PersonControlStateEnum.PERSON_OBEY ? "" : enumByCode.getDec());
    }
}
