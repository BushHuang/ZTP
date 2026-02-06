package com.xuehai.launcher.control.v2.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.StudentSimpleInfo;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.utils.CustomAvatarDrawable;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u001f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/StudentListAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/StudentSimpleInfo;", "Lcom/xuehai/launcher/control/v2/adapter/StudentListAdapter$StudentListHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/Collection;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "StudentListHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentListAdapter extends BaseRecyclerAdapter<StudentSimpleInfo, StudentListHolder> {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/StudentListAdapter$StudentListHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "headerView", "Landroid/widget/ImageView;", "getHeaderView", "()Landroid/widget/ImageView;", "nameView", "Landroid/widget/TextView;", "getNameView", "()Landroid/widget/TextView;", "studentIcon", "getStudentIcon", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class StudentListHolder extends RecyclerView.ViewHolder {
        private final ImageView headerView;
        private final TextView nameView;
        private final ImageView studentIcon;

        public StudentListHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.iv_student_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.iv_student_header)");
            this.headerView = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_student_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.tv_student_name)");
            this.nameView = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.iv_student_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.iv_student_icon)");
            this.studentIcon = (ImageView) viewFindViewById3;
        }

        public final ImageView getHeaderView() {
            return this.headerView;
        }

        public final TextView getNameView() {
            return this.nameView;
        }

        public final ImageView getStudentIcon() {
            return this.studentIcon;
        }
    }

    public StudentListAdapter(Context context, Collection<StudentSimpleInfo> collection) {
        super(context, collection);
    }

    @Override
    public StudentListHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new StudentListHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_student_info;
    }

    @Override
    public void onBindView(StudentListHolder holder, StudentSimpleInfo value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        String name = value.getName();
        Long id = value.getId();
        holder.getHeaderView().setImageDrawable(new CustomAvatarDrawable(name, id != null ? id.longValue() : 0L));
        holder.getNameView().setText(value.getName());
        String brandIcon = value.getBrandIcon();
        if (brandIcon == null || brandIcon.length() == 0) {
            ViewExtKt.showView(holder.getStudentIcon(), false);
        } else {
            ViewExtKt.showView(holder.getStudentIcon(), true);
            Glide.with(getContext()).load(value.getBrandIcon()).centerCrop().into(holder.getStudentIcon());
        }
    }
}
