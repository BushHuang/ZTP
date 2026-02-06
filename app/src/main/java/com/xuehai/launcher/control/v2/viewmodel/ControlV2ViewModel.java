package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.data.entity.ClassInfoEntity;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/ControlV2ViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "isShowMore", "Landroidx/lifecycle/MutableLiveData;", "", "()Landroidx/lifecycle/MutableLiveData;", "tabList", "", "Lcom/xuehai/launcher/common/data/entity/ClassInfoEntity;", "getTabList", "initTabInfo", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlV2ViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<Boolean> isShowMore;
    private final MutableLiveData<List<ClassInfoEntity>> tabList;

    public ControlV2ViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.tabList = new MutableLiveData<>();
        this.isShowMore = new MutableLiveData<>();
    }

    public final MutableLiveData<List<ClassInfoEntity>> getTabList() {
        return this.tabList;
    }

    public final void initTabInfo() {
        ModelFactory.getClassModel().requestControlClassList().subscribe(new MyObserver<List<? extends ClassInfoEntity>>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(ControlV2ViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(List<ClassInfoEntity> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                Iterator<T> it = result.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ClassInfoEntity classInfoEntity = (ClassInfoEntity) it.next();
                    String clazzName = classInfoEntity.getClazzName();
                    int length = clazzName != null ? clazzName.length() : 0;
                    if (length > 7) {
                        String clazzName2 = classInfoEntity.getClazzName();
                        classInfoEntity.setTempClassName(clazzName2 != null ? StringsKt.replaceRange((CharSequence) clazzName2, 4, length - 2, (CharSequence) "…").toString() : null);
                    } else {
                        classInfoEntity.setTempClassName(classInfoEntity.getClazzName());
                    }
                }
                LiveDataExtKt.set(ControlV2ViewModel.this.isShowMore(), Boolean.valueOf(result.size() * ControlV2ViewModel.this.getDimen(R.dimen.dp_172) > ControlV2ViewModel.this.getScreenWidth() - ControlV2ViewModel.this.getDimen(R.dimen.dp_80)));
                LiveDataExtKt.set(ControlV2ViewModel.this.getTabList(), result);
            }
        });
    }

    public final MutableLiveData<Boolean> isShowMore() {
        return this.isShowMore;
    }
}
