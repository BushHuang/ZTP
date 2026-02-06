package com.xh.module.taskrewardstu.base.pop;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.transition.Transition;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import androidx.core.widget.PopupWindowCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b)\b\u0016\u0018\u0000 ¨\u00012\u00020\u0001:\u0006¨\u0001©\u0001ª\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010S\u001a\u00020T2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020WH\u0003J\u0010\u0010U\u001a\u00020T2\u0006\u0010X\u001a\u00020&H\u0003J(\u0010Y\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u00132\u0006\u0010\\\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u0013H\u0002J(\u0010^\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u00132\u0006\u0010`\u001a\u00020\u00132\u0006\u0010a\u001a\u00020\u0013H\u0002J\b\u0010b\u001a\u00020TH\u0002J\u0010\u0010c\u001a\u00020T2\u0006\u0010V\u001a\u00020WH\u0003J\u0010\u0010c\u001a\u00020T2\u0006\u0010X\u001a\u00020&H\u0003J\u0006\u0010d\u001a\u00020TJ\u0006\u0010e\u001a\u00020TJ#\u0010f\u001a\u0004\u0018\u0001Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00062\b\b\u0001\u0010h\u001a\u00020\u0013¢\u0006\u0002\u0010iJ\b\u0010j\u001a\u00020TH\u0002J\b\u0010k\u001a\u00020TH\u0002J\b\u0010l\u001a\u00020TH\u0016J\b\u0010m\u001a\u00020TH\u0016J\b\u0010n\u001a\u00020TH\u0016J\u0010\u0010o\u001a\u00020T2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010p\u001a\u00020TH\u0002J!\u0010q\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\b\u0010r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010sJ!\u0010t\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\b\b\u0001\u0010u\u001a\u00020\u0013¢\u0006\u0002\u0010vJ\u001f\u0010w\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\u0006\u0010x\u001a\u00020\f¢\u0006\u0002\u0010yJ!\u0010z\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010sJ1\u0010z\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010{\u001a\u00020\u00132\u0006\u0010|\u001a\u00020\u0013¢\u0006\u0002\u0010}J!\u0010z\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\b\b\u0001\u0010~\u001a\u00020\u0013¢\u0006\u0002\u0010vJ \u0010z\u001a\u00020T2\b\b\u0001\u0010~\u001a\u00020\u00132\u0006\u0010{\u001a\u00020\u00132\u0006\u0010|\u001a\u00020\u0013J\u001b\u0010\u007f\u001a\u00020\u00002\u0013\u0010\u0080\u0001\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u0001\u0018\u00010\u0081\u0001J#\u0010\u0083\u0001\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\t\b\u0001\u0010\u0084\u0001\u001a\u00020\u0013¢\u0006\u0002\u0010vJ$\u0010\u0085\u0001\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\t\b\u0001\u0010\u0086\u0001\u001a\u00020 ¢\u0006\u0003\u0010\u0087\u0001J!\u0010\u0088\u0001\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\u0006\u0010X\u001a\u00020&¢\u0006\u0003\u0010\u0089\u0001J&\u0010\u008a\u0001\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0003\u0010\u008c\u0001J&\u0010\u008d\u0001\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0003\u0010\u008c\u0001J\u0010\u0010\u008f\u0001\u001a\u00020T2\u0007\u0010\u0090\u0001\u001a\u00020\fJ\u001f\u0010\u0091\u0001\u001a\u0002Hg\"\b\b\u0000\u0010g*\u00020\u00002\u0007\u0010\u0092\u0001\u001a\u00020\f¢\u0006\u0002\u0010yJ\u000f\u0010\u0093\u0001\u001a\u00020T2\u0006\u0010|\u001a\u00020\u0013J#\u0010\u0094\u0001\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\t\b\u0001\u0010\u0095\u0001\u001a\u00020\u0013¢\u0006\u0002\u0010vJ!\u0010\u0096\u0001\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\u0007\u0010\u0097\u0001\u001a\u00020\u0013¢\u0006\u0002\u0010vJ!\u0010\u0098\u0001\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\u0007\u0010\u0099\u0001\u001a\u00020\u0013¢\u0006\u0002\u0010vJ$\u0010\u009a\u0001\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0003\u0010\u009c\u0001J\u0010\u0010\u009d\u0001\u001a\u00020T2\u0007\u0010\u009e\u0001\u001a\u00020\fJ#\u0010\u009f\u0001\u001a\u0002Hg\"\n\b\u0000\u0010g*\u0004\u0018\u00010\u00002\t\b\u0001\u0010 \u0001\u001a\u00020\u0013¢\u0006\u0002\u0010vJ\u000f\u0010¡\u0001\u001a\u00020T2\u0006\u0010{\u001a\u00020\u0013J\u0007\u0010¢\u0001\u001a\u00020TJ,\u0010¢\u0001\u001a\u00020T2\u0006\u0010Z\u001a\u00020\u00062\u0007\u0010\u0097\u0001\u001a\u00020\u00132\u0007\u0010\u0099\u0001\u001a\u00020\u00132\u0007\u0010£\u0001\u001a\u00020\u0013H\u0007J\u0011\u0010¢\u0001\u001a\u00020T2\b\u0010Z\u001a\u0004\u0018\u00010\u0006J#\u0010¢\u0001\u001a\u00020T2\b\u0010Z\u001a\u0004\u0018\u00010\u00062\u0007\u0010\u0097\u0001\u001a\u00020\u00132\u0007\u0010\u0099\u0001\u001a\u00020\u0013J\u0007\u0010¤\u0001\u001a\u00020TJ9\u0010¤\u0001\u001a\u00020T2\u0006\u0010Z\u001a\u00020\u00062\b\b\u0001\u0010_\u001a\u00020\u00132\b\b\u0001\u0010[\u001a\u00020\u00132\b\b\u0002\u0010]\u001a\u00020\u00132\b\b\u0002\u0010a\u001a\u00020\u0013H\u0007J+\u0010¥\u0001\u001a\u00020T2\u0007\u0010¦\u0001\u001a\u00020\u00062\u0007\u0010£\u0001\u001a\u00020\u00132\u0007\u0010\u0097\u0001\u001a\u00020\u00132\u0007\u0010\u0099\u0001\u001a\u00020\u0013JE\u0010§\u0001\u001a\u00020T2\u0006\u0010{\u001a\u00020\u00132\u0006\u0010|\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020\u00062\b\b\u0001\u0010_\u001a\u00020\u00132\b\b\u0001\u0010[\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u00132\u0006\u0010a\u001a\u00020\u0013H\u0002R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u00138\u0004@\u0004X\u0085\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\u001a\u0010\u001f\u001a\u00020 X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00101\u001a\u0004\u0018\u00010,X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u000e\u00104\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u00020\fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\r\"\u0004\b7\u0010\u000fR\u001a\u00108\u001a\u00020\u0013X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0015\"\u0004\b:\u0010\u0017R\u0018\u0010;\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020\u0013X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0015\"\u0004\b@\u0010\u0017R\u000e\u0010A\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010F\u001a\u00020\fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\r\"\u0004\bH\u0010\u000fR\u0018\u0010I\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\bJ\u0010=R\u001a\u0010K\u001a\u00020\u0013X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0015\"\u0004\bM\u0010\u0017R\"\u0010P\u001a\u0004\u0018\u00010O2\b\u0010N\u001a\u0004\u0018\u00010O@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010R¨\u0006«\u0001"}, d2 = {"Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "Landroid/widget/PopupWindow$OnDismissListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "getContext", "()Landroid/content/Context;", "isBackgroundDim", "", "()Z", "setBackgroundDim", "(Z)V", "isOnlyGetWH", "mAnchorView", "mAnimationStyle", "", "getMAnimationStyle", "()I", "setMAnimationStyle", "(I)V", "mContentView", "getMContentView", "setMContentView", "(Landroid/view/View;)V", "mDimColor", "getMDimColor", "setMDimColor", "mDimValue", "", "getMDimValue", "()F", "setMDimValue", "(F)V", "mDimView", "Landroid/view/ViewGroup;", "getMDimView", "()Landroid/view/ViewGroup;", "setMDimView", "(Landroid/view/ViewGroup;)V", "mEnterTransition", "Landroid/transition/Transition;", "getMEnterTransition", "()Landroid/transition/Transition;", "setMEnterTransition", "(Landroid/transition/Transition;)V", "mExitTransition", "getMExitTransition", "setMExitTransition", "mFocusAndOutsideEnable", "mFocusable", "getMFocusable", "setMFocusable", "mHeight", "getMHeight", "setMHeight", "mHorizontalGravity", "getMHorizontalGravity$annotations", "()V", "mLayoutId", "getMLayoutId", "setMLayoutId", "mOffsetX", "mOffsetY", "mOnDismissListener", "mOnGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "mOutsideTouchable", "getMOutsideTouchable", "setMOutsideTouchable", "mVerticalGravity", "getMVerticalGravity$annotations", "mWidth", "getMWidth", "setMWidth", "<set-?>", "Landroid/widget/PopupWindow;", "popupWindow", "getPopupWindow", "()Landroid/widget/PopupWindow;", "addGlobalLayoutListener", "", "applyDim", "activity", "Landroid/app/Activity;", "dimView", "calculateX", "anchor", "horizGravity", "measuredW", "x", "calculateY", "vertGravity", "measuredH", "y", "clearBackgroundDim", "clearDim", "createPopup", "dismiss", "getView", "T", "viewId", "(I)Landroid/view/View;", "handleBackgroundDim", "handleDismiss", "onDismiss", "onPopupWindowCreated", "onPopupWindowDismiss", "onPopupWindowViewCreated", "removeGlobalLayoutListener", "setAnchorView", "view", "(Landroid/view/View;)Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "setAnimationStyle", "animationStyle", "(I)Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "setBackgroundDimEnable", "isDim", "(Z)Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "setContentView", "width", "height", "(Landroid/view/View;II)Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "layoutId", "setData", "data", "", "", "setDimColor", "color", "setDimValue", "dimValue", "(F)Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "setDimView", "(Landroid/view/ViewGroup;)Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "setEnterTransition", "enterTransition", "(Landroid/transition/Transition;)Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "setExitTransition", "exitTransition", "setFocusAndOutsideEnable", "focusAndOutsideEnable", "setFocusable", "focusable", "setHeight", "setHorizontalGravity", "horizontalGravity", "setOffsetX", "offsetX", "setOffsetY", "offsetY", "setOnDismissListener", "listener", "(Landroid/widget/PopupWindow$OnDismissListener;)Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "setOutsideTouchable", "outsideTouchable", "setVerticalGravity", "verticalGravity", "setWidth", "showAsDropDown", "gravity", "showAtAnchorView", "showAtLocation", "parent", "updateLocation", "Companion", "HorizontalGravity", "VerticalGravity", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class BasePopupWindow implements PopupWindow.OnDismissListener {
    private static final float DEFAULT_DIM = 0.7f;
    private static final String TAG = "BasePopup";
    private final Context context;
    private boolean isBackgroundDim;
    private boolean isOnlyGetWH;
    private View mAnchorView;
    private int mAnimationStyle;
    private View mContentView;
    private int mDimColor;
    private float mDimValue;
    private ViewGroup mDimView;
    private Transition mEnterTransition;
    private Transition mExitTransition;
    private boolean mFocusAndOutsideEnable;
    private boolean mFocusable;
    private int mHeight;
    private int mHorizontalGravity;
    private int mLayoutId;
    private int mOffsetX;
    private int mOffsetY;
    private PopupWindow.OnDismissListener mOnDismissListener;
    private final ViewTreeObserver.OnGlobalLayoutListener mOnGlobalLayoutListener;
    private boolean mOutsideTouchable;
    private int mVerticalGravity;
    private int mWidth;
    private PopupWindow popupWindow;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow$HorizontalGravity;", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    public @interface HorizontalGravity {
        public static final int ALIGN_LEFT = 3;
        public static final int ALIGN_RIGHT = 4;
        public static final int CENTER = 0;

        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int LEFT = 1;
        public static final int RIGHT = 2;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow$HorizontalGravity$Companion;", "", "()V", "ALIGN_LEFT", "", "ALIGN_RIGHT", "CENTER", "LEFT", "RIGHT", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            static final Companion $$INSTANCE = new Companion();
            public static final int ALIGN_LEFT = 3;
            public static final int ALIGN_RIGHT = 4;
            public static final int CENTER = 0;
            public static final int LEFT = 1;
            public static final int RIGHT = 2;

            private Companion() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow$VerticalGravity;", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    public @interface VerticalGravity {
        public static final int ABOVE = 1;
        public static final int ALIGN_BOTTOM = 4;
        public static final int ALIGN_TOP = 3;
        public static final int BELOW = 2;
        public static final int CENTER = 0;

        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow$VerticalGravity$Companion;", "", "()V", "ABOVE", "", "ALIGN_BOTTOM", "ALIGN_TOP", "BELOW", "CENTER", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            static final Companion $$INSTANCE = new Companion();
            public static final int ABOVE = 1;
            public static final int ALIGN_BOTTOM = 4;
            public static final int ALIGN_TOP = 3;
            public static final int BELOW = 2;
            public static final int CENTER = 0;

            private Companion() {
            }
        }
    }

    public BasePopupWindow(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mFocusable = true;
        this.mOutsideTouchable = true;
        this.mDimValue = 0.7f;
        this.mDimColor = -16777216;
        this.mFocusAndOutsideEnable = true;
        this.mVerticalGravity = 2;
        this.mHorizontalGravity = 1;
        this.isOnlyGetWH = true;
        this.mOnGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                BasePopupWindow basePopupWindow = this.this$0;
                View contentView = basePopupWindow.getContentView();
                Intrinsics.checkNotNull(contentView);
                basePopupWindow.setMWidth(contentView.getWidth());
                BasePopupWindow basePopupWindow2 = this.this$0;
                View contentView2 = basePopupWindow2.getContentView();
                Intrinsics.checkNotNull(contentView2);
                basePopupWindow2.setMHeight(contentView2.getHeight());
                if (this.this$0.isOnlyGetWH) {
                    this.this$0.removeGlobalLayoutListener();
                    return;
                }
                if (this.this$0.getPopupWindow() == null) {
                    return;
                }
                BasePopupWindow basePopupWindow3 = this.this$0;
                int mWidth = basePopupWindow3.getMWidth();
                int mHeight = this.this$0.getMHeight();
                View view = this.this$0.mAnchorView;
                Intrinsics.checkNotNull(view);
                basePopupWindow3.updateLocation(mWidth, mHeight, view, this.this$0.mVerticalGravity, this.this$0.mHorizontalGravity, this.this$0.mOffsetX, this.this$0.mOffsetY);
                this.this$0.removeGlobalLayoutListener();
            }
        };
    }

    private final void addGlobalLayoutListener(View contentView) {
        Intrinsics.checkNotNull(contentView);
        contentView.getViewTreeObserver().addOnGlobalLayoutListener(this.mOnGlobalLayoutListener);
    }

    private final void applyDim(Activity activity) {
        View rootView = activity.getWindow().getDecorView().getRootView();
        if (rootView == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        ColorDrawable colorDrawable = new ColorDrawable(this.mDimColor);
        colorDrawable.setBounds(0, 0, viewGroup.getWidth(), viewGroup.getHeight());
        colorDrawable.setAlpha((int) (255 * this.mDimValue));
        viewGroup.getOverlay().add(colorDrawable);
    }

    private final void applyDim(ViewGroup dimView) {
        ColorDrawable colorDrawable = new ColorDrawable(this.mDimColor);
        colorDrawable.setBounds(0, 0, dimView.getWidth(), dimView.getHeight());
        colorDrawable.setAlpha((int) (255 * this.mDimValue));
        dimView.getOverlay().add(colorDrawable);
    }

    private final int calculateX(View anchor, int horizGravity, int measuredW, int x) {
        int width;
        if (horizGravity != 0) {
            if (horizGravity != 1) {
                if (horizGravity == 2) {
                    width = anchor.getWidth();
                } else {
                    if (horizGravity != 4) {
                        return x;
                    }
                    measuredW -= anchor.getWidth();
                }
            }
            return x - measuredW;
        }
        width = (anchor.getWidth() / 2) - (measuredW / 2);
        return x + width;
    }

    private final int calculateY(View anchor, int vertGravity, int measuredH, int y) {
        int height;
        if (vertGravity != 0) {
            if (vertGravity == 1) {
                measuredH += anchor.getHeight();
            } else if (vertGravity == 3) {
                height = anchor.getHeight();
            } else if (vertGravity != 4) {
                return y;
            }
            return y - measuredH;
        }
        height = (anchor.getHeight() / 2) + (measuredH / 2);
        return y - height;
    }

    private final void clearBackgroundDim() {
        if (Build.VERSION.SDK_INT < 18 || !this.isBackgroundDim) {
            return;
        }
        ViewGroup viewGroup = this.mDimView;
        if (viewGroup != null) {
            Intrinsics.checkNotNull(viewGroup);
            clearDim(viewGroup);
        } else if (getContentView() != null) {
            View contentView = getContentView();
            Intrinsics.checkNotNull(contentView);
            Context context = contentView.getContext();
            if (context == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
            }
            clearDim((Activity) context);
        }
    }

    private final void clearDim(Activity activity) {
        View rootView = activity.getWindow().getDecorView().getRootView();
        if (rootView == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ((ViewGroup) rootView).getOverlay().clear();
    }

    private final void clearDim(ViewGroup dimView) {
        dimView.getOverlay().clear();
    }

    private static final boolean m67createPopup$lambda0(PopupWindow popupWindow, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        if (i != 4) {
            return false;
        }
        popupWindow.dismiss();
        return true;
    }

    private static final boolean m68createPopup$lambda1(BasePopupWindow basePopupWindow, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(basePopupWindow, "this$0");
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        return (motionEvent.getAction() == 0 && (x < 0 || x >= basePopupWindow.mWidth || y < 0 || y >= basePopupWindow.mHeight)) || motionEvent.getAction() == 4;
    }

    private static void getMHorizontalGravity$annotations() {
    }

    private static void getMVerticalGravity$annotations() {
    }

    private final void handleBackgroundDim() {
        if (Build.VERSION.SDK_INT < 18 || !this.isBackgroundDim) {
            return;
        }
        ViewGroup viewGroup = this.mDimView;
        if (viewGroup != null) {
            Intrinsics.checkNotNull(viewGroup);
            applyDim(viewGroup);
        } else if (getContentView() != null) {
            View contentView = getContentView();
            Intrinsics.checkNotNull(contentView);
            Context context = contentView.getContext();
            if (context == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
            }
            applyDim((Activity) context);
        }
    }

    private final void handleDismiss() {
        PopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            Intrinsics.checkNotNull(onDismissListener);
            onDismissListener.onDismiss();
        }
        removeGlobalLayoutListener();
        clearBackgroundDim();
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            Intrinsics.checkNotNull(popupWindow);
            if (popupWindow.isShowing()) {
                PopupWindow popupWindow2 = this.popupWindow;
                Intrinsics.checkNotNull(popupWindow2);
                popupWindow2.dismiss();
            }
        }
        onPopupWindowDismiss();
    }

    private final void removeGlobalLayoutListener() {
        if (getContentView() != null) {
            View contentView = getContentView();
            Intrinsics.checkNotNull(contentView);
            contentView.getViewTreeObserver().removeOnGlobalLayoutListener(this.mOnGlobalLayoutListener);
        }
    }

    public static void showAtAnchorView$default(BasePopupWindow basePopupWindow, View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showAtAnchorView");
        }
        basePopupWindow.showAtAnchorView(view, i, i2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? 0 : i4);
    }

    private final void updateLocation(int width, int height, View anchor, int vertGravity, int horizGravity, int x, int y) {
        int iCalculateX = calculateX(anchor, horizGravity, width, x);
        int iCalculateY = calculateY(anchor, vertGravity, height, y);
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow == null) {
            return;
        }
        popupWindow.update(anchor, iCalculateX, iCalculateY, width, height);
    }

    public final void createPopup() {
        if (this.popupWindow == null) {
            this.popupWindow = new PopupWindow();
        }
        final PopupWindow popupWindow = this.popupWindow;
        Intrinsics.checkNotNull(popupWindow);
        onPopupWindowCreated();
        if (this.mContentView == null) {
            if (this.mLayoutId == 0) {
                throw new IllegalArgumentException("The content view is null");
            }
            this.mContentView = LayoutInflater.from(this.context).inflate(this.mLayoutId, (ViewGroup) null);
        }
        popupWindow.setContentView(this.mContentView);
        View view = this.mContentView;
        if (view == null) {
            throw new IllegalArgumentException("The content view is null");
        }
        int i = this.mWidth;
        if (i != 0) {
            popupWindow.setWidth(i);
        } else {
            popupWindow.setWidth(-2);
        }
        int i2 = this.mHeight;
        if (i2 != 0) {
            popupWindow.setHeight(i2);
        } else {
            popupWindow.setHeight(-2);
        }
        onPopupWindowViewCreated(view);
        int i3 = this.mAnimationStyle;
        if (i3 != 0) {
            popupWindow.setAnimationStyle(i3);
        }
        if (this.mFocusAndOutsideEnable) {
            popupWindow.setFocusable(this.mFocusable);
            popupWindow.setOutsideTouchable(this.mOutsideTouchable);
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            popupWindow.setFocusable(true);
            popupWindow.setOutsideTouchable(false);
            popupWindow.setBackgroundDrawable(null);
            popupWindow.getContentView().setFocusable(true);
            popupWindow.getContentView().setFocusableInTouchMode(true);
            popupWindow.getContentView().setOnKeyListener(new View.OnKeyListener() {
                @Override
                public final boolean onKey(View view2, int i4, KeyEvent keyEvent) {
                    return BasePopupWindow.m67createPopup$lambda0(popupWindow, view2, i4, keyEvent);
                }
            });
            popupWindow.setTouchInterceptor(new View.OnTouchListener() {
                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return BasePopupWindow.m68createPopup$lambda1(this.f$0, view2, motionEvent);
                }
            });
        }
        popupWindow.setOnDismissListener(this);
        if (Build.VERSION.SDK_INT >= 23) {
            Transition transition = this.mEnterTransition;
            if (transition != null) {
                popupWindow.setEnterTransition(transition);
            }
            Transition transition2 = this.mExitTransition;
            if (transition2 != null) {
                popupWindow.setExitTransition(transition2);
            }
        }
    }

    public final void dismiss() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            Intrinsics.checkNotNull(popupWindow);
            popupWindow.dismiss();
        }
    }

    public final View getContentView() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow == null) {
            return (View) null;
        }
        Intrinsics.checkNotNull(popupWindow);
        return popupWindow.getContentView();
    }

    public final Context getContext() {
        return this.context;
    }

    protected final int getMAnimationStyle() {
        return this.mAnimationStyle;
    }

    protected final View getMContentView() {
        return this.mContentView;
    }

    protected final int getMDimColor() {
        return this.mDimColor;
    }

    protected final float getMDimValue() {
        return this.mDimValue;
    }

    protected final ViewGroup getMDimView() {
        return this.mDimView;
    }

    protected final Transition getMEnterTransition() {
        return this.mEnterTransition;
    }

    protected final Transition getMExitTransition() {
        return this.mExitTransition;
    }

    protected final boolean getMFocusable() {
        return this.mFocusable;
    }

    protected final int getMHeight() {
        return this.mHeight;
    }

    protected final int getMLayoutId() {
        return this.mLayoutId;
    }

    protected final boolean getMOutsideTouchable() {
        return this.mOutsideTouchable;
    }

    protected final int getMWidth() {
        return this.mWidth;
    }

    public final PopupWindow getPopupWindow() {
        return this.popupWindow;
    }

    public final <T extends View> T getView(int viewId) {
        if (getContentView() == null) {
            return null;
        }
        View contentView = getContentView();
        Intrinsics.checkNotNull(contentView);
        return (T) contentView.findViewById(viewId);
    }

    protected final boolean getIsBackgroundDim() {
        return this.isBackgroundDim;
    }

    @Override
    public void onDismiss() {
        handleDismiss();
    }

    public void onPopupWindowCreated() {
        Log.d("BasePopup", "onPopupWindowCreated: ");
    }

    public void onPopupWindowDismiss() {
        Log.d("BasePopup", "onPopupWindowDismiss: ");
    }

    public void onPopupWindowViewCreated(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Log.d("BasePopup", "onPopupWindowViewCreated: ");
    }

    public final <T extends BasePopupWindow> T setAnchorView(View view) {
        this.mAnchorView = view;
        return (T) this;
    }

    public final <T extends BasePopupWindow> T setAnimationStyle(int animationStyle) {
        this.mAnimationStyle = animationStyle;
        return (T) this;
    }

    protected final void setBackgroundDim(boolean z) {
        this.isBackgroundDim = z;
    }

    public final <T extends BasePopupWindow> T setBackgroundDimEnable(boolean isDim) {
        this.isBackgroundDim = isDim;
        return (T) this;
    }

    public final <T extends BasePopupWindow> T setContentView(int layoutId) {
        this.mContentView = null;
        this.mLayoutId = layoutId;
        return (T) this;
    }

    public final <T extends BasePopupWindow> T setContentView(View contentView) {
        this.mContentView = contentView;
        this.mLayoutId = 0;
        return (T) this;
    }

    public final <T extends BasePopupWindow> T setContentView(View contentView, int width, int height) {
        this.mContentView = contentView;
        this.mLayoutId = 0;
        this.mWidth = width;
        this.mHeight = height;
        return (T) this;
    }

    public final void setContentView(int layoutId, int width, int height) {
        this.mContentView = null;
        this.mLayoutId = layoutId;
        this.mWidth = width;
        this.mHeight = height;
    }

    public final BasePopupWindow setData(List<String> data) {
        return this;
    }

    public final <T extends BasePopupWindow> T setDimColor(int color) {
        this.mDimColor = color;
        return (T) this;
    }

    public final <T extends BasePopupWindow> T setDimValue(float dimValue) {
        this.mDimValue = dimValue;
        return (T) this;
    }

    public final <T extends BasePopupWindow> T setDimView(ViewGroup dimView) {
        Intrinsics.checkNotNullParameter(dimView, "dimView");
        this.mDimView = dimView;
        return (T) this;
    }

    public final <T extends BasePopupWindow> T setEnterTransition(Transition enterTransition) {
        this.mEnterTransition = enterTransition;
        return (T) this;
    }

    public final <T extends BasePopupWindow> T setExitTransition(Transition exitTransition) {
        this.mExitTransition = exitTransition;
        return (T) this;
    }

    public final void setFocusAndOutsideEnable(boolean focusAndOutsideEnable) {
        this.mFocusAndOutsideEnable = focusAndOutsideEnable;
    }

    public final <T extends BasePopupWindow> T setFocusable(boolean focusable) {
        this.mFocusable = focusable;
        return (T) this;
    }

    public final void setHeight(int height) {
        this.mHeight = height;
    }

    public final <T extends BasePopupWindow> T setHorizontalGravity(int horizontalGravity) {
        this.mHorizontalGravity = horizontalGravity;
        return (T) this;
    }

    protected final void setMAnimationStyle(int i) {
        this.mAnimationStyle = i;
    }

    protected final void setMContentView(View view) {
        this.mContentView = view;
    }

    protected final void setMDimColor(int i) {
        this.mDimColor = i;
    }

    protected final void setMDimValue(float f) {
        this.mDimValue = f;
    }

    protected final void setMDimView(ViewGroup viewGroup) {
        this.mDimView = viewGroup;
    }

    protected final void setMEnterTransition(Transition transition) {
        this.mEnterTransition = transition;
    }

    protected final void setMExitTransition(Transition transition) {
        this.mExitTransition = transition;
    }

    protected final void setMFocusable(boolean z) {
        this.mFocusable = z;
    }

    protected final void setMHeight(int i) {
        this.mHeight = i;
    }

    protected final void setMLayoutId(int i) {
        this.mLayoutId = i;
    }

    protected final void setMOutsideTouchable(boolean z) {
        this.mOutsideTouchable = z;
    }

    protected final void setMWidth(int i) {
        this.mWidth = i;
    }

    public final <T extends BasePopupWindow> T setOffsetX(int offsetX) {
        this.mOffsetX = offsetX;
        return (T) this;
    }

    public final <T extends BasePopupWindow> T setOffsetY(int offsetY) {
        this.mOffsetY = offsetY;
        return (T) this;
    }

    public final <T extends BasePopupWindow> T setOnDismissListener(PopupWindow.OnDismissListener listener) {
        this.mOnDismissListener = listener;
        return (T) this;
    }

    public final void setOutsideTouchable(boolean outsideTouchable) {
        this.mOutsideTouchable = outsideTouchable;
    }

    public final <T extends BasePopupWindow> T setVerticalGravity(int verticalGravity) {
        this.mVerticalGravity = verticalGravity;
        return (T) this;
    }

    public final void setWidth(int width) {
        this.mWidth = width;
    }

    public final void showAsDropDown() {
        View view = this.mAnchorView;
        if (view == null) {
            return;
        }
        showAsDropDown(view, this.mOffsetX, this.mOffsetY);
    }

    public final void showAsDropDown(View anchor) {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow == null) {
            return;
        }
        handleBackgroundDim();
        this.mAnchorView = anchor;
        this.isOnlyGetWH = true;
        addGlobalLayoutListener(popupWindow.getContentView());
        popupWindow.showAsDropDown(anchor);
    }

    public final void showAsDropDown(View anchor, int offsetX, int offsetY) {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow == null) {
            return;
        }
        this.isOnlyGetWH = true;
        handleBackgroundDim();
        this.mAnchorView = anchor;
        this.mOffsetX = offsetX;
        this.mOffsetY = offsetY;
        addGlobalLayoutListener(popupWindow.getContentView());
        popupWindow.showAsDropDown(anchor, offsetX, offsetY);
    }

    public final void showAsDropDown(View anchor, int offsetX, int offsetY, int gravity) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow == null) {
            return;
        }
        handleBackgroundDim();
        this.mAnchorView = anchor;
        this.mOffsetX = offsetX;
        this.mOffsetY = offsetY;
        this.isOnlyGetWH = true;
        addGlobalLayoutListener(popupWindow.getContentView());
        PopupWindowCompat.showAsDropDown(popupWindow, anchor, offsetX, offsetY, gravity);
    }

    public final void showAtAnchorView() {
        View view = this.mAnchorView;
        if (view == null) {
            return;
        }
        showAtAnchorView$default(this, view, this.mVerticalGravity, this.mHorizontalGravity, 0, 0, 24, null);
    }

    public final void showAtAnchorView(View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "anchor");
        showAtAnchorView$default(this, view, i, i2, 0, 0, 24, null);
    }

    public final void showAtAnchorView(View view, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(view, "anchor");
        showAtAnchorView$default(this, view, i, i2, i3, 0, 16, null);
    }

    public final void showAtAnchorView(View anchor, int vertGravity, int horizGravity, int x, int y) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (this.popupWindow == null) {
            return;
        }
        this.mAnchorView = anchor;
        this.mOffsetX = x;
        this.mOffsetY = y;
        this.mVerticalGravity = vertGravity;
        this.mHorizontalGravity = horizGravity;
        this.isOnlyGetWH = false;
        handleBackgroundDim();
        View contentView = getContentView();
        addGlobalLayoutListener(contentView);
        Intrinsics.checkNotNull(contentView);
        contentView.measure(0, 0);
        int measuredWidth = this.mWidth;
        if (measuredWidth == 0) {
            measuredWidth = contentView.getMeasuredWidth();
        }
        int measuredHeight = this.mHeight;
        if (measuredHeight == 0) {
            measuredHeight = contentView.getMeasuredHeight();
        }
        int iCalculateX = calculateX(anchor, horizGravity, measuredWidth, x);
        int iCalculateY = calculateY(anchor, vertGravity, measuredHeight, y);
        PopupWindow popupWindow = this.popupWindow;
        Intrinsics.checkNotNull(popupWindow);
        PopupWindowCompat.showAsDropDown(popupWindow, anchor, iCalculateX, iCalculateY, 0);
    }

    public final void showAtLocation(View parent, int gravity, int offsetX, int offsetY) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow == null) {
            return;
        }
        handleBackgroundDim();
        this.mAnchorView = parent;
        this.mOffsetX = offsetX;
        this.mOffsetY = offsetY;
        this.isOnlyGetWH = true;
        addGlobalLayoutListener(popupWindow.getContentView());
        popupWindow.showAtLocation(parent, gravity, offsetX, offsetY);
    }
}
