package com.xuehai.launcher.home;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.home.HomeItem;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.theme.widgets.TintTextView;
import com.xuehai.provider.core.font.FontProvider;
import com.xuehai.provider.core.font.FontType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/home/HomeDayWordHolder;", "Lcom/xuehai/launcher/home/HomeViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "homeDayWordContentTv", "Lcom/xuehai/launcher/theme/widgets/TintTextView;", "kotlin.jvm.PlatformType", "getHomeDayWordContentTv", "()Lcom/xuehai/launcher/theme/widgets/TintTextView;", "homeDayWordFromTv", "getHomeDayWordFromTv", "setup", "", "homeItem", "Lcom/xuehai/launcher/home/HomeItem;", "tint", "themeResId", "", "Companion", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class HomeDayWordHolder extends HomeViewHolder {

    public static final Companion INSTANCE = new Companion(null);
    private final TintTextView homeDayWordContentTv;
    private final TintTextView homeDayWordFromTv;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/home/HomeDayWordHolder$Companion;", "", "()V", "create", "Lcom/xuehai/launcher/home/HomeDayWordHolder;", "viewGroup", "Landroid/view/ViewGroup;", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HomeDayWordHolder create(ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            View viewInflate = (ClientConfig.INSTANCE.isTeacherClient() ? LayoutInflater.from(new ContextThemeWrapper(viewGroup.getContext(), R.style.CustomTheme_Dark)) : LayoutInflater.from(viewGroup.getContext())).inflate(R.layout.home_day_word_item, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "newInflater.inflate(\n   …  false\n                )");
            return new HomeDayWordHolder(viewInflate);
        }
    }

    public HomeDayWordHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.homeDayWordContentTv = (TintTextView) view.findViewById(R.id.homeDayWordContentTv);
        this.homeDayWordFromTv = (TintTextView) view.findViewById(R.id.homeDayWordFromTv);
    }

    public final TintTextView getHomeDayWordContentTv() {
        return this.homeDayWordContentTv;
    }

    public final TintTextView getHomeDayWordFromTv() {
        return this.homeDayWordFromTv;
    }

    @Override
    public void setup(HomeItem homeItem) {
        Intrinsics.checkNotNullParameter(homeItem, "homeItem");
        if (homeItem instanceof HomeItem.DayWord) {
            this.homeDayWordContentTv.setTypeface(FontProvider.getTypeface(FontType.SERIF_BOLD));
            HomeItem.DayWord dayWord = (HomeItem.DayWord) homeItem;
            List<String> content = dayWord.getDayWords().getContent();
            if (content != null) {
                int i = 0;
                for (Object obj : content) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj;
                    if (i == 0) {
                        this.homeDayWordContentTv.setText(str);
                    } else {
                        this.homeDayWordContentTv.append("\n");
                        this.homeDayWordContentTv.append(str);
                    }
                    i = i2;
                }
            }
            this.homeDayWordFromTv.setText(dayWord.getDayWords().getSource());
        }
    }

    @Override
    public void tint(int themeResId) {
    }
}
