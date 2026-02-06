package com.xuehai.launcher.user.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.signature.StringSignature;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.AvatarEntity;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.user.R;
import com.xuehai.provider.core.font.FontProvider;
import com.xuehai.provider.core.font.FontType;
import com.xuehai.provider.utils.CPVDAvatar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\nH\u0016J \u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\nH\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/user/adapter/ChoiceAvatarAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/AvatarEntity;", "Lcom/xuehai/launcher/user/adapter/ChoiceAvatarAdapter$ChoiceAvatarViewHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/List;)V", "currentChoice", "", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "onBindView", "", "holder", "value", "position", "onItemClickListener", "v", "ChoiceAvatarViewHolder", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChoiceAvatarAdapter extends BaseRecyclerAdapter<AvatarEntity, ChoiceAvatarViewHolder> {
    private int currentChoice;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\r0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/user/adapter/ChoiceAvatarAdapter$ChoiceAvatarViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "userAvatarIv", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "getUserAvatarIv", "()Landroid/widget/ImageView;", "userAvatarSelectedIv", "getUserAvatarSelectedIv", "userAvatarTagIv", "Landroid/widget/TextView;", "getUserAvatarTagIv", "()Landroid/widget/TextView;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ChoiceAvatarViewHolder extends RecyclerView.ViewHolder {
        private final ImageView userAvatarIv;
        private final ImageView userAvatarSelectedIv;
        private final TextView userAvatarTagIv;

        public ChoiceAvatarViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.userAvatarIv = (ImageView) view.findViewById(R.id.userAvatarIv);
            this.userAvatarTagIv = (TextView) view.findViewById(R.id.userAvatarTagIv);
            this.userAvatarSelectedIv = (ImageView) view.findViewById(R.id.userAvatarSelectedIv);
        }

        public final ImageView getUserAvatarIv() {
            return this.userAvatarIv;
        }

        public final ImageView getUserAvatarSelectedIv() {
            return this.userAvatarSelectedIv;
        }

        public final TextView getUserAvatarTagIv() {
            return this.userAvatarTagIv;
        }
    }

    public ChoiceAvatarAdapter(Context context, List<? extends AvatarEntity> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        this.currentChoice = -1;
        int size = getDataList().size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(SessionData.INSTANCE.getAvatarPath(), getDataList().get(i).getPath())) {
                this.currentChoice = i;
                return;
            }
        }
    }

    @Override
    public ChoiceAvatarViewHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new ChoiceAvatarViewHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.user_avatar_item;
    }

    @Override
    public void onBindView(ChoiceAvatarViewHolder holder, AvatarEntity value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        RequestManager requestManagerWith = Glide.with(getContext());
        String path = value.getPath();
        if (path == null) {
            path = "";
        }
        DrawableRequestBuilder<String> drawableRequestBuilderDiskCacheStrategy = requestManagerWith.load(path).diskCacheStrategy(DiskCacheStrategy.ALL);
        String md5 = value.getMd5();
        if (md5 == null) {
            md5 = "";
        }
        drawableRequestBuilderDiskCacheStrategy.signature((Key) new StringSignature(md5)).placeholder(R.mipmap.touxiang_zwf_icon).error(SessionData.isStudent() ? R.drawable.ic_circle_white : R.mipmap.touxiang_zwf_icon).into(holder.getUserAvatarIv());
        if (this.currentChoice == position) {
            holder.getUserAvatarSelectedIv().setVisibility(0);
        } else {
            holder.getUserAvatarSelectedIv().setVisibility(8);
        }
        if (!SessionData.isStudent()) {
            holder.getUserAvatarTagIv().setText("");
            return;
        }
        holder.getUserAvatarTagIv().setText(CPVDAvatar.subLast2(SessionData.getUsername()));
        holder.getUserAvatarTagIv().setTypeface(FontProvider.getTypeface(FontType.SANS_REGULAR));
        holder.getUserAvatarTagIv().setIncludeFontPadding(false);
    }

    @Override
    protected void onItemClickListener(View v, AvatarEntity value, int position) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = this.currentChoice;
        if (position != i) {
            this.currentChoice = position;
            notifyItemChanged(i);
            notifyItemChanged(this.currentChoice);
        }
        super.onItemClickListener(v, (View) value, position);
    }
}
