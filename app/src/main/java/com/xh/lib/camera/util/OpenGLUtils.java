package com.xh.lib.camera.util;

import android.content.res.Resources;
import android.opengl.GLES20;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class OpenGLUtils {
    private static final String TAG = "OpenGLUtils";

    public static int createProgram(String str, String str2) {
        int iLoadShader = loadShader(35633, str);
        if (iLoadShader == 0) {
            Log.e("OpenGLUtils", "load vertex shader failed! ");
            return 0;
        }
        int iLoadShader2 = loadShader(35632, str2);
        if (iLoadShader2 == 0) {
            Log.e("OpenGLUtils", "load fragment shader failed! ");
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        if (iGlCreateProgram == 0) {
            Log.e("OpenGLUtils", "create program failed! ");
            return 0;
        }
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
        GLES20.glDeleteShader(iLoadShader);
        GLES20.glDeleteShader(iLoadShader2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateProgram;
        }
        Log.e("OpenGLUtils", "Error link program: ");
        Log.e("OpenGLUtils", GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glDeleteProgram(iGlCreateProgram);
        return 0;
    }

    public static int getExternalOESTextureID() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        return iArr[0];
    }

    public static String loadFromAssets(String str, Resources resources) throws IOException {
        String str2 = null;
        try {
            InputStream inputStreamOpen = resources.getAssets().open(str);
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            String str3 = new String(bArr, StandardCharsets.UTF_8);
            try {
                return str3.replace("\\r\\n", "\\n");
            } catch (IOException e) {
                e = e;
                str2 = str3;
                e.printStackTrace();
                return str2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    public static int loadShader(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        if (iGlCreateShader == 0) {
            Log.e("OpenGLUtils", "create shared failed! type: " + i);
            return 0;
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.e("OpenGLUtils", "Error compiling shader. type: " + i + ":");
        Log.e("OpenGLUtils", GLES20.glGetShaderInfoLog(iGlCreateShader));
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }
}
