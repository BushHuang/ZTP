package com.xuehai.launcher.common.widget.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J&\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/common/widget/dialog/CustomDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "()V", "builder", "Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "customDialogHolder", "Lcom/xuehai/launcher/common/widget/dialog/DialogViewHolder;", "getTheme", "", "init", "viewHolder", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onStart", "", "onViewCreated", "view", "show", "manager", "Landroidx/fragment/app/FragmentManager;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CustomDialogFragment extends DialogFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private DialogProvider.Builder builder;
    private DialogViewHolder customDialogHolder;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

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
    public int getTheme() {
        DialogProvider.Builder builder = this.builder;
        return builder != null ? builder.getTheme() : super.getTheme();
    }

    public final CustomDialogFragment init(DialogViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.customDialogHolder = viewHolder;
        DialogProvider.Builder builder = viewHolder.getBuilder();
        this.builder = builder;
        setArguments(builder != null ? builder.getExtras() : null);
        return this;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        DialogProvider.Builder builder = this.builder;
        if (builder != null) {
            setCancelable(builder.getCancelable());
        }
        DialogViewHolder dialogViewHolder = this.customDialogHolder;
        if (dialogViewHolder != null) {
            dialogViewHolder.onCreateDialog(dialogOnCreateDialog);
        }
        return dialogOnCreateDialog;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogViewHolder dialogViewHolder = this.customDialogHolder;
        if (dialogViewHolder != null) {
            return dialogViewHolder.onCreateView(inflater, container);
        }
        return null;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onStart() {
        super.onStart();
        DialogViewHolder dialogViewHolder = this.customDialogHolder;
        if (dialogViewHolder != null) {
            dialogViewHolder.measure(getDialog());
        }
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        DialogViewHolder dialogViewHolder = this.customDialogHolder;
        if (dialogViewHolder != null) {
            dialogViewHolder.onViewCreated(getDialog());
        }
    }

    public final void show(FragmentManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            DialogProvider.Builder builder = this.builder;
            super.show(manager, builder != null ? builder.getTag() : null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
