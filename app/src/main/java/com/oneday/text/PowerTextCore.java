package com.oneday.text;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.Spanned;
import android.widget.TextView;
import com.oneday.text.core.TagBuilder;
import com.oneday.text.listener.ITagHandlerConfig;
import com.oneday.text.utils.DeviceUtils;
import com.oneday.text.utils.PTCLogUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.scilab.forge.jlatexmath.core.AjLatexMath;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J0\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013J:\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0017\u001a\u00020\u00132\b\b\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013J\u0006\u0010\u0018\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\u0015J \u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J*\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0017\u001a\u00020\u00132\b\b\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015JB\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0017\u001a\u00020\u00132\b\b\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015J\u000e\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\nJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0011J\b\u0010%\u001a\u00020\rH\u0002JD\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\b\u0001\u0010\u0017\u001a\u00020\u00132\b\b\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015JJ\u0010*\u001a\u00020\r2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0017\u001a\u00020\u00132\b\b\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015J\u0016\u0010*\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010+\u001a\u00020'R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/oneday/text/PowerTextCore;", "", "()V", "IS_DEBUG_DRAW", "", "getIS_DEBUG_DRAW", "()Z", "setIS_DEBUG_DRAW", "(Z)V", "sContext", "Landroid/content/Context;", "sIsDeviceRooted", "append", "", "parentConfig", "Lcom/oneday/text/listener/ITagHandlerConfig;", "source", "", "textColor", "", "textSize", "", "imgAlpha", "formulaColor", "getContext", "getDensity", "getFormatSSB", "Landroid/text/Spanned;", "typeface", "Landroid/graphics/Typeface;", "density", "maxShownWidth", "init", "context", "initBodyElement", "Lorg/jsoup/nodes/Element;", "html", "initLog", "initTagBuilder", "Lcom/oneday/text/core/TagBuilder;", "targetView", "Landroid/widget/TextView;", "text", "tagBuilder", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class PowerTextCore {
    public static final PowerTextCore INSTANCE = new PowerTextCore();
    private static boolean IS_DEBUG_DRAW;
    private static Context sContext;
    private static boolean sIsDeviceRooted;

    private PowerTextCore() {
    }

    private final void initLog() {
        PTCLogUtils.Config stackOffset = PTCLogUtils.getConfig().setLogSwitch(true).setConsoleSwitch(true).setGlobalTag("PTC").setLogHeadSwitch(true).setLog2FileSwitch(false).setDir("").setFilePrefix("PTC").setFileExtension(".log").setBorderSwitch(true).setSingleTagSwitch(true).setStackDeep(1).setStackOffset(0);
        PTCLogUtils.Config fileFilter = stackOffset.setConsoleFilter(4).setFileFilter(4);
        Intrinsics.checkExpressionValueIsNotNull(fileFilter, "config.setConsoleFilter(…FileFilter(PTCLogUtils.I)");
        fileFilter.setSaveDays(30);
        PTCLogUtils.i(stackOffset.toString());
    }

    public final void append(ITagHandlerConfig parentConfig, String source, int textColor, float textSize) {
        Intrinsics.checkParameterIsNotNull(parentConfig, "parentConfig");
        Intrinsics.checkParameterIsNotNull(source, "source");
        append(parentConfig, source, textColor, textColor, textSize, 255);
    }

    public final void append(ITagHandlerConfig parentConfig, String source, int textColor, float textSize, int imgAlpha) {
        Intrinsics.checkParameterIsNotNull(parentConfig, "parentConfig");
        Intrinsics.checkParameterIsNotNull(source, "source");
        append(parentConfig, source, textColor, textColor, textSize, imgAlpha);
    }

    public final void append(ITagHandlerConfig parentConfig, String source, int formulaColor, int textColor, float textSize, int imgAlpha) {
        Intrinsics.checkParameterIsNotNull(parentConfig, "parentConfig");
        Intrinsics.checkParameterIsNotNull(source, "source");
        initBodyElement(source).filter(new TagBuilder(formulaColor, textColor, textSize).imgAlpha(imgAlpha).addParentConfig(parentConfig));
    }

    public final Context getContext() {
        Context context = sContext;
        if (context != null) {
            return context;
        }
        throw new IllegalArgumentException("you must call 'init(Context)' first!!!");
    }

    public final float getDensity() {
        Resources resources = getContext().getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "getContext().resources");
        return resources.getDisplayMetrics().density;
    }

    public final Spanned getFormatSSB(String source, int textColor, float textSize) {
        Intrinsics.checkParameterIsNotNull(source, "source");
        return getFormatSSB(source, textColor, textColor, textSize);
    }

    public final Spanned getFormatSSB(String source, int formulaColor, int textColor, float textSize) {
        Intrinsics.checkParameterIsNotNull(source, "source");
        TagBuilder tagBuilder = new TagBuilder(formulaColor, textColor, textSize);
        initBodyElement(source).filter(tagBuilder);
        return tagBuilder.getMBuilder();
    }

    public final Spanned getFormatSSB(String source, int formulaColor, int textColor, float textSize, Typeface typeface, float density, float maxShownWidth) {
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(typeface, "typeface");
        TagBuilder tagBuilderInitTagBuilder = initTagBuilder(null, formulaColor, textColor, textSize, typeface, density, maxShownWidth);
        initBodyElement(source).filter(tagBuilderInitTagBuilder);
        return tagBuilderInitTagBuilder.getMBuilder();
    }

    public final boolean getIS_DEBUG_DRAW() {
        return IS_DEBUG_DRAW;
    }

    public final void init(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        sContext = context.getApplicationContext();
        AjLatexMath.init(context);
        initLog();
        sIsDeviceRooted = DeviceUtils.INSTANCE.isDeviceRooted();
        PTCLogUtils.i("设备是否有root权限: " + sIsDeviceRooted);
    }

    public final Element initBodyElement(String html) {
        Intrinsics.checkParameterIsNotNull(html, "html");
        Document bodyFragment = Jsoup.parseBodyFragment(html);
        bodyFragment.outputSettings().prettyPrint(false);
        Element elementBody = bodyFragment.body();
        Intrinsics.checkExpressionValueIsNotNull(elementBody, "document.body()");
        return elementBody;
    }

    public final TagBuilder initTagBuilder(TextView targetView, int formulaColor, int textColor, float textSize, Typeface typeface, float density, float maxShownWidth) {
        Intrinsics.checkParameterIsNotNull(typeface, "typeface");
        TagBuilder tagBuilderDensity = new TagBuilder(formulaColor, textColor, textSize, maxShownWidth).typeFace(typeface).density(density);
        if (targetView != null) {
            tagBuilderDensity.addTargetView(targetView);
        }
        return tagBuilderDensity;
    }

    public final void setIS_DEBUG_DRAW(boolean z) {
        IS_DEBUG_DRAW = z;
    }

    public final void text(TextView targetView, String source, int formulaColor, int textColor, float textSize, Typeface typeface, float density, float maxShownWidth) {
        Intrinsics.checkParameterIsNotNull(targetView, "targetView");
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(typeface, "typeface");
        initBodyElement(source).filter(initTagBuilder(targetView, formulaColor, textColor, textSize, typeface, density, maxShownWidth));
    }

    public final void text(String source, TagBuilder tagBuilder) {
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(tagBuilder, "tagBuilder");
        initBodyElement(source).filter(tagBuilder);
    }
}
