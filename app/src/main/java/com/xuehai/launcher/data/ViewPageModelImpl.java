package com.xuehai.launcher.data;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.material.tabs.TabLayout;
import com.xuehai.launcher.common.constants.AppLayoutType;
import com.xuehai.launcher.common.constants.Desktop;
import com.xuehai.launcher.common.constants.LauncherLayoutType;
import com.xuehai.launcher.common.data.entity.DesktopConfig;
import com.xuehai.launcher.common.data.entity.HomePage;
import com.xuehai.launcher.common.data.entity.PageTheme;
import com.xuehai.launcher.common.model.ViewPageModel;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.db.room.entities.ControlMode;
import com.xuehai.launcher.home.HomeBackgroundFragment;
import com.xuehai.launcher.home.HomePagerFragment;
import com.xuehai.launcher.home.HomeTopFragment;
import com.xuehai.launcher.home.zhizi.ZhiZiBackgroundFragment;
import com.xuehai.launcher.home.zhizi.ZhiZiPersonalBackgroundFragment;
import com.xuehai.launcher.home.zhizi.ZhiZiPersonalTopFragment;
import com.xuehai.launcher.home.zhizi.ZhiZiTopFragment;
import com.xuehai.launcher.platform.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J'\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\u0018\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00042\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0016J!\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u0005H\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006("}, d2 = {"Lcom/xuehai/launcher/data/ViewPageModelImpl;", "Lcom/xuehai/launcher/common/model/ViewPageModel;", "()V", "checkAppLaunch", "Lkotlinx/coroutines/flow/Flow;", "", "packageName", "", "appName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createIndicator", "Landroid/view/View;", "context", "Landroid/content/Context;", "appLayoutType", "Lcom/xuehai/launcher/common/constants/AppLayoutType;", "getHomePage", "", "Lcom/xuehai/launcher/common/data/entity/HomePage;", "controlMode", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "getPageTheme", "Lcom/xuehai/launcher/common/data/entity/PageTheme;", "getSecondFloor", "Landroidx/fragment/app/Fragment;", "isNeedSecondFloorSlideGuide", "requestDesktopConfig", "Lcom/xuehai/launcher/common/data/entity/DesktopConfig;", "desktop", "Lcom/xuehai/launcher/common/constants/Desktop;", "requestStudyDeskBg", "showTrafficDialog", "", "message", "", "onClickListener", "Landroid/view/View$OnClickListener;", "(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSecondFloorSlideGuideStatus", "isNeed", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ViewPageModelImpl implements ViewPageModel {
    private final View createIndicator(Context context, AppLayoutType appLayoutType) {
        TabLayout tabLayout;
        if (Intrinsics.areEqual(appLayoutType, AppLayoutType.NegativeScreen.INSTANCE)) {
            View viewInflate = View.inflate(context, R.layout.home_main_tab_layout, null);
            if (viewInflate == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
            }
            tabLayout = (TabLayout) viewInflate;
        } else if (Intrinsics.areEqual(appLayoutType, AppLayoutType.Default.INSTANCE)) {
            View viewInflate2 = View.inflate(context, R.layout.home_tab_layout, null);
            if (viewInflate2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
            }
            tabLayout = (TabLayout) viewInflate2;
        } else if (Intrinsics.areEqual(appLayoutType, AppLayoutType.Personal.INSTANCE)) {
            View viewInflate3 = View.inflate(context, R.layout.zhizi_home_tab_layout, null);
            if (viewInflate3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
            }
            tabLayout = (TabLayout) viewInflate3;
        } else if (Intrinsics.areEqual(appLayoutType, AppLayoutType.General.INSTANCE)) {
            View viewInflate4 = View.inflate(context, R.layout.zhizi_home_tab_layout, null);
            if (viewInflate4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
            }
            tabLayout = (TabLayout) viewInflate4;
        } else {
            if (!Intrinsics.areEqual(appLayoutType, AppLayoutType.SchoolNation.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            View viewInflate5 = View.inflate(context, R.layout.home_tab_layout, null);
            if (viewInflate5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
            }
            tabLayout = (TabLayout) viewInflate5;
        }
        tabLayout.setSelectedTabIndicator((Drawable) null);
        tabLayout.setClickable(false);
        tabLayout.setTag("tabLayout_" + appLayoutType.getType());
        MyLog.i("[Lc]::", "add " + tabLayout.getTag() + ",  " + tabLayout);
        return tabLayout;
    }

    @Override
    public Object checkAppLaunch(String str, String str2, Continuation<? super Flow<Boolean>> continuation) {
        return FlowKt.flowOf(Boxing.boxBoolean(true));
    }

    @Override
    public List<HomePage> getHomePage(ControlMode controlMode) {
        HomePage homePage;
        Set<LauncherLayoutType> setTrans = LauncherLayoutType.INSTANCE.trans(SessionData.getAccount().getLayoutTypes());
        MyLog.i("[Lc]::", "getHomePage: " + setTrans);
        List<AppLayoutType> appLayoutType = setTrans.contains(LauncherLayoutType.ZhiZi.INSTANCE) ? LauncherLayoutType.ZhiZi.INSTANCE.getAppLayoutType() : LauncherLayoutType.Default.INSTANCE.getAppLayoutType();
        ArrayList arrayList = new ArrayList();
        for (final AppLayoutType appLayoutType2 : appLayoutType) {
            if (Intrinsics.areEqual(appLayoutType2, AppLayoutType.NegativeScreen.INSTANCE)) {
                homePage = new HomePage(appLayoutType2, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return new HomeTopFragment();
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return HomePagerFragment.INSTANCE.newInstance(i);
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return new HomeBackgroundFragment();
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Context, View>() {
                    {
                        super(1);
                    }

                    @Override
                    public final View invoke(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return this.this$0.createIndicator(context, appLayoutType2);
                    }
                });
            } else if (Intrinsics.areEqual(appLayoutType2, AppLayoutType.Default.INSTANCE)) {
                homePage = new HomePage(appLayoutType2, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return new HomeTopFragment();
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return HomePagerFragment.INSTANCE.newInstance(i);
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return new HomeBackgroundFragment();
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Context, View>() {
                    {
                        super(1);
                    }

                    @Override
                    public final View invoke(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return this.this$0.createIndicator(context, appLayoutType2);
                    }
                });
            } else if (Intrinsics.areEqual(appLayoutType2, AppLayoutType.General.INSTANCE)) {
                homePage = new HomePage(appLayoutType2, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return new ZhiZiTopFragment();
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return HomePagerFragment.INSTANCE.newInstance(i);
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return new ZhiZiBackgroundFragment();
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Context, View>() {
                    {
                        super(1);
                    }

                    @Override
                    public final View invoke(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return this.this$0.createIndicator(context, appLayoutType2);
                    }
                });
            } else if (Intrinsics.areEqual(appLayoutType2, AppLayoutType.Personal.INSTANCE)) {
                homePage = new HomePage(appLayoutType2, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return new ZhiZiPersonalTopFragment();
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return HomePagerFragment.INSTANCE.newInstance(i);
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return ZhiZiPersonalBackgroundFragment.INSTANCE.newInstance(i);
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Context, View>() {
                    {
                        super(1);
                    }

                    @Override
                    public final View invoke(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return this.this$0.createIndicator(context, appLayoutType2);
                    }
                });
            } else {
                if (!Intrinsics.areEqual(appLayoutType2, AppLayoutType.SchoolNation.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                homePage = new HomePage(appLayoutType2, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return new HomeTopFragment();
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return HomePagerFragment.INSTANCE.newInstance(i);
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Integer, Fragment>() {
                    public final Fragment invoke(int i) {
                        return new HomeBackgroundFragment();
                    }

                    @Override
                    public Fragment invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, new Function1<Context, View>() {
                    {
                        super(1);
                    }

                    @Override
                    public final View invoke(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return this.this$0.createIndicator(context, appLayoutType2);
                    }
                });
            }
            arrayList.add(homePage);
        }
        return arrayList;
    }

    @Override
    public PageTheme getPageTheme() {
        int[] layoutTypes = SessionData.getAccount().getLayoutTypes();
        return layoutTypes != null && ArraysKt.contains(layoutTypes, LauncherLayoutType.ZhiZi.INSTANCE.getLayoutType()) ? new PageTheme(R.style.CustomTheme_ZhiZi_Default, R.style.CustomTheme_ZhiZi_Default, R.style.UserCenterTheme_ZhiZi, R.style.UserLoginTheme, R.style.CustomTheme_ZhiZi_Default, 0, R.style.MaterialDialog_Normal, 32, null) : new PageTheme(R.style.CustomTheme_Light, R.style.CustomTheme_Dark, R.style.UserCenterTheme, R.style.UserLoginTheme, R.style.CustomTheme_Light, 0, R.style.MaterialDialog_Normal, 32, null);
    }

    @Override
    public Fragment getSecondFloor() {
        return null;
    }

    @Override
    public boolean isNeedSecondFloorSlideGuide() {
        return false;
    }

    @Override
    public Flow<DesktopConfig> requestDesktopConfig(Desktop desktop) {
        Intrinsics.checkNotNullParameter(desktop, "desktop");
        return FlowKt.flowOf((Object) null);
    }

    @Override
    public Flow<String> requestStudyDeskBg() {
        return FlowKt.flowOf((Object) null);
    }

    @Override
    public Object showTrafficDialog(CharSequence charSequence, View.OnClickListener onClickListener, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override
    public void updateSecondFloorSlideGuideStatus(boolean isNeed) {
    }
}
