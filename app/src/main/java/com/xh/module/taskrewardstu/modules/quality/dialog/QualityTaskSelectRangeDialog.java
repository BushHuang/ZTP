package com.xh.module.taskrewardstu.modules.quality.dialog;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.dialog.BaseDialog;
import com.xh.module.taskrewardstu.base.dialog.BaseDialogWithViewModel;
import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import com.xh.module.taskrewardstu.modules.quality.event.QualitySelectRangeResultEvent;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper;
import com.xh.module.taskrewardstu.modules.quality.net.QualityBook;
import com.xh.module.taskrewardstu.modules.quality.viewmodels.QualityTaskSelectRangeVM;
import com.xh.module.taskrewardstu.modules.quality.widget.catalog.QualityRangeCatalogSelectView;
import com.xh.module.taskrewardstu.modules.quality.widget.catalog.bean.CatalogWarp;
import com.xh.module.taskrewardstu.widget.StateView;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<BS\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f¢\u0006\u0002\u0010\u0012J\b\u0010)\u001a\u00020\u0011H\u0003J\u0010\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\nH\u0002J\b\u0010,\u001a\u00020\bH\u0016J\b\u0010-\u001a\u00020\u0011H\u0002J\u0010\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u000200H\u0014J\b\u00101\u001a\u00020\u0011H\u0016J\u0010\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020\u0011H\u0002J\b\u00106\u001a\u00020\u0011H\u0002J\u0012\u00107\u001a\u00020\u00112\b\b\u0002\u00108\u001a\u00020\bH\u0002J\b\u00109\u001a\u00020\u0011H\u0002J\b\u0010:\u001a\u00020\u0011H\u0002J\b\u0010;\u001a\u00020\rH\u0002R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b \u0010!R\u001d\u0010#\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b$\u0010!R\u001d\u0010&\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0018\u001a\u0004\b'\u0010!R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/QualityTaskSelectRangeDialog;", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialogWithViewModel;", "Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM;", "manager", "Landroidx/fragment/app/FragmentManager;", "type", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "maxCount", "", "defRange", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "defSelectCatalog", "", "", "onChoiceCallback", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/quality/event/QualitySelectRangeResultEvent;", "", "(Landroidx/fragment/app/FragmentManager;Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;ILcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "catalogSelectView", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/QualityRangeCatalogSelectView;", "getCatalogSelectView", "()Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/QualityRangeCatalogSelectView;", "catalogSelectView$delegate", "Lkotlin/Lazy;", "stateView", "Lcom/xh/module/taskrewardstu/widget/StateView;", "getStateView", "()Lcom/xh/module/taskrewardstu/widget/StateView;", "stateView$delegate", "tvCanChoiceCount", "Landroid/widget/TextView;", "getTvCanChoiceCount", "()Landroid/widget/TextView;", "tvCanChoiceCount$delegate", "tvConfirm", "getTvConfirm", "tvConfirm$delegate", "tvRange", "getTvRange", "tvRange$delegate", "bindLiveDate", "changeRange", "selectRange", "getLayoutId", "initCatalogSelectView", "initConfiguration", "configuration", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog$Configuration;", "initListener", "initView", "view", "Landroid/view/View;", "onNotSetScope", "onSave", "onUpdateSelectChange", "count", "setScopeChoiceCount", "showQualityTaskRangeDialog", "unitName", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskSelectRangeDialog extends BaseDialogWithViewModel<QualityTaskSelectRangeVM> {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache;

    private final Lazy catalogSelectView;
    private final QualityTaskRangeHelper.SelectRange defRange;
    private final List<String> defSelectCatalog;
    private final FragmentManager manager;
    private final int maxCount;
    private final Function1<QualitySelectRangeResultEvent, Unit> onChoiceCallback;

    private final Lazy stateView;

    private final Lazy tvCanChoiceCount;

    private final Lazy tvConfirm;

    private final Lazy tvRange;
    private final QualityTaskTypeEnum type;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jh\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014H\u0007¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/QualityTaskSelectRangeDialog$Companion;", "", "()V", "showQualityTaskSelectRangeDialog", "", "fm", "Landroidx/fragment/app/FragmentManager;", "type", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "maxCount", "", "range", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "selectCatalog", "", "", "onChoiceCallback", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/quality/event/QualitySelectRangeResultEvent;", "dismissBlock", "Lkotlin/Function0;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void showQualityTaskSelectRangeDialog(FragmentManager fm, QualityTaskTypeEnum type, int maxCount, QualityTaskRangeHelper.SelectRange range, List<String> selectCatalog, Function1<? super QualitySelectRangeResultEvent, Unit> onChoiceCallback, Function0<Unit> dismissBlock) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(type, "type");
            QualityTaskSelectRangeDialog qualityTaskSelectRangeDialog = new QualityTaskSelectRangeDialog(fm, type, maxCount, range, selectCatalog, onChoiceCallback);
            qualityTaskSelectRangeDialog.setDismissAction(dismissBlock);
            qualityTaskSelectRangeDialog.show(fm);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QualityTaskTypeEnum.values().length];
            iArr[QualityTaskTypeEnum.TASK_GU_WEN_TONG.ordinal()] = 1;
            iArr[QualityTaskTypeEnum.TASK_HAN_ZI_TING_XIE.ordinal()] = 2;
            iArr[QualityTaskTypeEnum.TASK_GU_SHI_TONG.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public QualityTaskSelectRangeDialog(FragmentManager fragmentManager, QualityTaskTypeEnum qualityTaskTypeEnum, int i, QualityTaskRangeHelper.SelectRange selectRange, List<String> list, Function1<? super QualitySelectRangeResultEvent, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragmentManager, "manager");
        Intrinsics.checkNotNullParameter(qualityTaskTypeEnum, "type");
        this._$_findViewCache = new LinkedHashMap();
        this.manager = fragmentManager;
        this.type = qualityTaskTypeEnum;
        this.maxCount = i;
        this.defRange = selectRange;
        this.defSelectCatalog = list;
        this.onChoiceCallback = function1;
        this.tvCanChoiceCount = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvCanChoiceCount);
            }
        });
        this.tvRange = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvRange);
            }
        });
        this.catalogSelectView = LazyKt.lazy(new Function0<QualityRangeCatalogSelectView>() {
            {
                super(0);
            }

            @Override
            public final QualityRangeCatalogSelectView invoke() {
                return (QualityRangeCatalogSelectView) this.this$0.findViewById(R.id.catalogSelectView);
            }
        });
        this.stateView = LazyKt.lazy(new Function0<StateView>() {
            {
                super(0);
            }

            @Override
            public final StateView invoke() {
                return (StateView) this.this$0.findViewById(R.id.stateView);
            }
        });
        this.tvConfirm = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvConfirm);
            }
        });
    }

    public QualityTaskSelectRangeDialog(FragmentManager fragmentManager, QualityTaskTypeEnum qualityTaskTypeEnum, int i, QualityTaskRangeHelper.SelectRange selectRange, List list, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentManager, qualityTaskTypeEnum, i, (i2 & 8) != 0 ? null : selectRange, (i2 & 16) != 0 ? null : list, (i2 & 32) != 0 ? null : function1);
    }

    private final void bindLiveDate() {
        QualityTaskSelectRangeDialog qualityTaskSelectRangeDialog = this;
        getMViewModel().getRangeLV().observe(qualityTaskSelectRangeDialog, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                QualityTaskSelectRangeDialog.m140bindLiveDate$lambda0(this.f$0, (QualityTaskRangeHelper.SelectRange) obj);
            }
        });
        getMViewModel().getBookStateLV().observe(qualityTaskSelectRangeDialog, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                QualityTaskSelectRangeDialog.m141bindLiveDate$lambda1(this.f$0, (QualityTaskSelectRangeVM.BookState) obj);
            }
        });
    }

    private static final void m140bindLiveDate$lambda0(QualityTaskSelectRangeDialog qualityTaskSelectRangeDialog, QualityTaskRangeHelper.SelectRange selectRange) {
        Intrinsics.checkNotNullParameter(qualityTaskSelectRangeDialog, "this$0");
        if (selectRange == null) {
            TextView tvRange = qualityTaskSelectRangeDialog.getTvRange();
            if (tvRange == null) {
                return;
            }
            tvRange.setText("请选择范围");
            return;
        }
        TextView tvRange2 = qualityTaskSelectRangeDialog.getTvRange();
        if (tvRange2 == null) {
            return;
        }
        tvRange2.setText(QualityTaskRangeHelper.SelectRange.toShow$default(selectRange, null, 1, null));
    }

    private static final void m141bindLiveDate$lambda1(final QualityTaskSelectRangeDialog qualityTaskSelectRangeDialog, QualityTaskSelectRangeVM.BookState bookState) {
        Intrinsics.checkNotNullParameter(qualityTaskSelectRangeDialog, "this$0");
        if (Intrinsics.areEqual(bookState, QualityTaskSelectRangeVM.BookState.Clear.INSTANCE)) {
            StateView stateView = qualityTaskSelectRangeDialog.getStateView();
            if (stateView != null) {
                stateView.showSuccess();
            }
            QualityRangeCatalogSelectView catalogSelectView = qualityTaskSelectRangeDialog.getCatalogSelectView();
            if (catalogSelectView == null) {
                return;
            }
            catalogSelectView.clearData();
            return;
        }
        if (bookState instanceof QualityTaskSelectRangeVM.BookState.Error) {
            StateView stateView2 = qualityTaskSelectRangeDialog.getStateView();
            if (stateView2 == null) {
                return;
            }
            stateView2.showError(((QualityTaskSelectRangeVM.BookState.Error) bookState).getMsg(), new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    this.this$0.getMViewModel().retry();
                }
            });
            return;
        }
        if (bookState instanceof QualityTaskSelectRangeVM.BookState.Success) {
            QualityRangeCatalogSelectView catalogSelectView2 = qualityTaskSelectRangeDialog.getCatalogSelectView();
            if (catalogSelectView2 != null) {
                catalogSelectView2.setData(((QualityTaskSelectRangeVM.BookState.Success) bookState).getBook(), qualityTaskSelectRangeDialog.getMViewModel().getSupAll());
            }
            List<CatalogWarp> catalogWarps = ((QualityTaskSelectRangeVM.BookState.Success) bookState).getBook().getCatalogWarps();
            if (catalogWarps == null || catalogWarps.isEmpty()) {
                StateView stateView3 = qualityTaskSelectRangeDialog.getStateView();
                if (stateView3 == null) {
                    return;
                }
                stateView3.showEmpty("暂无数据");
                return;
            }
            StateView stateView4 = qualityTaskSelectRangeDialog.getStateView();
            if (stateView4 == null) {
                return;
            }
            stateView4.showSuccess();
        }
    }

    private final void changeRange(QualityTaskRangeHelper.SelectRange selectRange) {
        showCurrentDialog();
        getMViewModel().changeRange(selectRange);
    }

    private final QualityRangeCatalogSelectView getCatalogSelectView() {
        return (QualityRangeCatalogSelectView) this.catalogSelectView.getValue();
    }

    private final StateView getStateView() {
        return (StateView) this.stateView.getValue();
    }

    private final TextView getTvCanChoiceCount() {
        return (TextView) this.tvCanChoiceCount.getValue();
    }

    private final TextView getTvConfirm() {
        return (TextView) this.tvConfirm.getValue();
    }

    private final TextView getTvRange() {
        return (TextView) this.tvRange.getValue();
    }

    private final void initCatalogSelectView() {
        QualityRangeCatalogSelectView catalogSelectView = getCatalogSelectView();
        if (catalogSelectView == null) {
            return;
        }
        catalogSelectView.bindCallBack(new QualityRangeCatalogSelectView.CallBack() {
            @Override
            public boolean onCheckCanSelect(int count, CatalogWarp item, int position) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (count != QualityTaskSelectRangeDialog.this.maxCount) {
                    return QualityRangeCatalogSelectView.CallBack.DefaultImpls.onCheckCanSelect(this, count, item, position);
                }
                if (QualityTaskSelectRangeDialog.this.maxCount == 1) {
                    QualityRangeCatalogSelectView catalogSelectView2 = QualityTaskSelectRangeDialog.this.getCatalogSelectView();
                    if (catalogSelectView2 != null) {
                        QualityRangeCatalogSelectView.cancelAllSelect$default(catalogSelectView2, false, 1, null);
                    }
                    return true;
                }
                ToastExtendKt.toast("已选择" + QualityTaskSelectRangeDialog.this.maxCount + QualityTaskSelectRangeDialog.this.unitName() + "，请取消后再选择", true);
                return false;
            }

            @Override
            public void onSelectChange(int count) {
                QualityTaskSelectRangeDialog.this.onUpdateSelectChange(count);
            }
        });
    }

    private final void onNotSetScope() {
        QualitySelectRangeResultEvent qualitySelectRangeResultEvent = new QualitySelectRangeResultEvent(this.type, null, null, null, null, 30, null);
        Function1<QualitySelectRangeResultEvent, Unit> function1 = this.onChoiceCallback;
        if (function1 != null) {
            function1.invoke(qualitySelectRangeResultEvent);
        } else {
            EventBusUtil.send(qualitySelectRangeResultEvent);
        }
        dismissDialog();
    }

    private final void onSave() {
        QualityTaskRangeHelper.SelectRange range;
        int size;
        QualityTaskTypeEnum type = getMViewModel().getType();
        if (type == null || (range = getMViewModel().getRange()) == null) {
            return;
        }
        QualityRangeCatalogSelectView catalogSelectView = getCatalogSelectView();
        QualityBook qualityBook = catalogSelectView == null ? null : catalogSelectView.get_qualityBook();
        if (qualityBook == null) {
            return;
        }
        QualityRangeCatalogSelectView catalogSelectView2 = getCatalogSelectView();
        List<CatalogWarp> select = catalogSelectView2 == null ? null : catalogSelectView2.getSelect();
        if (select == null || (size = select.size()) == 0) {
            return;
        }
        if (QualityTaskTypeEnum.TASK_GU_SHI_TONG == type && size != this.maxCount) {
            ToastExtendKt.toast$default("当前所选不足" + this.maxCount + unitName(), false, 1, (Object) null);
            return;
        }
        String bookId = qualityBook.getBookId();
        String str = bookId == null ? "" : bookId;
        String bookName = qualityBook.getBookName();
        if (bookName == null) {
            bookName = "";
        }
        QualitySelectRangeResultEvent qualitySelectRangeResultEvent = new QualitySelectRangeResultEvent(type, range, str, bookName, select);
        Function1<QualitySelectRangeResultEvent, Unit> function1 = this.onChoiceCallback;
        if (function1 != null) {
            function1.invoke(qualitySelectRangeResultEvent);
        } else {
            EventBusUtil.send(qualitySelectRangeResultEvent);
        }
        dismissDialog();
    }

    private final void onUpdateSelectChange(int count) {
        CharSequence charSequence;
        TextView tvConfirm = getTvConfirm();
        if (tvConfirm == null) {
            return;
        }
        if (QualityTaskTypeEnum.TASK_GU_SHI_TONG == this.type) {
            tvConfirm.setEnabled(count == this.maxCount);
            charSequence = "确定(已选" + count + unitName() + ')';
        } else {
            tvConfirm.setEnabled(count > 0);
        }
        tvConfirm.setText(charSequence);
    }

    static void onUpdateSelectChange$default(QualityTaskSelectRangeDialog qualityTaskSelectRangeDialog, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        qualityTaskSelectRangeDialog.onUpdateSelectChange(i);
    }

    private final void setScopeChoiceCount() {
        String str = "请选择 " + this.maxCount + ' ' + unitName() + "古诗";
        TextView tvCanChoiceCount = getTvCanChoiceCount();
        if (tvCanChoiceCount == null) {
            return;
        }
        tvCanChoiceCount.setText(str);
    }

    private final void showQualityTaskRangeDialog() {
        hideCurrentDialog();
        QualityTaskRangeHelper.SelectRange range = getMViewModel().getRange();
        QualityTaskRangeDialog qualityTaskRangeDialog = new QualityTaskRangeDialog();
        qualityTaskRangeDialog.setDefSelect(range);
        qualityTaskRangeDialog.setOnSelectConfirm(new Function1<QualityTaskRangeHelper.SelectRange, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(QualityTaskRangeHelper.SelectRange selectRange) {
                invoke2(selectRange);
                return Unit.INSTANCE;
            }

            public final void invoke2(QualityTaskRangeHelper.SelectRange selectRange) {
                Intrinsics.checkNotNullParameter(selectRange, "it");
                this.this$0.changeRange(selectRange);
            }
        });
        qualityTaskRangeDialog.setDismissAction(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.showCurrentDialog();
            }
        });
        qualityTaskRangeDialog.show(this.manager);
    }

    @JvmStatic
    public static final void showQualityTaskSelectRangeDialog(FragmentManager fragmentManager, QualityTaskTypeEnum qualityTaskTypeEnum, int i, QualityTaskRangeHelper.SelectRange selectRange, List<String> list, Function1<? super QualitySelectRangeResultEvent, Unit> function1, Function0<Unit> function0) {
        INSTANCE.showQualityTaskSelectRangeDialog(fragmentManager, qualityTaskTypeEnum, i, selectRange, list, function1, function0);
    }

    private final String unitName() {
        return this.type.getUnitEnum().getUnitName();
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
        return R.layout.taskrewardstu_dialog_quality_task_select_range;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.fullWidth().setGravity(80).animFromBottom();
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
                    QualityTaskSelectRangeDialog.this.onNotSetScope();
                }
            });
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.llRange);
        if (linearLayout != null) {
            ViewExtendKt.shakeClickNoMsg(linearLayout, new Function1<View, Unit>() {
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
                    QualityTaskSelectRangeDialog.this.showQualityTaskRangeDialog();
                }
            });
        }
        TextView textView2 = (TextView) findViewById(R.id.tvCancel);
        if (textView2 != null) {
            ViewExtendKt.shakeClickNoMsg(textView2, new Function1<View, Unit>() {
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
                    QualityTaskSelectRangeDialog.this.dismissDialog();
                }
            });
        }
        TextView tvConfirm = getTvConfirm();
        if (tvConfirm == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(tvConfirm, new Function1<View, Unit>() {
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
                QualityTaskSelectRangeDialog.this.onSave();
            }
        });
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i == 1) {
            TextView tvCanChoiceCount = getTvCanChoiceCount();
            if (tvCanChoiceCount != null) {
                ViewExtendKt.gone(tvCanChoiceCount);
            }
        } else if (i == 2) {
            TextView tvCanChoiceCount2 = getTvCanChoiceCount();
            if (tvCanChoiceCount2 != null) {
                ViewExtendKt.gone(tvCanChoiceCount2);
            }
        } else if (i == 3) {
            TextView tvCanChoiceCount3 = getTvCanChoiceCount();
            if (tvCanChoiceCount3 != null) {
                ViewExtendKt.visible(tvCanChoiceCount3);
            }
            setScopeChoiceCount();
        }
        onUpdateSelectChange$default(this, 0, 1, null);
        initCatalogSelectView();
        bindLiveDate();
        getMViewModel().bind(this.type, this.defRange, this.defSelectCatalog, new Function1<String, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                ToastExtendKt.toast$default(str, false, 1, (Object) null);
                QualityTaskSelectRangeDialog.this.dismissDialog();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
