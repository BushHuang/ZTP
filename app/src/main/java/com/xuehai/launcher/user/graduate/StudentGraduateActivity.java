package com.xuehai.launcher.user.graduate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.vm.GraduateViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0014J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\bH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/user/graduate/StudentGraduateActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "graduateDialogFragment", "Lcom/xuehai/launcher/user/graduate/GraduateDialogFragment;", "viewModel", "Lcom/xuehai/launcher/user/vm/GraduateViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "isLayoutFullScreen", "", "onNewIntent", "intent", "Landroid/content/Intent;", "show", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentGraduateActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private GraduateDialogFragment graduateDialogFragment;
    private GraduateViewModel viewModel;

    private final void show() {
        GraduateDialogFragment companion = GraduateDialogFragment.INSTANCE.getInstance();
        this.graduateDialogFragment = companion;
        if (companion != null) {
            companion.show(getSupportFragmentManager(), "student_graduate");
        }
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        this.viewModel = (GraduateViewModel) ViewModelFactoryKt.obtainViewModel(this, GraduateViewModel.class);
        show();
    }

    @Override
    protected boolean isLayoutFullScreen() {
        return true;
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        GraduateDialogFragment graduateDialogFragment = this.graduateDialogFragment;
        if (graduateDialogFragment != null) {
            graduateDialogFragment.dismiss();
        }
        show();
    }
}
