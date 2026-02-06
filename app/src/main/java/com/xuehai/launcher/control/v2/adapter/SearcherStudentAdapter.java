package com.xuehai.launcher.control.v2.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xuehai.launcher.common.data.entity.SearchStudentEntity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.utils.CustomAvatarDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/SearcherStudentAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xuehai/launcher/common/data/entity/SearchStudentEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SearcherStudentAdapter extends BaseQuickAdapter<SearchStudentEntity, BaseViewHolder> {
    public SearcherStudentAdapter() {
        super(R.layout.item_student_info, null, 2, 0 == true ? 1 : 0);
    }

    @Override
    protected void convert(BaseViewHolder holder, SearchStudentEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        String stuName = item.getStuName();
        Long stuId = item.getStuId();
        holder.setImageDrawable(R.id.iv_student_header, new CustomAvatarDrawable(stuName, stuId != null ? stuId.longValue() : 0L));
        holder.setText(R.id.tv_student_name, item.getStuName());
        ImageView imageView = (ImageView) holder.getView(R.id.iv_student_icon);
        String brandIcon = item.getBrandIcon();
        if (brandIcon == null || brandIcon.length() == 0) {
            ViewExtKt.showView(imageView, false);
        } else {
            ViewExtKt.showView(imageView, true);
            Glide.with(getContext()).load(item.getBrandIcon()).centerCrop().into(imageView);
        }
    }
}
