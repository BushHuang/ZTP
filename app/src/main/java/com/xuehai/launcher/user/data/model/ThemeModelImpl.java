package com.xuehai.launcher.user.data.model;

import android.graphics.drawable.BitmapDrawable;
import com.xuehai.launcher.common.model.ThemeModel;
import com.xuehai.launcher.db.room.entities.ThemeDetail;
import com.xuehai.launcher.user.data.ThemeRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0014\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\tH\u0016J\u0011\u0010\n\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\"\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\u00110\t2\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J\u0010\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\tH\u0016J\u0010\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\tH\u0016J\u0010\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\tH\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tH\u0016J\u0010\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/user/data/model/ThemeModelImpl;", "Lcom/xuehai/launcher/common/model/ThemeModel;", "()V", "themeRepository", "Lcom/xuehai/launcher/user/data/ThemeRepository;", "getLocalThemeDetails", "", "Lcom/xuehai/launcher/db/room/entities/ThemeDetail;", "getThemeDetailsAsFlow", "Lkotlinx/coroutines/flow/Flow;", "initUsingThemeDetails", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseUserUsingTheme", "json", "", "updateThemeIdAsFlow", "Lkotlin/Pair;", "", "themeDetail", "usingCommonBgAsFlow", "Landroid/graphics/drawable/BitmapDrawable;", "usingDesktopBgAsFlow", "usingDesktopBgZjyAsFlow", "usingThemeDetail", "usingThemeDetailAsFlow", "usingUserCenterBgAsFlow", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ThemeModelImpl implements ThemeModel {
    private final ThemeRepository themeRepository = new ThemeRepository();

    @Override
    public List<ThemeDetail> getLocalThemeDetails() {
        return this.themeRepository.getLocalThemeDetails();
    }

    @Override
    public Flow<List<ThemeDetail>> getThemeDetailsAsFlow() {
        return this.themeRepository.reqThemesAsFlow();
    }

    @Override
    public Object initUsingThemeDetails(Continuation<? super Unit> continuation) {
        Object objInitUsingThemeDetails = this.themeRepository.initUsingThemeDetails(continuation);
        return objInitUsingThemeDetails == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInitUsingThemeDetails : Unit.INSTANCE;
    }

    @Override
    public void parseUserUsingTheme(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.themeRepository.parseUserUsingTheme(json);
    }

    @Override
    public Flow<Pair<Boolean, String>> updateThemeIdAsFlow(ThemeDetail themeDetail) {
        Intrinsics.checkNotNullParameter(themeDetail, "themeDetail");
        return this.themeRepository.reqUpdateThemeIdAsFlow(themeDetail);
    }

    @Override
    public Flow<BitmapDrawable> usingCommonBgAsFlow() {
        return this.themeRepository.usingCommonBgAsFlow();
    }

    @Override
    public Flow<BitmapDrawable> usingDesktopBgAsFlow() {
        return this.themeRepository.usingDesktopBgAsFlow();
    }

    @Override
    public Flow<BitmapDrawable> usingDesktopBgZjyAsFlow() {
        return this.themeRepository.usingDesktopBgZjyAsFlow();
    }

    @Override
    public ThemeDetail usingThemeDetail() {
        return this.themeRepository.usingThemeDetail();
    }

    @Override
    public Flow<ThemeDetail> usingThemeDetailAsFlow() {
        return this.themeRepository.usingThemeDetailAsFlow();
    }

    @Override
    public Flow<BitmapDrawable> usingUserCenterBgAsFlow() {
        return this.themeRepository.usingUserCenterBgAsFlow();
    }
}
