package com.xuehai.launcher.message;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.component.glide.GlideRoundTransform;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.message.vm.MessageDetailViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/message/MessageImageDetailFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "messageViewModel", "Lcom/xuehai/launcher/message/vm/MessageDetailViewModel;", "getMessageViewModel", "()Lcom/xuehai/launcher/message/vm/MessageDetailViewModel;", "setMessageViewModel", "(Lcom/xuehai/launcher/message/vm/MessageDetailViewModel;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageImageDetailFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public MessageDetailViewModel messageViewModel;

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final MessageDetailViewModel getMessageViewModel() {
        MessageDetailViewModel messageDetailViewModel = this.messageViewModel;
        if (messageDetailViewModel != null) {
            return messageDetailViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageViewModel");
        return null;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setMessageViewModel((MessageDetailViewModel) ViewModelFactoryKt.obtainViewModel(this, MessageDetailViewModel.class));
        return inflater.inflate(R.layout.message_detail_image_frag, container, false);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        MutableLiveData<MessageEntity> message = getMessageViewModel().getMessage();
        RequestManager requestManagerWith = Glide.with(getContext());
        MessageEntity messageEntity = (MessageEntity) LiveDataExtKt.get(message);
        requestManagerWith.load(messageEntity != null ? messageEntity.getImage() : null).transform(new GlideRoundTransform(getContext(), DisplayUtil.dp2px(getContext(), 10.0f))).placeholder(R.drawable.bg_corner_loding).diskCacheStrategy(DiskCacheStrategy.SOURCE).listener((RequestListener<? super String, GlideDrawable>) new RequestListener<String, GlideDrawable>() {
            @Override
            public boolean onException(Exception e, String model, Target<GlideDrawable> target, boolean isFirstResource) {
                ((LinearLayout) MessageImageDetailFragment.this._$_findCachedViewById(R.id.messageDetailImageErrorLayout)).setVisibility(0);
                return true;
            }

            @Override
            public boolean onResourceReady(GlideDrawable resource, String model, Target<GlideDrawable> target, boolean isFromMemoryCache, boolean isFirstResource) {
                return false;
            }
        }).into((ImageView) _$_findCachedViewById(R.id.messageDetailImageIv));
    }

    public final void setMessageViewModel(MessageDetailViewModel messageDetailViewModel) {
        Intrinsics.checkNotNullParameter(messageDetailViewModel, "<set-?>");
        this.messageViewModel = messageDetailViewModel;
    }
}
