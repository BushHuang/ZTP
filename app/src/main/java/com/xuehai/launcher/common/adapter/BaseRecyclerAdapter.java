package com.xuehai.launcher.common.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.zaze.utils.ZOnClickHelper;
import java.util.Collection;

public abstract class BaseRecyclerAdapter<V, H extends RecyclerView.ViewHolder> extends DataRecyclerAdapter<V, H> implements ResourceAdapter {
    private final Context context;
    private OnItemClickListener<V> onItemClickListener;

    public BaseRecyclerAdapter(Context context, Collection<? extends V> collection) {
        super(collection);
        this.context = context;
    }

    public abstract H createViewHolder(View view);

    @Override
    @Deprecated
    public <T extends View> T findView(View view, int i) {
        return (T) view.findViewById(i);
    }

    @Override
    public Bitmap getBitmap(int i) {
        return BitmapFactory.decodeResource(this.context.getResources(), i);
    }

    @Override
    public int getColor(int i) {
        return ContextCompat.getColor(this.context, i);
    }

    public Context getContext() {
        return this.context;
    }

    @Override
    public Drawable getDrawable(int i) {
        return ContextCompat.getDrawable(this.context, i);
    }

    @Override
    public String getString(int i, Object... objArr) {
        return this.context.getString(i, objArr);
    }

    public abstract int getViewLayoutId();

    public abstract void onBindView(H h, V v, int i);

    @Override
    public void onBindViewHolder(final H h, int i) {
        final V item = getItem(i);
        if (item != null) {
            ZOnClickHelper.setOnClickListener(h.itemView, new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    BaseRecyclerAdapter.this.onItemClickListener(view, item, h.getAdapterPosition());
                }
            });
            onBindView(h, item, i);
        }
    }

    @Override
    public H onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (H) createViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(getViewLayoutId(), viewGroup, false));
    }

    protected void onItemClickListener(View view, V v, int i) {
        OnItemClickListener<V> onItemClickListener = this.onItemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(view, v, i);
        }
    }

    public void setOnItemClickListener(OnItemClickListener<V> onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }
}
