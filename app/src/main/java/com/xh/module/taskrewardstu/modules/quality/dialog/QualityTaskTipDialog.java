package com.xh.module.taskrewardstu.modules.quality.dialog;

import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.base.dialog.BaseDialog;
import com.xh.module.taskrewardstu.base.dialog.BaseDialogWithViewModel;
import com.xh.module.taskrewardstu.modules.quality.net.QualityTaskTip;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/QualityTaskTipDialog;", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialogWithViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "photoIv", "Landroid/widget/ImageView;", "getPhotoIv", "()Landroid/widget/ImageView;", "photoIv$delegate", "Lkotlin/Lazy;", "tip", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskTip;", "getTip", "()Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskTip;", "setTip", "(Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskTip;)V", "getLayoutId", "", "initConfiguration", "", "configuration", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog$Configuration;", "initListener", "initTip", "initView", "view", "Landroid/view/View;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskTipDialog extends BaseDialogWithViewModel<BaseViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy photoIv = LazyKt.lazy(new Function0<ImageView>() {
        {
            super(0);
        }

        @Override
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R.id.iv_photo);
        }
    });
    private QualityTaskTip tip;

    private final ImageView getPhotoIv() {
        return (ImageView) this.photoIv.getValue();
    }

    private final void initTip(QualityTaskTip tip) {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Glide.with(getContext()).load(tip.getPictureUrl()).priority(Priority.IMMEDIATE).dontTransform().override(Integer.MIN_VALUE, Integer.MIN_VALUE).into(getPhotoIv()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl == null) {
            return;
        }
        ToastExtendKt.longToast$default(thM1515exceptionOrNullimpl.getMessage(), false, 1, (Object) null);
    }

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

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_quality_task_tip;
    }

    public final QualityTaskTip getTip() {
        return this.tip;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.fullScreen();
    }

    @Override
    public void initListener() {
        super.initListener();
        View viewFindViewById = findViewById(R.id.iv_close);
        if (viewFindViewById == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(viewFindViewById, new Function1<View, Unit>() {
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
                QualityTaskTipDialog.this.dismissDialog();
            }
        });
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        QualityTaskTip qualityTaskTip = this.tip;
        if (qualityTaskTip == null) {
            return;
        }
        initTip(qualityTaskTip);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setTip(QualityTaskTip qualityTaskTip) {
        this.tip = qualityTaskTip;
    }
}
