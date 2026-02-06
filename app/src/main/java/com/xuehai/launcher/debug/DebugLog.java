package com.xuehai.launcher.debug;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.xuehai.launcher.component.MyLog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u0013\u001a\u00020\u0012J\u0018\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0018\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J \u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u001a\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00052\b\b\u0001\u0010\u001e\u001a\u00020\bH\u0002J\"\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0001\u0010\u001e\u001a\u00020\bH\u0002J\u0006\u0010\u001f\u001a\u00020\u0012J\u0018\u0010 \u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0018\u0010!\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J \u0010!\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/xuehai/launcher/debug/DebugLog;", "Lcom/xuehai/launcher/component/MyLog$LogListener;", "()V", "bufferCache", "Ljava/util/ArrayList;", "Landroid/text/SpannableString;", "Lkotlin/collections/ArrayList;", "colorD", "", "colorE", "colorI", "colorV", "colorW", "textRunnable", "Ljava/lang/Runnable;", "textView", "Landroid/widget/TextView;", "bind", "", "clear", "d", "tag", "", "msg", "e", "tr", "", "i", "log", "text", "colorInt", "unBind", "v", "w", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DebugLog implements MyLog.LogListener {
    private TextView textView;
    private final ArrayList<SpannableString> bufferCache = new ArrayList<>();
    private final int colorV = -16777216;
    private final int colorD = -16776961;
    private final int colorI = Color.parseColor("#008B38");
    private final int colorW = Color.parseColor("#C58F02");
    private final int colorE = -65536;
    private final Runnable textRunnable = new Runnable() {
        @Override
        public final void run() {
            DebugLog.m964textRunnable$lambda3(this.f$0);
        }
    };

    private final void log(SpannableString text, int colorInt) {
        TextView textView = this.textView;
        if (textView != null) {
            textView.removeCallbacks(this.textRunnable);
            textView.postDelayed(this.textRunnable, 1000L);
            synchronized (this.bufferCache) {
                text.setSpan(new ForegroundColorSpan(colorInt), 0, text.length(), 18);
                if (this.bufferCache.size() > 100) {
                    ArrayList arrayList = new ArrayList(this.bufferCache.subList(50, this.bufferCache.size()));
                    this.bufferCache.clear();
                    this.bufferCache.addAll(arrayList);
                }
                this.bufferCache.add(text);
            }
        }
    }

    private final void log(String tag, String msg, int colorInt) {
        log(new SpannableString(tag + ": " + msg), colorInt);
    }

    private static final void m964textRunnable$lambda3(DebugLog debugLog) {
        Intrinsics.checkNotNullParameter(debugLog, "this$0");
        TextView textView = debugLog.textView;
        if (textView != null) {
            synchronized (debugLog.bufferCache) {
                if (textView.getLineCount() > 500) {
                    textView.setText("");
                }
                Iterator<T> it = debugLog.bufferCache.iterator();
                while (it.hasNext()) {
                    textView.append((SpannableString) it.next());
                    textView.append("\n\n");
                }
                debugLog.bufferCache.clear();
                Unit unit = Unit.INSTANCE;
            }
            int lineCount = textView.getLineCount() * textView.getLineHeight();
            int height = textView.getHeight();
            if (lineCount > height) {
                textView.scrollTo(0, lineCount - height);
            }
        }
    }

    public final void bind(TextView textView) {
        this.textView = textView;
        MyLog.INSTANCE.getListeners().add(this);
    }

    public final void clear() {
        TextView textView = this.textView;
        if (textView != null) {
            textView.setText("");
            textView.scrollTo(0, 0);
        }
        TextView textView2 = this.textView;
        if (textView2 != null) {
            textView2.removeCallbacks(this.textRunnable);
        }
    }

    @Override
    public void d(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Intrinsics.areEqual("[Lc]::Debug", tag) || Intrinsics.areEqual("[Lc]::Http", tag)) {
            log(tag, msg, this.colorD);
        }
    }

    @Override
    public void e(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        log(tag, msg, this.colorE);
    }

    @Override
    public void e(String tag, String msg, Throwable tr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tr, "tr");
        log(tag, msg + "\n >>> " + tr.getMessage(), this.colorE);
    }

    @Override
    public void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        log(tag, msg, this.colorI);
    }

    public final void unBind() {
        this.textView = null;
        MyLog.INSTANCE.getListeners().remove(this);
    }

    @Override
    public void v(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Intrinsics.areEqual("[Lc]::Debug", tag)) {
            log(tag, msg, this.colorV);
        }
    }

    @Override
    public void w(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        log(tag, msg, this.colorW);
    }

    @Override
    public void w(String tag, String msg, Throwable tr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tr, "tr");
        log(tag, msg + "\n >>> " + tr.getMessage(), this.colorW);
    }
}
