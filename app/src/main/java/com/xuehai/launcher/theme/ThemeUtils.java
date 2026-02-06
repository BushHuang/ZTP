package com.xuehai.launcher.theme;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.theme.widgets.Tintable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/theme/ThemeUtils;", "", "()V", "sRecycleViewClearMethod", "Ljava/lang/reflect/Method;", "sRecycler", "Ljava/lang/reflect/Field;", "getSRecycler", "()Ljava/lang/reflect/Field;", "setSRecycler", "(Ljava/lang/reflect/Field;)V", "getWrapperActivity", "Landroid/app/Activity;", "context", "Landroid/content/Context;", "refreshView", "", "view", "Landroid/view/View;", "themeResId", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ThemeUtils {
    public static final ThemeUtils INSTANCE = new ThemeUtils();
    private static Method sRecycleViewClearMethod;
    private static Field sRecycler;

    private ThemeUtils() {
    }

    private final Activity getWrapperActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return getWrapperActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public final Field getSRecycler() {
        return sRecycler;
    }

    public final void refreshView(View view, int themeResId) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (view == 0 || themeResId <= 0) {
            return;
        }
        view.destroyDrawingCache();
        int i = 0;
        if (view instanceof Tintable) {
            ((Tintable) view).tint(themeResId);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                while (i < childCount) {
                    refreshView(viewGroup.getChildAt(i), themeResId);
                    i++;
                }
                return;
            }
            return;
        }
        if (view instanceof RecyclerView) {
            try {
                if (sRecycler == null) {
                    Field declaredField = RecyclerView.class.getDeclaredField("mRecycler");
                    sRecycler = declaredField;
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                    }
                }
                if (sRecycleViewClearMethod == null) {
                    Method declaredMethod = Class.forName("androidx.recyclerview.widget.RecyclerView$Recycler").getDeclaredMethod("clear", new Class[0]);
                    sRecycleViewClearMethod = declaredMethod;
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                    }
                }
                Method method = sRecycleViewClearMethod;
                if (method != null) {
                    Field field = sRecycler;
                    method.invoke(field != null ? field.get(view) : null, new Object[0]);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            RecyclerView recyclerView = (RecyclerView) view;
            recyclerView.getRecycledViewPool().clear();
            recyclerView.invalidateItemDecorations();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            int childCount2 = viewGroup2.getChildCount();
            while (i < childCount2) {
                refreshView(viewGroup2.getChildAt(i), themeResId);
                i++;
            }
        }
    }

    public final void setSRecycler(Field field) {
        sRecycler = field;
    }
}
