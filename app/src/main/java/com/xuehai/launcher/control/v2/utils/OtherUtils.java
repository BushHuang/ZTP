package com.xuehai.launcher.control.v2.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.OnItemClickListener;
import com.xuehai.launcher.common.data.entity.ClassInfoEntity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.TabMoreAdapter;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import com.xuehai.launcher.control.v2.widget.TempRelieveControlDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nJ,\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nJ6\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015J$\u0010\u0016\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\u0017¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/control/v2/utils/OtherUtils;", "", "()V", "showPauseSelectTimeDialog", "", "context", "Landroid/content/Context;", "packageName", "", "callback", "Lcom/xuehai/launcher/control/v2/utils/RelieveCallback;", "showRelievePopWindow", "anchor", "Landroid/view/View;", "showTabMorePopWindow", "data", "", "Lcom/xuehai/launcher/common/data/entity/ClassInfoEntity;", "selectPos", "", "listener", "Lcom/xuehai/launcher/control/v2/utils/ClassTabItemClick;", "singlePersonControlPopWindow", "Lcom/xuehai/launcher/control/v2/utils/PersonChangeCallBack;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OtherUtils {
    public static final OtherUtils INSTANCE = new OtherUtils();

    private OtherUtils() {
    }

    private static final void m850showRelievePopWindow$lambda5(PopupWindow popupWindow, View view) {
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        popupWindow.dismiss();
    }

    private static final void m851showRelievePopWindow$lambda6(PopupWindow popupWindow, View view) {
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        popupWindow.dismiss();
    }

    private static final void m852showRelievePopWindow$lambda7(RelieveCallback relieveCallback, String str, PopupWindow popupWindow, View view) {
        Intrinsics.checkNotNullParameter(str, "$packageName");
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        if (relieveCallback != null) {
            relieveCallback.switchStateCallback(str, ControlStatus.CLOSE_CONTROL, null);
        }
        popupWindow.dismiss();
    }

    private static final void m853showRelievePopWindow$lambda8(Context context, String str, RelieveCallback relieveCallback, PopupWindow popupWindow, View view) {
        Intrinsics.checkNotNullParameter(str, "$packageName");
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        INSTANCE.showPauseSelectTimeDialog(context, str, relieveCallback);
        popupWindow.dismiss();
    }

    private static final void m854showTabMorePopWindow$lambda1(ClassTabItemClick classTabItemClick, PopupWindow popupWindow, View view, ClassInfoEntity classInfoEntity, int i) {
        Intrinsics.checkNotNullParameter(classTabItemClick, "$listener");
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(classInfoEntity, "value");
        classTabItemClick.itemClick(i);
        popupWindow.dismiss();
    }

    private static final void m855showTabMorePopWindow$lambda2() {
    }

    private static final void m856showTabMorePopWindow$lambda3(PopupWindow popupWindow, View view) {
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        popupWindow.dismiss();
    }

    private static final void m857showTabMorePopWindow$lambda4(PopupWindow popupWindow, View view) {
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        popupWindow.dismiss();
    }

    public final void showPauseSelectTimeDialog(Context context, String packageName, RelieveCallback callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (context == null) {
            return;
        }
        new TempRelieveControlDialog(context, packageName, callback).show();
    }

    public final void showRelievePopWindow(final Context context, View anchor, final String packageName, final RelieveCallback callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (context == null || anchor == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.relieve_popwindow, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(R.….relieve_popwindow, null)");
        final PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        viewInflate.findViewById(R.id.blank_view).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                OtherUtils.m850showRelievePopWindow$lambda5(popupWindow, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tv_cancel)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                OtherUtils.m851showRelievePopWindow$lambda6(popupWindow, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tv_close)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                OtherUtils.m852showRelievePopWindow$lambda7(callback, packageName, popupWindow, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tv_pause)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                OtherUtils.m853showRelievePopWindow$lambda8(context, packageName, callback, popupWindow, view);
            }
        });
        popupWindow.setFocusable(false);
        popupWindow.setOutsideTouchable(true);
        popupWindow.showAtLocation(anchor, 80, 0, 0);
    }

    public final void showTabMorePopWindow(Context context, List<ClassInfoEntity> data, int selectPos, View anchor, final ClassTabItemClick listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.tab_class_more_popwindow, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(R.…ass_more_popwindow, null)");
        ((RecyclerView) viewInflate.findViewById(R.id.rv_more)).setLayoutManager(new GridLayoutManager(context, 4));
        TabMoreAdapter tabMoreAdapter = new TabMoreAdapter(context, data);
        tabMoreAdapter.setSelect(selectPos);
        ((RecyclerView) viewInflate.findViewById(R.id.rv_more)).setAdapter(tabMoreAdapter);
        ((RecyclerView) viewInflate.findViewById(R.id.rv_more)).setNestedScrollingEnabled(false);
        final PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        tabMoreAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(View view, Object obj, int i) {
                OtherUtils.m854showTabMorePopWindow$lambda1(listener, popupWindow, view, (ClassInfoEntity) obj, i);
            }
        });
        popupWindow.setFocusable(false);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public final void onDismiss() {
                OtherUtils.m855showTabMorePopWindow$lambda2();
            }
        });
        popupWindow.showAtLocation(anchor, 48, 0, 0);
        viewInflate.findViewById(R.id.blank_view).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                OtherUtils.m856showTabMorePopWindow$lambda3(popupWindow, view);
            }
        });
        ((LinearLayout) viewInflate.findViewById(R.id.ll_retract)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                OtherUtils.m857showTabMorePopWindow$lambda4(popupWindow, view);
            }
        });
    }

    public final void singlePersonControlPopWindow(Context context, View anchor, final PersonChangeCallBack callback) {
        if (context == null || anchor == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.person_relieve_popwindow, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(R.…_relieve_popwindow, null)");
        final PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        View viewFindViewById = viewInflate.findViewById(R.id.blank_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.blank_view");
        ViewExtKt.onClick(viewFindViewById, new Function1<View, Unit>() {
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
                popupWindow.dismiss();
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_single_cancel);
        Intrinsics.checkNotNullExpressionValue(textView, "view.tv_single_cancel");
        ViewExtKt.onClick(textView, new Function1<View, Unit>() {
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
                popupWindow.dismiss();
            }
        });
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_single_obey);
        Intrinsics.checkNotNullExpressionValue(textView2, "view.tv_single_obey");
        ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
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
                PersonChangeCallBack personChangeCallBack = callback;
                if (personChangeCallBack != null) {
                    personChangeCallBack.changePersonState(PersonControlStateEnum.PERSON_OBEY.getCode());
                }
                popupWindow.dismiss();
            }
        });
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.tv_single_relive);
        Intrinsics.checkNotNullExpressionValue(textView3, "view.tv_single_relive");
        ViewExtKt.onClick(textView3, new Function1<View, Unit>() {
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
                PersonChangeCallBack personChangeCallBack = callback;
                if (personChangeCallBack != null) {
                    personChangeCallBack.changePersonState(PersonControlStateEnum.PERSON_CLOSE.getCode());
                }
                popupWindow.dismiss();
            }
        });
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.tvSingleTemporaryTermination);
        Intrinsics.checkNotNullExpressionValue(textView4, "view.tvSingleTemporaryTermination");
        ViewExtKt.onClick(textView4, new Function1<View, Unit>() {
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
                PersonChangeCallBack personChangeCallBack = callback;
                if (personChangeCallBack != null) {
                    personChangeCallBack.changePersonState(PersonControlStateEnum.PERSON_CLOSE_TEMPORARY.getCode());
                }
                popupWindow.dismiss();
            }
        });
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.tv_single_open);
        Intrinsics.checkNotNullExpressionValue(textView5, "view.tv_single_open");
        ViewExtKt.onClick(textView5, new Function1<View, Unit>() {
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
                PersonChangeCallBack personChangeCallBack = callback;
                if (personChangeCallBack != null) {
                    personChangeCallBack.changePersonState(PersonControlStateEnum.PERSON_OPEN.getCode());
                }
                popupWindow.dismiss();
            }
        });
        popupWindow.setFocusable(false);
        popupWindow.setOutsideTouchable(true);
        popupWindow.showAtLocation(anchor, 80, 0, 0);
    }
}
