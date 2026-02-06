package com.oneday.text.core;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.oneday.text.PowerTextCore;
import com.oneday.text.drawable.AsyncBitmapDrawable;
import com.oneday.text.listener.AsyncImgCallback;
import com.oneday.text.listener.ISpanClickListener;
import com.oneday.text.listener.ITagHandler;
import com.oneday.text.listener.ITagHandlerConfig;
import com.oneday.text.listener.ITagValidator;
import com.oneday.text.span.AlignCenterImageSpan;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeFilter;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\b\u0016¢\u0006\u0002\u0010\u0005B#\b\u0016\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bB+\b\u0016\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0002\u0010\rB\u0017\b\u0016\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u000f¢\u0006\u0002\u0010\u0010B;\b\u0016\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u000f¢\u0006\u0002\u0010\u0011J\u0010\u0010.\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0002J\u0018\u00100\u001a\u00020\u00002\u0010\u00101\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010%J\u0010\u00102\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010'J\b\u00104\u001a\u00020\nH\u0016J\u000e\u00104\u001a\u00020\u00002\u0006\u00104\u001a\u00020\nJ\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0007J\b\u00105\u001a\u00020\u0003H\u0016J\b\u00106\u001a\u00020\u0007H\u0002J)\u00107\u001a\u0004\u0018\u0001H8\"\u0010\b\u0000\u00108*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010#2\u0006\u00109\u001a\u00020\"H\u0016¢\u0006\u0002\u0010:J\n\u0010;\u001a\u0004\u0018\u00010\u0002H\u0016J\n\u0010<\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010=\u001a\u00020\u0016H\u0016J\u001a\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020\u0007H\u0016J\b\u0010C\u001a\u00020\u0007H\u0016J\u000e\u0010C\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0007J\b\u0010D\u001a\u00020\nH\u0016J\u000e\u0010D\u001a\u00020\u00002\u0006\u0010D\u001a\u00020\nJ\u0018\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010#2\u0006\u0010F\u001a\u00020\"H\u0002J\b\u0010G\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\nJ\u0010\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u0007H\u0014J\u0010\u0010K\u001a\u00020I2\u0006\u0010L\u001a\u00020MH\u0016J\u0018\u0010N\u001a\u00020I2\u0006\u0010O\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\u0007H\u0016J\u0010\u0010P\u001a\u00020I2\u0006\u0010O\u001a\u00020\u0014H\u0016J\u0016\u0010Q\u001a\u00020I2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00020#H\u0002J\u0010\u0010S\u001a\u00020I2\u0006\u0010S\u001a\u00020\u0016H\u0004J\u000e\u0010T\u001a\u00020\u00002\u0006\u0010U\u001a\u00020\u001cJ\u001a\u0010V\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020\u0007H\u0016J\n\u00103\u001a\u0004\u0018\u00010'H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0007J\b\u0010\t\u001a\u00020\nH\u0016J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\b\u0010W\u001a\u00020+H\u0016J\u000e\u0010W\u001a\u00020\u00002\u0006\u0010X\u001a\u00020+R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00070\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010 \u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020#0!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Y"}, d2 = {"Lcom/oneday/text/core/TagBuilder;", "Lorg/jsoup/select/NodeFilter;", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/listener/AsyncImgCallback;", "Lcom/oneday/text/listener/ISpanClickListener;", "()V", "formulaColor", "", "textColor", "textSize", "", "(IIF)V", "maxShownWidth", "(IIFF)V", "tagHandlerFactory", "Lcom/oneday/text/core/AbsTagHandlerFactory;", "(Lcom/oneday/text/core/AbsTagHandlerFactory;)V", "(IIFFLcom/oneday/text/core/AbsTagHandlerFactory;)V", "mAsyncImgStates", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/oneday/text/drawable/AsyncBitmapDrawable;", "mBuilder", "Landroid/text/SpannableStringBuilder;", "mDensity", "mFormulaColor", "mImgAlpha", "mImgScale", "mIsValidateOnly", "", "mMaxShownWidth", "mParentConfig", "mTagHandlerFactory", "mTagHandlers", "Ljava/util/HashMap;", "", "Lcom/oneday/text/listener/ITagHandler;", "mTagValidator", "Lcom/oneday/text/listener/ITagValidator;", "mTargetView", "Landroid/widget/TextView;", "mTextColor", "mTextSize", "mTypeFace", "Landroid/graphics/Typeface;", "mUnFinishedAsyncCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "addParentConfig", "parentConfig", "addTagValidator", "tagValidator", "addTargetView", "targetView", "density", "getAsyncImgCallback", "getAsyncImgTotalState", "getHandler", "T", "tag", "(Ljava/lang/String;)Lcom/oneday/text/listener/ITagHandler;", "getParentConfig", "getSpanClickListener", "getSpannableBuilder", "head", "Lorg/jsoup/select/NodeFilter$FilterResult;", "node", "Lorg/jsoup/nodes/Node;", "depth", "imgAlpha", "imgScale", "initHandler", "tagName", "maxShownHeight", "onAsyncImgTotalLoad", "", "state", "onImageSpanClick", "imageSpan", "Lcom/oneday/text/span/AlignCenterImageSpan;", "onLoadFinished", "asyncBitmapDrawable", "onLoadStarted", "putTagHandler", "tagHandler", "resetBuilder", "setIsValidateOnly", "isValidateOnly", "tail", "typeFace", "typeface", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public class TagBuilder implements NodeFilter, ITagHandlerConfig, AsyncImgCallback, ISpanClickListener {
    private final ConcurrentHashMap<AsyncBitmapDrawable, Integer> mAsyncImgStates;
    private SpannableStringBuilder mBuilder;
    private float mDensity;
    private int mFormulaColor;
    private int mImgAlpha;
    private float mImgScale;
    private boolean mIsValidateOnly;
    private float mMaxShownWidth;
    private ITagHandlerConfig mParentConfig;
    private final AbsTagHandlerFactory<ITagHandlerConfig> mTagHandlerFactory;
    private HashMap<String, ITagHandler<ITagHandlerConfig>> mTagHandlers;
    private ITagValidator<ITagHandlerConfig> mTagValidator;
    private TextView mTargetView;
    private int mTextColor;
    private float mTextSize;
    private Typeface mTypeFace;
    private final AtomicInteger mUnFinishedAsyncCount;

    public TagBuilder() {
        this(-1, -1, -1.0f, -1.0f);
    }

    public TagBuilder(int i, int i2, float f) {
        this(i, i2, f, -1.0f);
    }

    public TagBuilder(int i, int i2, float f, float f2) {
        this(i, i2, f, f2, new TagHandlerFactory());
    }

    public TagBuilder(int i, int i2, float f, float f2, AbsTagHandlerFactory<? extends ITagHandlerConfig> absTagHandlerFactory) {
        Intrinsics.checkParameterIsNotNull(absTagHandlerFactory, "tagHandlerFactory");
        this.mUnFinishedAsyncCount = new AtomicInteger();
        this.mAsyncImgStates = new ConcurrentHashMap<>();
        this.mBuilder = new SpannableStringBuilder();
        this.mTagHandlers = new HashMap<>();
        this.mFormulaColor = -1;
        this.mTextColor = -1;
        this.mTextSize = -1.0f;
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkExpressionValueIsNotNull(typeface, "Typeface.DEFAULT");
        this.mTypeFace = typeface;
        this.mMaxShownWidth = -1.0f;
        this.mImgScale = 1.0f;
        this.mImgAlpha = -1;
        this.mDensity = PowerTextCore.INSTANCE.getDensity();
        this.mFormulaColor = i;
        this.mTextColor = i2;
        this.mTextSize = f;
        this.mMaxShownWidth = f2;
        this.mTagHandlerFactory = absTagHandlerFactory;
    }

    public TagBuilder(AbsTagHandlerFactory<? extends ITagHandlerConfig> absTagHandlerFactory) {
        this(-1, -1, -1.0f, -1.0f, absTagHandlerFactory);
        Intrinsics.checkParameterIsNotNull(absTagHandlerFactory, "tagHandlerFactory");
    }

    private final int getAsyncImgTotalState() {
        Iterator<AsyncBitmapDrawable> it = this.mAsyncImgStates.keySet().iterator();
        while (it.hasNext()) {
            Integer num = this.mAsyncImgStates.get(it.next());
            if (num == null || 1 != num.intValue()) {
                return 2;
            }
        }
        return 1;
    }

    private final ITagHandler<ITagHandlerConfig> initHandler(String tagName) {
        ITagHandler<ITagHandlerConfig> handler = getHandler(tagName);
        if (handler == null && (handler = this.mTagHandlerFactory.initTagHandler$power_text_core_release(tagName)) != null) {
            handler.addConfig(this);
            putTagHandler(handler);
        }
        return handler;
    }

    private final void putTagHandler(ITagHandler<ITagHandlerConfig> tagHandler) {
        this.mTagHandlers.put(tagHandler.getMTagName(), tagHandler);
    }

    public final TagBuilder addParentConfig(ITagHandlerConfig parentConfig) {
        if (parentConfig != null) {
            this.mBuilder = parentConfig.getMBuilder();
        }
        this.mParentConfig = parentConfig;
        return this;
    }

    public final TagBuilder addTagValidator(ITagValidator<? extends ITagHandlerConfig> tagValidator) {
        boolean z = tagValidator instanceof ITagValidator;
        ITagValidator<ITagHandlerConfig> iTagValidator = tagValidator;
        if (!z) {
            iTagValidator = 0;
        }
        this.mTagValidator = iTagValidator;
        return this;
    }

    public final TagBuilder addTargetView(TextView targetView) {
        this.mTargetView = targetView;
        return this;
    }

    @Override
    public float density() {
        float density = PowerTextCore.INSTANCE.getDensity();
        float f = this.mDensity;
        if (f != density) {
            return f;
        }
        ITagHandlerConfig mParentConfig = getMParentConfig();
        return mParentConfig != null ? mParentConfig.density() : density;
    }

    public final TagBuilder density(float density) {
        this.mDensity = density;
        return this;
    }

    @Override
    public int formulaColor() {
        int i = this.mFormulaColor;
        if (i != -1) {
            return i;
        }
        ITagHandlerConfig mParentConfig = getMParentConfig();
        if (mParentConfig != null) {
            return mParentConfig.formulaColor();
        }
        return -1;
    }

    public final TagBuilder formulaColor(int formulaColor) {
        this.mFormulaColor = formulaColor;
        return this;
    }

    @Override
    public AsyncImgCallback getAsyncImgCallback() {
        AsyncImgCallback asyncImgCallback;
        ITagHandlerConfig mParentConfig = getMParentConfig();
        return (mParentConfig == null || (asyncImgCallback = mParentConfig.getAsyncImgCallback()) == null) ? this : asyncImgCallback;
    }

    @Override
    public <T extends ITagHandler<ITagHandlerConfig>> T getHandler(String tag) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        ITagHandler<ITagHandlerConfig> iTagHandler = this.mTagHandlers.get(tag);
        if (!(iTagHandler instanceof ITagHandler)) {
            iTagHandler = null;
        }
        return (T) iTagHandler;
    }

    @Override
    public ITagHandlerConfig getMParentConfig() {
        return this.mParentConfig;
    }

    @Override
    public ISpanClickListener getSpanClickListener() {
        ISpanClickListener spanClickListener;
        ITagHandlerConfig mParentConfig = getMParentConfig();
        return (mParentConfig == null || (spanClickListener = mParentConfig.getSpanClickListener()) == null) ? this : spanClickListener;
    }

    @Override
    public SpannableStringBuilder getMBuilder() {
        return this.mBuilder;
    }

    @Override
    public NodeFilter.FilterResult head(Node node, int depth) {
        NodeFilter.FilterResult filterResult;
        if (node == null) {
            return NodeFilter.FilterResult.STOP;
        }
        ITagValidator<ITagHandlerConfig> iTagValidator = this.mTagValidator;
        if (iTagValidator != null) {
            iTagValidator.validateTag(this, node, true);
        }
        if (this.mIsValidateOnly) {
            return NodeFilter.FilterResult.CONTINUE;
        }
        String strNodeName = node.nodeName();
        Intrinsics.checkExpressionValueIsNotNull(strNodeName, "node.nodeName()");
        ITagHandler<ITagHandlerConfig> iTagHandlerInitHandler = initHandler(strNodeName);
        if (iTagHandlerInitHandler != null) {
            iTagHandlerInitHandler.start(this.mBuilder, node);
        }
        return (iTagHandlerInitHandler == null || (filterResult = iTagHandlerInitHandler.getFilterResult()) == null) ? NodeFilter.FilterResult.CONTINUE : filterResult;
    }

    @Override
    public int imgAlpha() {
        int i = this.mImgAlpha;
        if (i >= 0) {
            return i;
        }
        ITagHandlerConfig mParentConfig = getMParentConfig();
        if (mParentConfig != null) {
            return mParentConfig.imgAlpha();
        }
        return 255;
    }

    public final TagBuilder imgAlpha(int imgAlpha) {
        if (!(imgAlpha >= 0 && 255 >= imgAlpha)) {
            throw new IllegalArgumentException("imgAlpha must be in 0..255".toString());
        }
        this.mImgAlpha = imgAlpha;
        return this;
    }

    @Override
    public float imgScale() {
        float f = this.mImgScale;
        if (f != 1.0f) {
            return f;
        }
        ITagHandlerConfig mParentConfig = getMParentConfig();
        if (mParentConfig != null) {
            return mParentConfig.imgScale();
        }
        return 1.0f;
    }

    public final TagBuilder imgScale(float imgScale) {
        this.mImgScale = imgScale;
        return this;
    }

    @Override
    public float maxShownHeight() {
        return -1.0f;
    }

    @Override
    public float maxShownWidth() {
        float f = this.mMaxShownWidth;
        if (f != -1.0f) {
            return f;
        }
        ITagHandlerConfig mParentConfig = getMParentConfig();
        if (mParentConfig != null) {
            return mParentConfig.maxShownWidth();
        }
        return -1.0f;
    }

    public final TagBuilder maxShownWidth(float maxShownWidth) {
        this.mMaxShownWidth = maxShownWidth;
        return this;
    }

    protected void onAsyncImgTotalLoad(int state) {
    }

    @Override
    public void onImageSpanClick(AlignCenterImageSpan imageSpan) {
        Intrinsics.checkParameterIsNotNull(imageSpan, "imageSpan");
    }

    @Override
    public void onLoadFinished(AsyncBitmapDrawable asyncBitmapDrawable, int state) {
        Intrinsics.checkParameterIsNotNull(asyncBitmapDrawable, "asyncBitmapDrawable");
        this.mAsyncImgStates.put(asyncBitmapDrawable, Integer.valueOf(state));
        if (this.mUnFinishedAsyncCount.decrementAndGet() == 0) {
            TextView textViewTargetView = targetView();
            if (textViewTargetView != null) {
                textViewTargetView.setText(getMBuilder());
            }
            onAsyncImgTotalLoad(getAsyncImgTotalState());
        }
    }

    @Override
    public void onLoadStarted(AsyncBitmapDrawable asyncBitmapDrawable) {
        Intrinsics.checkParameterIsNotNull(asyncBitmapDrawable, "asyncBitmapDrawable");
        this.mAsyncImgStates.put(asyncBitmapDrawable, 0);
        this.mUnFinishedAsyncCount.incrementAndGet();
        onAsyncImgTotalLoad(0);
    }

    protected final void resetBuilder(SpannableStringBuilder resetBuilder) {
        Intrinsics.checkParameterIsNotNull(resetBuilder, "resetBuilder");
        this.mBuilder = resetBuilder;
    }

    public final TagBuilder setIsValidateOnly(boolean isValidateOnly) {
        this.mIsValidateOnly = isValidateOnly;
        return this;
    }

    @Override
    public NodeFilter.FilterResult tail(Node node, int depth) {
        if (node == null) {
            return NodeFilter.FilterResult.STOP;
        }
        ITagValidator<ITagHandlerConfig> iTagValidator = this.mTagValidator;
        if (iTagValidator != null) {
            iTagValidator.validateTag(this, node, false);
        }
        if (this.mIsValidateOnly) {
            return NodeFilter.FilterResult.CONTINUE;
        }
        String strNodeName = node.nodeName();
        Intrinsics.checkExpressionValueIsNotNull(strNodeName, "node.nodeName()");
        ITagHandler<ITagHandlerConfig> iTagHandlerInitHandler = initHandler(strNodeName);
        if (iTagHandlerInitHandler != null) {
            iTagHandlerInitHandler.end(this.mBuilder, node);
        }
        return NodeFilter.FilterResult.CONTINUE;
    }

    @Override
    public TextView targetView() {
        TextView textView = this.mTargetView;
        if (textView != null) {
            return textView;
        }
        ITagHandlerConfig mParentConfig = getMParentConfig();
        if (mParentConfig != null) {
            return mParentConfig.targetView();
        }
        return null;
    }

    @Override
    public int textColor() {
        int i = this.mTextColor;
        if (i != -1) {
            return i;
        }
        ITagHandlerConfig mParentConfig = getMParentConfig();
        if (mParentConfig != null) {
            return mParentConfig.textColor();
        }
        return -1;
    }

    public final TagBuilder textColor(int textColor) {
        this.mTextColor = textColor;
        return this;
    }

    @Override
    public float textSize() {
        float f = this.mTextSize;
        if (f != -1.0f) {
            return f;
        }
        ITagHandlerConfig mParentConfig = getMParentConfig();
        if (mParentConfig != null) {
            return mParentConfig.textSize();
        }
        return -1.0f;
    }

    public final TagBuilder textSize(float textSize) {
        this.mTextSize = textSize;
        return this;
    }

    @Override
    public Typeface typeFace() {
        Typeface typeFace;
        if (!Intrinsics.areEqual(this.mTypeFace, Typeface.DEFAULT)) {
            return this.mTypeFace;
        }
        ITagHandlerConfig mParentConfig = getMParentConfig();
        if (mParentConfig != null && (typeFace = mParentConfig.typeFace()) != null) {
            return typeFace;
        }
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkExpressionValueIsNotNull(typeface, "Typeface.DEFAULT");
        return typeface;
    }

    public final TagBuilder typeFace(Typeface typeface) {
        Intrinsics.checkParameterIsNotNull(typeface, "typeface");
        this.mTypeFace = typeface;
        return this;
    }
}
