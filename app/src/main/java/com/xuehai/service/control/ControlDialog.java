package com.xuehai.service.control;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xuehai.service.lib.R;

public class ControlDialog extends Dialog {
    private String content;
    private View controlBottomDivider;
    private ControlCallBack controlCallBack;
    private TextView controlDialogContentTv;
    private TextView controlDialogExitBtn;
    private ImageView controlDialogIv;
    private TextView controlDialogSureBtn;
    private TextView controlDialogTitleTv;
    private FrameLayout controlWindowBg;
    private int drawableRes;
    private int exitBg;
    private String exitText;
    private boolean isBlur;
    private boolean isForward;
    private int sureBg;
    private String sureText;
    private String title;

    public interface ControlCallBack {
        void onExit();

        void onSure();
    }

    public ControlDialog(Context context, ControlCallBack controlCallBack) {
        this(context, false, controlCallBack);
    }

    public ControlDialog(Context context, boolean z, ControlCallBack controlCallBack) {
        super(context, R.style.XmDialog);
        this.drawableRes = R.mipmap.pic_time;
        this.sureBg = R.drawable.control_dialog_btn;
        this.isBlur = false;
        this.isForward = false;
        this.isBlur = z;
        setControlCallBack(controlCallBack);
        setCancelable(false);
    }

    private Bitmap blur(Context context, float f, Bitmap bitmap) throws Throwable {
        ScriptIntrinsicBlur scriptIntrinsicBlur;
        RenderScript renderScript;
        Allocation allocationCreateTyped;
        Bitmap bitmap2;
        Allocation allocation = null;
        scriptIntrinsicBlurCreate = null;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = null;
        allocation = null;
        allocation = null;
        allocation = null;
        if (Build.VERSION.SDK_INT < 17) {
            return null;
        }
        try {
            RenderScript renderScriptCreate = RenderScript.create(context);
            try {
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
                    try {
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                        try {
                            allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
                            try {
                                scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                                scriptIntrinsicBlurCreate.setRadius(f);
                                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                                scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                                allocationCreateTyped.copyTo(bitmapCreateBitmap);
                                if (allocationCreateFromBitmap != null) {
                                    allocationCreateFromBitmap.destroy();
                                }
                                if (allocationCreateTyped != null) {
                                    allocationCreateTyped.destroy();
                                }
                                if (scriptIntrinsicBlurCreate != null) {
                                    scriptIntrinsicBlurCreate.destroy();
                                }
                                if (renderScriptCreate == null) {
                                    return bitmapCreateBitmap;
                                }
                                renderScriptCreate.destroy();
                                return bitmapCreateBitmap;
                            } catch (Exception e) {
                                e = e;
                                renderScript = renderScriptCreate;
                                scriptIntrinsicBlur = scriptIntrinsicBlurCreate;
                                allocation = allocationCreateFromBitmap;
                                bitmap2 = bitmapCreateBitmap;
                                try {
                                    e.printStackTrace();
                                    if (allocation != null) {
                                    }
                                    if (allocationCreateTyped != null) {
                                    }
                                    if (scriptIntrinsicBlur != null) {
                                    }
                                    if (renderScript != null) {
                                    }
                                    return bitmap2;
                                } catch (Throwable th) {
                                    th = th;
                                    if (allocation != null) {
                                        allocation.destroy();
                                    }
                                    if (allocationCreateTyped != null) {
                                        allocationCreateTyped.destroy();
                                    }
                                    if (scriptIntrinsicBlur != null) {
                                        scriptIntrinsicBlur.destroy();
                                    }
                                    if (renderScript != null) {
                                        renderScript.destroy();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                renderScript = renderScriptCreate;
                                scriptIntrinsicBlur = scriptIntrinsicBlurCreate;
                                allocation = allocationCreateFromBitmap;
                                if (allocation != null) {
                                }
                                if (allocationCreateTyped != null) {
                                }
                                if (scriptIntrinsicBlur != null) {
                                }
                                if (renderScript != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            allocationCreateTyped = null;
                            allocation = allocationCreateFromBitmap;
                            bitmap2 = bitmapCreateBitmap;
                            renderScript = renderScriptCreate;
                            scriptIntrinsicBlur = allocationCreateTyped;
                            e.printStackTrace();
                            if (allocation != null) {
                            }
                            if (allocationCreateTyped != null) {
                            }
                            if (scriptIntrinsicBlur != null) {
                            }
                            if (renderScript != null) {
                            }
                            return bitmap2;
                        } catch (Throwable th3) {
                            th = th3;
                            renderScript = renderScriptCreate;
                            scriptIntrinsicBlur = null;
                            allocationCreateTyped = null;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        bitmap2 = bitmapCreateBitmap;
                        allocationCreateTyped = null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    renderScript = renderScriptCreate;
                    scriptIntrinsicBlur = null;
                    bitmap2 = null;
                    allocationCreateTyped = bitmap2;
                    e.printStackTrace();
                    if (allocation != null) {
                        allocation.destroy();
                    }
                    if (allocationCreateTyped != null) {
                        allocationCreateTyped.destroy();
                    }
                    if (scriptIntrinsicBlur != null) {
                        scriptIntrinsicBlur.destroy();
                    }
                    if (renderScript != null) {
                        renderScript.destroy();
                    }
                    return bitmap2;
                }
            } catch (Throwable th4) {
                th = th4;
                renderScript = renderScriptCreate;
                scriptIntrinsicBlur = null;
                allocationCreateTyped = null;
            }
        } catch (Exception e5) {
            e = e5;
            scriptIntrinsicBlur = null;
            renderScript = null;
            bitmap2 = null;
        } catch (Throwable th5) {
            th = th5;
            scriptIntrinsicBlur = null;
            renderScript = null;
            allocationCreateTyped = null;
        }
    }

    private Activity getAssociatedActivity() {
        Context context = getContext();
        Activity activity = null;
        while (activity == null && context != null) {
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        return activity;
    }

    private Bitmap getBlurBitmap() {
        try {
            View decorView = getAssociatedActivity().getWindow().getDecorView();
            decorView.setDrawingCacheEnabled(true);
            decorView.buildDrawingCache();
            return blur(getContext(), 20.0f, Bitmap.createBitmap(decorView.getDrawingCache()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void refreshBg() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap blurBitmap = getBlurBitmap();
            LogUtils.d("耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis));
            getWindow().setBackgroundDrawable(new BitmapDrawable(blurBitmap));
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = blurBitmap.getWidth();
            attributes.height = blurBitmap.getHeight();
            getWindow().setAttributes(attributes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isForward() {
        return this.isForward;
    }

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(View.inflate(getContext(), R.layout.control_dialog_view, null));
        this.controlDialogIv = (ImageView) findViewById(R.id.control_dialog_iv);
        this.controlDialogTitleTv = (TextView) findViewById(R.id.control_dialog_title_tv);
        this.controlDialogContentTv = (TextView) findViewById(R.id.control_dialog_content_tv);
        this.controlDialogSureBtn = (TextView) findViewById(R.id.control_dialog_sure_btn);
        this.controlDialogExitBtn = (TextView) findViewById(R.id.control_dialog_exit_btn);
        this.controlBottomDivider = findViewById(R.id.control_bottom_divider);
        this.controlWindowBg = (FrameLayout) findViewById(R.id.control_window_bg);
        this.controlDialogSureBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ControlDialog.this.dismiss();
                if (ControlDialog.this.controlCallBack != null) {
                    ControlDialog.this.controlCallBack.onSure();
                }
            }
        });
        this.controlDialogExitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ControlDialog.this.dismiss();
                if (ControlDialog.this.controlCallBack != null) {
                    ControlDialog.this.controlCallBack.onExit();
                }
            }
        });
        this.controlDialogIv.setImageResource(this.drawableRes);
        if (TextUtils.isEmpty(this.title)) {
            this.controlDialogTitleTv.setVisibility(8);
        } else {
            this.controlDialogTitleTv.setVisibility(0);
            this.controlDialogTitleTv.setText(this.title);
        }
        this.controlDialogContentTv.setText(this.content);
        if (this.isBlur) {
            refreshBg();
        }
        if (TextUtils.isEmpty(this.sureText) && TextUtils.isEmpty(this.exitText)) {
            this.controlDialogSureBtn.setText("我知道了");
            return;
        }
        if (TextUtils.isEmpty(this.sureText)) {
            this.controlDialogSureBtn.setVisibility(8);
            this.controlDialogExitBtn.setVisibility(0);
            this.controlDialogExitBtn.setTextColor(getContext().getResources().getColor(R.color.control_selector_blue));
            this.controlDialogExitBtn.setText(this.exitText);
            return;
        }
        if (TextUtils.isEmpty(this.exitText)) {
            this.controlDialogSureBtn.setText(this.sureText);
            return;
        }
        this.controlDialogExitBtn.setVisibility(0);
        this.controlBottomDivider.setVisibility(0);
        this.controlDialogSureBtn.setText(this.sureText);
        this.controlDialogExitBtn.setText(this.exitText);
    }

    public ControlDialog setCancelBtn(String str) {
        this.exitText = str;
        return this;
    }

    public ControlDialog setContent(String str) {
        this.content = str;
        return this;
    }

    public void setControlCallBack(ControlCallBack controlCallBack) {
        this.controlCallBack = controlCallBack;
    }

    public ControlDialog setForward(boolean z) {
        this.isForward = z;
        return this;
    }

    public ControlDialog setImageView(int i) {
        this.drawableRes = i;
        return this;
    }

    public ControlDialog setIsBlur(boolean z) {
        this.isBlur = z;
        return this;
    }

    public ControlDialog setSureBtn(String str) {
        this.sureText = str;
        return this;
    }

    public ControlDialog setTitle(String str) {
        this.title = str;
        return this;
    }

    @Override
    public void show() {
        if (!this.isBlur) {
            super.show();
            return;
        }
        Activity associatedActivity = getAssociatedActivity();
        if (associatedActivity == null) {
            super.show();
        } else {
            associatedActivity.getWindow().getDecorView().post(new Runnable() {
                @Override
                public void run() {
                    ControlDialog.super.show();
                }
            });
        }
    }
}
