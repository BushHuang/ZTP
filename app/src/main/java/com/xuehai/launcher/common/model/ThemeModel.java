package com.xuehai.launcher.common.model;

import android.graphics.drawable.BitmapDrawable;
import com.xuehai.launcher.db.room.entities.ThemeDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0014\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0006H&J\u0011\u0010\u0007\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH&J\"\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000e0\u00062\u0006\u0010\u0010\u001a\u00020\u0004H&J\u0010\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0006H&J\u0010\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0006H&J\u0010\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0006H&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0004H&J\u0010\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006H&J\u0010\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0006H&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/common/model/ThemeModel;", "", "getLocalThemeDetails", "", "Lcom/xuehai/launcher/db/room/entities/ThemeDetail;", "getThemeDetailsAsFlow", "Lkotlinx/coroutines/flow/Flow;", "initUsingThemeDetails", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseUserUsingTheme", "json", "", "updateThemeIdAsFlow", "Lkotlin/Pair;", "", "themeDetail", "usingCommonBgAsFlow", "Landroid/graphics/drawable/BitmapDrawable;", "usingDesktopBgAsFlow", "usingDesktopBgZjyAsFlow", "usingThemeDetail", "usingThemeDetailAsFlow", "usingUserCenterBgAsFlow", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ThemeModel {
    List<ThemeDetail> getLocalThemeDetails();

    Flow<List<ThemeDetail>> getThemeDetailsAsFlow();

    Object initUsingThemeDetails(Continuation<? super Unit> continuation);

    void parseUserUsingTheme(String json);

    Flow<Pair<Boolean, String>> updateThemeIdAsFlow(ThemeDetail themeDetail);

    Flow<BitmapDrawable> usingCommonBgAsFlow();

    Flow<BitmapDrawable> usingDesktopBgAsFlow();

    Flow<BitmapDrawable> usingDesktopBgZjyAsFlow();

    ThemeDetail usingThemeDetail();

    Flow<ThemeDetail> usingThemeDetailAsFlow();

    Flow<BitmapDrawable> usingUserCenterBgAsFlow();
}
