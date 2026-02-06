package com.xh.module.taskrewardstu.modules.test;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.helper.SystemAlbumHelper;
import com.xh.module.taskrewardstu.manager.TaskRewardWXShareManager;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.module.taskrewardstu.modules.plan.helper.StudyPlanDownHelper;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.PhoneXXPermissionsExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.xhcore.common.http.strategy.LogUtils;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/test/TestPlanAct;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "TAG", "", "getLayoutResId", "", "goPlanDetail", "", "view", "Landroid/view/View;", "onMyPlan", "onPlanDown", "onWxShare", "saveToAlbum", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TestPlanAct extends BaseActivity<BaseViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final String TAG = "TestPlanAct";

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
    public int getLayoutResId() {
        return R.layout.taskrewardstu_act_test_share;
    }

    public final void goPlanDetail(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        RouterManager.INSTANCE.openPlanDetail(this, 1, "62dfa5daa7c99f1a5b23d2a2", "62dfa5daa7c99f1a5b23d2a4");
    }

    public final void onMyPlan(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        RouterManager.INSTANCE.openMyStudyPlan(this);
    }

    public final void onPlanDown(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Long l = null;
        String str = null;
        TestPlanAct testPlanAct = this;
        StudyPlanDownHelper.INSTANCE.showDownDialog(new StudyPlanDownHelper.PlanDownResponse(null, "1", null, null, null, l, null, str, 253, null), testPlanAct);
        String str2 = null;
        String str3 = null;
        int i = 253;
        DefaultConstructorMarker defaultConstructorMarker = null;
        StudyPlanDownHelper.INSTANCE.showDownDialog(new StudyPlanDownHelper.PlanDownResponse(str2, "2", 0 == true ? 1 : 0, 0 == true ? 1 : 0, l, 0 == true ? 1 : 0, str, str3, i, defaultConstructorMarker), testPlanAct);
        StudyPlanDownHelper.INSTANCE.showDownDialog(new StudyPlanDownHelper.PlanDownResponse(str2, "33333333333333333333", 0 == true ? 1 : 0, 0 == true ? 1 : 0, l, 0 == true ? 1 : 0, str, str3, i, defaultConstructorMarker), testPlanAct);
    }

    public final void onWxShare(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TaskRewardWXShareManager.INSTANCE.get().shareTest(this);
    }

    public final void saveToAlbum(View view) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(view, "view");
        PhoneXXPermissionsExtendKt.phoneFilePermission$default(this, null, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                ?? mViewModel = TestPlanAct.this.getMViewModel();
                SystemAlbumHelper systemAlbumHelper = SystemAlbumHelper.INSTANCE;
                Context context = TestPlanAct.this.getContext();
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(TestPlanAct.this.getResources(), R.mipmap.taskrewardstu_img_home_taskdone);
                Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(\n        …one\n                    )");
                Flow flowSaveToAlbum$default = SystemAlbumHelper.saveToAlbum$default(systemAlbumHelper, context, bitmapDecodeResource, (String) null, 4, (Object) null);
                final TestPlanAct testPlanAct = TestPlanAct.this;
                ViewModelReqsKt.request$default(mViewModel, flowSaveToAlbum$default, null, new Function1<ViewModelReqBuilder<File>, Unit>() {

                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Ljava/io/File;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.test.TestPlanAct$saveToAlbum$1$1$1", f = "TestPlanAct.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class C00901 extends SuspendLambda implements Function2<File, Continuation<? super Unit>, Object> {
                        Object L$0;
                        int label;
                        final TestPlanAct this$0;

                        C00901(TestPlanAct testPlanAct, Continuation<? super C00901> continuation) {
                            super(2, continuation);
                            this.this$0 = testPlanAct;
                        }

                        @Override
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C00901 c00901 = new C00901(this.this$0, continuation);
                            c00901.L$0 = obj;
                            return c00901;
                        }

                        @Override
                        public final Object invoke(File file, Continuation<? super Unit> continuation) {
                            return ((C00901) create(file, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            String strStringPlus = Intrinsics.stringPlus("保存到相册成功，地址：", ((File) this.L$0).getPath());
                            TestPlanAct testPlanAct = this.this$0;
                            ToastExtendKt.toast$default(strStringPlus, false, 1, (Object) null);
                            LogUtils.Companion.i$default(LogUtils.INSTANCE, testPlanAct.TAG, strStringPlus, null, 4, null);
                            return Unit.INSTANCE;
                        }
                    }

                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(ViewModelReqBuilder<File> viewModelReqBuilder) {
                        invoke2(viewModelReqBuilder);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(ViewModelReqBuilder<File> viewModelReqBuilder) {
                        Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                        viewModelReqBuilder.success(new C00901(testPlanAct, null));
                    }
                }, 2, null);
            }
        }, 1, null);
    }
}
