package com.xuehai.launcher.common.model;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.xuehai.launcher.common.constants.Desktop;
import com.xuehai.launcher.common.data.entity.DesktopConfig;
import com.xuehai.launcher.common.data.entity.HomePage;
import com.xuehai.launcher.common.data.entity.PageTheme;
import com.xuehai.launcher.db.room.entities.ControlMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\b\u0010\u0012\u001a\u00020\u0004H&J\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0010\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H&J!\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0004H&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!"}, d2 = {"Lcom/xuehai/launcher/common/model/ViewPageModel;", "", "checkAppLaunch", "Lkotlinx/coroutines/flow/Flow;", "", "packageName", "", "appName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHomePage", "", "Lcom/xuehai/launcher/common/data/entity/HomePage;", "controlMode", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "getPageTheme", "Lcom/xuehai/launcher/common/data/entity/PageTheme;", "getSecondFloor", "Landroidx/fragment/app/Fragment;", "isNeedSecondFloorSlideGuide", "requestDesktopConfig", "Lcom/xuehai/launcher/common/data/entity/DesktopConfig;", "desktop", "Lcom/xuehai/launcher/common/constants/Desktop;", "requestStudyDeskBg", "showTrafficDialog", "", "message", "", "onClickListener", "Landroid/view/View$OnClickListener;", "(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSecondFloorSlideGuideStatus", "isNeed", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ViewPageModel {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static List getHomePage$default(ViewPageModel viewPageModel, ControlMode controlMode, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHomePage");
            }
            if ((i & 1) != 0) {
                controlMode = null;
            }
            return viewPageModel.getHomePage(controlMode);
        }
    }

    Object checkAppLaunch(String str, String str2, Continuation<? super Flow<Boolean>> continuation);

    List<HomePage> getHomePage(ControlMode controlMode);

    PageTheme getPageTheme();

    Fragment getSecondFloor();

    boolean isNeedSecondFloorSlideGuide();

    Flow<DesktopConfig> requestDesktopConfig(Desktop desktop);

    Flow<String> requestStudyDeskBg();

    Object showTrafficDialog(CharSequence charSequence, View.OnClickListener onClickListener, Continuation<? super Unit> continuation);

    void updateSecondFloorSlideGuideStatus(boolean isNeed);
}
