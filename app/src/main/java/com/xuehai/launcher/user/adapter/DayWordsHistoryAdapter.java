package com.xuehai.launcher.user.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.DayWords;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.user.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019Bc\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012:\b\u0002\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J \u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R@\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/user/adapter/DayWordsHistoryAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/DayWords;", "Lcom/xuehai/launcher/user/adapter/DayWordsHistoryAdapter$DayWordsHistoryViewHolder;", "context", "Landroid/content/Context;", "data", "", "isShowDate", "", "favoritesListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "", "position", "", "(Landroid/content/Context;Ljava/util/List;ZLkotlin/jvm/functions/Function2;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "onBindView", "holder", "DayWordsHistoryViewHolder", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DayWordsHistoryAdapter extends BaseRecyclerAdapter<DayWords, DayWordsHistoryViewHolder> {
    private final Function2<DayWords, Integer, Unit> favoritesListener;
    private final boolean isShowDate;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/user/adapter/DayWordsHistoryAdapter$DayWordsHistoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "contentTv", "Landroid/widget/TextView;", "getContentTv", "()Landroid/widget/TextView;", "dateTv", "getDateTv", "favoritesIv", "Landroid/widget/ImageView;", "getFavoritesIv", "()Landroid/widget/ImageView;", "sourceTv", "getSourceTv", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DayWordsHistoryViewHolder extends RecyclerView.ViewHolder {
        private final TextView contentTv;
        private final TextView dateTv;
        private final ImageView favoritesIv;
        private final TextView sourceTv;

        public DayWordsHistoryViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.contentTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.contentTv)");
            this.contentTv = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.sourceTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.sourceTv)");
            this.sourceTv = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.dateTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.dateTv)");
            this.dateTv = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.favoritesIv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.id.favoritesIv)");
            this.favoritesIv = (ImageView) viewFindViewById4;
        }

        public final TextView getContentTv() {
            return this.contentTv;
        }

        public final TextView getDateTv() {
            return this.dateTv;
        }

        public final ImageView getFavoritesIv() {
            return this.favoritesIv;
        }

        public final TextView getSourceTv() {
            return this.sourceTv;
        }
    }

    public DayWordsHistoryAdapter(Context context, List<? extends DayWords> list, boolean z, Function2<? super DayWords, ? super Integer, Unit> function2) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isShowDate = z;
        this.favoritesListener = function2;
    }

    public DayWordsHistoryAdapter(Context context, List list, boolean z, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, list, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : function2);
    }

    @Override
    public DayWordsHistoryViewHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new DayWordsHistoryViewHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_day_work_history;
    }

    @Override
    public void onBindView(DayWordsHistoryViewHolder holder, final DayWords value, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getContentTv().setText(value.getDayWordsContent());
        holder.getSourceTv().setText(value.getSource());
        TextView dateTv = holder.getDateTv();
        dateTv.setText(DayUtils.formatMonthAndDay(value.getDate()));
        ViewExtKt.showView(dateTv, Boolean.valueOf(this.isShowDate));
        final ImageView favoritesIv = holder.getFavoritesIv();
        favoritesIv.setSelected(value.isCollected());
        ViewExtKt.onClick(favoritesIv, new Function1<View, Unit>() {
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
                favoritesIv.setSelected(!r3.isSelected());
                Function2 function2 = this.favoritesListener;
                if (function2 != null) {
                    function2.invoke(value, Integer.valueOf(position));
                }
            }
        });
    }
}
