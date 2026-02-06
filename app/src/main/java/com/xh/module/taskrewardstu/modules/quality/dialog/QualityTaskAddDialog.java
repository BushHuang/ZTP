package com.xh.module.taskrewardstu.modules.quality.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.base.dialog.BaseDialog;
import com.xh.module.taskrewardstu.base.dialog.BaseDialogWithViewModel;
import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import com.xh.module.taskrewardstu.modules.quality.dialog.QualityTaskAddItemDialog;
import com.xh.module.taskrewardstu.modules.quality.event.QualityTaskCrateSuccessEvent;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskTipHelper;
import com.xh.module.taskrewardstu.modules.quality.net.QualityTaskTip;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0018\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u001c\u0010!\u001a\u00020\r2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0#H\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006%"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/QualityTaskAddDialog;", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialogWithViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "date", "Lorg/joda/time/LocalDate;", "getDate", "()Lorg/joda/time/LocalDate;", "setDate", "(Lorg/joda/time/LocalDate;)V", "getLayoutId", "", "initConfiguration", "", "configuration", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog$Configuration;", "initListener", "initView", "view", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onEvent", "event", "Lcom/xh/module/taskrewardstu/modules/quality/event/QualityTaskCrateSuccessEvent;", "showTaskAddItem", "type", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "showTip", "withDate", "block", "Lkotlin/Function1;", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskAddDialog extends BaseDialogWithViewModel<BaseViewModel> {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private LocalDate date;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/QualityTaskAddDialog$Companion;", "", "()V", "newInstance", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/QualityTaskAddDialog;", "dateTm", "Lorg/joda/time/LocalDate;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final QualityTaskAddDialog newInstance(LocalDate dateTm) {
            QualityTaskAddDialog qualityTaskAddDialog = new QualityTaskAddDialog();
            qualityTaskAddDialog.setDate(dateTm);
            return qualityTaskAddDialog;
        }
    }

    @JvmStatic
    public static final QualityTaskAddDialog newInstance(LocalDate localDate) {
        return INSTANCE.newInstance(localDate);
    }

    private final void showTaskAddItem(LocalDate date, QualityTaskTypeEnum type) {
        hideCurrentDialog();
        QualityTaskAddItemDialog.Companion companion = QualityTaskAddItemDialog.INSTANCE;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        companion.showQualityTaskAddItemDialog(childFragmentManager, date, type, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                QualityTaskAddDialog.this.showCurrentDialog();
            }
        }, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                QualityTaskAddDialog.this.dismiss();
            }
        });
    }

    private final void showTip(QualityTaskTypeEnum type) {
        QualityTaskTipHelper.INSTANCE.getTip(getMViewModel(), type, new Function1<QualityTaskTip, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(QualityTaskTip qualityTaskTip) {
                invoke2(qualityTaskTip);
                return Unit.INSTANCE;
            }

            public final void invoke2(QualityTaskTip qualityTaskTip) {
                Intrinsics.checkNotNullParameter(qualityTaskTip, "it");
                QualityTaskAddDialog.this.hideCurrentDialog();
                QualityTaskTipDialog qualityTaskTipDialog = new QualityTaskTipDialog();
                qualityTaskTipDialog.setTip(qualityTaskTip);
                final QualityTaskAddDialog qualityTaskAddDialog = QualityTaskAddDialog.this;
                qualityTaskTipDialog.setDismissAction(new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        qualityTaskAddDialog.showCurrentDialog();
                    }
                });
                FragmentManager childFragmentManager = QualityTaskAddDialog.this.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                qualityTaskTipDialog.show(childFragmentManager);
            }
        });
    }

    private final void withDate(Function1<? super LocalDate, Unit> block) {
        LocalDate localDateNow = this.date;
        if (localDateNow == null) {
            localDateNow = LocalDate.now();
        }
        Intrinsics.checkNotNullExpressionValue(localDateNow, "date ?: LocalDate.now()");
        block.invoke(localDateNow);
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

    public final LocalDate getDate() {
        return this.date;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_quality_task_add;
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
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.llHztxItem);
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
                    final QualityTaskAddDialog qualityTaskAddDialog = QualityTaskAddDialog.this;
                    qualityTaskAddDialog.withDate(new Function1<LocalDate, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(LocalDate localDate) {
                            invoke2(localDate);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(LocalDate localDate) {
                            Intrinsics.checkNotNullParameter(localDate, "it");
                            qualityTaskAddDialog.showTaskAddItem(localDate, QualityTaskTypeEnum.TASK_HAN_ZI_TING_XIE);
                        }
                    });
                }
            });
        }
        ImageView imageView = (ImageView) findViewById(R.id.ivHztxHelp);
        if (imageView != null) {
            ViewExtendKt.shakeClickNoMsg(imageView, new Function1<View, Unit>() {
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
                    QualityTaskAddDialog.this.showTip(QualityTaskTypeEnum.TASK_HAN_ZI_TING_XIE);
                }
            });
        }
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.llGwtItem);
        if (linearLayout2 != null) {
            ViewExtendKt.shakeClickNoMsg(linearLayout2, new Function1<View, Unit>() {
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
                    final QualityTaskAddDialog qualityTaskAddDialog = QualityTaskAddDialog.this;
                    qualityTaskAddDialog.withDate(new Function1<LocalDate, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(LocalDate localDate) {
                            invoke2(localDate);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(LocalDate localDate) {
                            Intrinsics.checkNotNullParameter(localDate, "it");
                            qualityTaskAddDialog.showTaskAddItem(localDate, QualityTaskTypeEnum.TASK_GU_WEN_TONG);
                        }
                    });
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.ivGwtHelp);
        if (imageView2 != null) {
            ViewExtendKt.shakeClickNoMsg(imageView2, new Function1<View, Unit>() {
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
                    QualityTaskAddDialog.this.showTip(QualityTaskTypeEnum.TASK_GU_WEN_TONG);
                }
            });
        }
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.llGstItem);
        if (linearLayout3 != null) {
            ViewExtendKt.shakeClickNoMsg(linearLayout3, new Function1<View, Unit>() {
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
                    final QualityTaskAddDialog qualityTaskAddDialog = QualityTaskAddDialog.this;
                    qualityTaskAddDialog.withDate(new Function1<LocalDate, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(LocalDate localDate) {
                            invoke2(localDate);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(LocalDate localDate) {
                            Intrinsics.checkNotNullParameter(localDate, "it");
                            qualityTaskAddDialog.showTaskAddItem(localDate, QualityTaskTypeEnum.TASK_GU_SHI_TONG);
                        }
                    });
                }
            });
        }
        ImageView imageView3 = (ImageView) findViewById(R.id.ivGstHelp);
        if (imageView3 == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(imageView3, new Function1<View, Unit>() {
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
                QualityTaskAddDialog.this.showTip(QualityTaskTypeEnum.TASK_GU_SHI_TONG);
            }
        });
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusUtil.register(this);
        QualityTaskTipHelper.INSTANCE.initTip(getMViewModel());
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        EventBusUtil.unregister(this);
        QualityTaskTipHelper.INSTANCE.clear();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(QualityTaskCrateSuccessEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismiss();
    }

    public final void setDate(LocalDate localDate) {
        this.date = localDate;
    }
}
