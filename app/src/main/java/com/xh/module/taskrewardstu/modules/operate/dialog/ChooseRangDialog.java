package com.xh.module.taskrewardstu.modules.operate.dialog;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.dialog.BaseDialog;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0014J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/xh/module/taskrewardstu/modules/operate/dialog/ChooseRangDialog;", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog;", "()V", "ivClose", "Landroid/widget/ImageView;", "getIvClose", "()Landroid/widget/ImageView;", "ivClose$delegate", "Lkotlin/Lazy;", "onSelectedListener", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/operate/dialog/ChooseRangeType;", "", "rg", "Landroid/widget/RadioGroup;", "getRg", "()Landroid/widget/RadioGroup;", "rg$delegate", "title", "", "tvTitle", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "tvTitle$delegate", "getLayoutId", "", "initConfiguration", "configuration", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog$Configuration;", "initView", "view", "Landroid/view/View;", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChooseRangDialog extends BaseDialog {

    public static final Companion INSTANCE = new Companion(null);
    private Function1<? super ChooseRangeType, Unit> onSelectedListener;
    private String title;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy tvTitle = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R.id.tvTitle);
        }
    });

    private final Lazy ivClose = LazyKt.lazy(new Function0<ImageView>() {
        {
            super(0);
        }

        @Override
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R.id.ivClose);
        }
    });

    private final Lazy rg = LazyKt.lazy(new Function0<RadioGroup>() {
        {
            super(0);
        }

        @Override
        public final RadioGroup invoke() {
            return (RadioGroup) this.this$0.findViewById(R.id.rg);
        }
    });

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¨\u0006\u000b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/operate/dialog/ChooseRangDialog$Companion;", "", "()V", "newInstance", "Lcom/xh/module/taskrewardstu/modules/operate/dialog/ChooseRangDialog;", "title", "", "onSelectedListener", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/operate/dialog/ChooseRangeType;", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static ChooseRangDialog newInstance$default(Companion companion, String str, Function1 function1, int i, Object obj) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            return companion.newInstance(str, function1);
        }

        public final ChooseRangDialog newInstance(String title, Function1<? super ChooseRangeType, Unit> onSelectedListener) {
            Intrinsics.checkNotNullParameter(title, "title");
            ChooseRangDialog chooseRangDialog = new ChooseRangDialog();
            chooseRangDialog.title = title;
            chooseRangDialog.onSelectedListener = onSelectedListener;
            return chooseRangDialog;
        }
    }

    private final ImageView getIvClose() {
        return (ImageView) this.ivClose.getValue();
    }

    private final RadioGroup getRg() {
        return (RadioGroup) this.rg.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.tvTitle.getValue();
    }

    private static final void m129initView$lambda0(ChooseRangDialog chooseRangDialog, RadioGroup radioGroup, int i) {
        Intrinsics.checkNotNullParameter(chooseRangDialog, "this$0");
        ChooseRangeType chooseRangeType = i == R.id.rbOnly ? ChooseRangeType.Single : i == R.id.rbAll ? ChooseRangeType.AllInGroup : ChooseRangeType.None;
        Function1<? super ChooseRangeType, Unit> function1 = chooseRangDialog.onSelectedListener;
        if (function1 != null) {
            function1.invoke(chooseRangeType);
        }
        chooseRangDialog.dismissDialog();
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
        return R.layout.taskrewardstu_dialog_choose_range;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.setWidth(CommonExtendKt.dp2px((Number) 480));
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewExtendKt.shakeClickNoMsg(getIvClose(), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                ChooseRangDialog.this.dismissDialog();
            }
        });
        TextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            tvTitle.setText(this.title);
        }
        RadioGroup rg = getRg();
        if (rg == null) {
            return;
        }
        rg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                ChooseRangDialog.m129initView$lambda0(this.f$0, radioGroup, i);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
