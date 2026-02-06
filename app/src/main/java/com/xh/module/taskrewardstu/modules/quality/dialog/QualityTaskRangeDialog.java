package com.xh.module.taskrewardstu.modules.quality.dialog;

import android.view.View;
import android.widget.TextView;
import com.xh.module.taskrewardpar.modules.quality.widget.QualityRangeSelectView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.base.dialog.BaseDialog;
import com.xh.module.taskrewardstu.base.dialog.BaseDialogWithViewModel;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.widget.SizeFrameLayout;
import com.xh.xhcore.common.util.XHScreenUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\fH\u0016J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\fH\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/QualityTaskRangeDialog;", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialogWithViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "defSelect", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "getDefSelect", "()Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "setDefSelect", "(Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;)V", "onSelectConfirm", "Lkotlin/Function1;", "", "getOnSelectConfirm", "()Lkotlin/jvm/functions/Function1;", "setOnSelectConfirm", "(Lkotlin/jvm/functions/Function1;)V", "qrsv", "Lcom/xh/module/taskrewardpar/modules/quality/widget/QualityRangeSelectView;", "getQrsv", "()Lcom/xh/module/taskrewardpar/modules/quality/widget/QualityRangeSelectView;", "qrsv$delegate", "Lkotlin/Lazy;", "getLayoutId", "", "initConfiguration", "configuration", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog$Configuration;", "initListener", "initView", "view", "Landroid/view/View;", "onConfirm", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskRangeDialog extends BaseDialogWithViewModel<BaseViewModel> {
    private QualityTaskRangeHelper.SelectRange defSelect;
    private Function1<? super QualityTaskRangeHelper.SelectRange, Unit> onSelectConfirm;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy qrsv = LazyKt.lazy(new Function0<QualityRangeSelectView>() {
        {
            super(0);
        }

        @Override
        public final QualityRangeSelectView invoke() {
            return (QualityRangeSelectView) this.this$0.findViewById(R.id.qrsv);
        }
    });

    private final QualityRangeSelectView getQrsv() {
        return (QualityRangeSelectView) this.qrsv.getValue();
    }

    private final void onConfirm() {
        QualityRangeSelectView qrsv = getQrsv();
        final QualityTaskRangeHelper.SelectRange select = qrsv == null ? null : qrsv.getSelect();
        if (select == null) {
            return;
        }
        select.checkUse(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                Function1<QualityTaskRangeHelper.SelectRange, Unit> onSelectConfirm = QualityTaskRangeDialog.this.getOnSelectConfirm();
                if (onSelectConfirm != null) {
                    onSelectConfirm.invoke(select);
                }
                QualityTaskRangeDialog.this.dismissDialog();
            }
        });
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

    public final QualityTaskRangeHelper.SelectRange getDefSelect() {
        return this.defSelect;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_quality_task_range;
    }

    public final Function1<QualityTaskRangeHelper.SelectRange, Unit> getOnSelectConfirm() {
        return this.onSelectConfirm;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.fullWidth().animFromBottom().setGravity(80);
    }

    @Override
    public void initListener() {
        super.initListener();
        TextView textView = (TextView) findViewById(R.id.tvNotSetScope);
        if (textView != null) {
            ViewExtendKt.shakeClickNoMsg(textView, new Function1<View, Unit>() {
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
                    QualityTaskRangeDialog.this.dismissDialog();
                }
            });
        }
        View viewFindViewById = findViewById(R.id.tv_dialog_cancel);
        if (viewFindViewById != null) {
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
                    QualityTaskRangeDialog.this.dismissDialog();
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.tv_dialog_confirm);
        if (viewFindViewById2 == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(viewFindViewById2, new Function1<View, Unit>() {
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
                QualityTaskRangeDialog.this.onConfirm();
            }
        });
    }

    @Override
    public void initView(View view) {
        QualityRangeSelectView qrsv;
        Intrinsics.checkNotNullParameter(view, "view");
        QualityTaskRangeHelper.SelectRange selectRange = this.defSelect;
        if (selectRange != null && (qrsv = getQrsv()) != null) {
            qrsv.bindSelect(selectRange);
        }
        SizeFrameLayout sizeFrameLayout = (SizeFrameLayout) findViewById(R.id.sflLayout);
        if (sizeFrameLayout == null) {
            return;
        }
        sizeFrameLayout.setMaxHeight((int) (XHScreenUtil.getScreenHeight() * 0.84f));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setDefSelect(QualityTaskRangeHelper.SelectRange selectRange) {
        this.defSelect = selectRange;
    }

    public final void setOnSelectConfirm(Function1<? super QualityTaskRangeHelper.SelectRange, Unit> function1) {
        this.onSelectConfirm = function1;
    }
}
