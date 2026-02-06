package com.xuehai.launcher.data.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004J\u001a\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/data/util/BitmapUtil;", "", "()V", "blur", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "radius", "", "bitmapOriginal", "buildBitmapOptions", "Landroid/graphics/BitmapFactory$Options;", "width", "", "height", "getViewBitmap", "view", "Landroid/view/View;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BitmapUtil {
    public static final BitmapUtil INSTANCE = new BitmapUtil();

    private BitmapUtil() {
    }

    public static BitmapFactory.Options buildBitmapOptions$default(BitmapUtil bitmapUtil, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        return bitmapUtil.buildBitmapOptions(i, i2);
    }

    public final Bitmap blur(Context context, float radius, Bitmap bitmapOriginal) throws Throwable {
        ScriptIntrinsicBlur scriptIntrinsicBlur;
        RenderScript renderScript;
        Allocation allocationCreateTyped;
        Bitmap bitmap;
        RenderScript renderScriptCreate;
        Intrinsics.checkNotNullParameter(context, "context");
        Allocation allocation = null;
        scriptIntrinsicBlurCreate = null;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = null;
        allocation = null;
        allocation = null;
        allocation = null;
        if (bitmapOriginal == null || Build.VERSION.SDK_INT < 17) {
            return null;
        }
        try {
            renderScriptCreate = RenderScript.create(context);
        } catch (Exception e) {
            e = e;
            scriptIntrinsicBlur = null;
            renderScript = null;
            bitmap = null;
        } catch (Throwable th) {
            th = th;
            scriptIntrinsicBlur = null;
            renderScript = null;
            allocationCreateTyped = null;
        }
        try {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapOriginal);
                try {
                    Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                    try {
                        allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
                    } catch (Exception e2) {
                        e = e2;
                        allocationCreateTyped = null;
                        allocation = allocationCreateFromBitmap;
                        bitmap = bitmapCreateBitmap;
                        renderScript = renderScriptCreate;
                        scriptIntrinsicBlur = allocationCreateTyped;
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
                            return bitmap;
                        } catch (Throwable th2) {
                            th = th2;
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
                    } catch (Throwable th3) {
                        th = th3;
                        renderScript = renderScriptCreate;
                        scriptIntrinsicBlur = null;
                        allocationCreateTyped = null;
                    }
                    try {
                        scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                        scriptIntrinsicBlurCreate.setRadius(radius);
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
                    } catch (Exception e3) {
                        e = e3;
                        renderScript = renderScriptCreate;
                        scriptIntrinsicBlur = scriptIntrinsicBlurCreate;
                        allocation = allocationCreateFromBitmap;
                        bitmap = bitmapCreateBitmap;
                        e.printStackTrace();
                        if (allocation != null) {
                        }
                        if (allocationCreateTyped != null) {
                        }
                        if (scriptIntrinsicBlur != null) {
                        }
                        if (renderScript != null) {
                        }
                        return bitmap;
                    } catch (Throwable th4) {
                        th = th4;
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
                } catch (Exception e4) {
                    e = e4;
                    bitmap = bitmapCreateBitmap;
                    allocationCreateTyped = null;
                }
            } catch (Throwable th5) {
                th = th5;
                renderScript = renderScriptCreate;
                scriptIntrinsicBlur = null;
                allocationCreateTyped = null;
            }
        } catch (Exception e5) {
            e = e5;
            renderScript = renderScriptCreate;
            scriptIntrinsicBlur = null;
            bitmap = null;
            allocationCreateTyped = bitmap;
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
            return bitmap;
        }
    }

    public final BitmapFactory.Options buildBitmapOptions(int width, int height) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        if (width > 0 && height > 0) {
            if (options.outWidth == 0 || options.outHeight == 0) {
                options.outWidth = width;
                options.outHeight = height;
            } else {
                options.inSampleSize = options.outWidth >= options.outHeight ? options.outWidth / width : options.outHeight / height;
            }
        }
        return options;
    }

    public final Bitmap getViewBitmap(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }
}
