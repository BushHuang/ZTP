package com.xh.lib.camera.camera;

import android.opengl.GLES20;
import com.xh.lib.camera.util.OpenGLUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public class CameraDrawer {
    private final FloatBuffer mBackTextureBuffer;
    private final ByteBuffer mDrawListBuffer;
    private final FloatBuffer mFrontTextureBuffer;
    private final int mPositionHandle;
    private final int mProgram;
    private final int mTextureHandle;
    private final FloatBuffer mVertexBuffer;
    private static final float[] VERTEXES = {-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f};
    private static final float[] TEXTURE_BACK = {0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f};
    private static final float[] TEXTURE_FRONT = {1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    private static final byte[] VERTEX_ORDER = {0, 1, 2, 3};
    private final String VERTEX_SHADER = "attribute vec4 vPosition;attribute vec2 inputTextureCoordinate;varying vec2 textureCoordinate;void main(){gl_Position = vPosition;textureCoordinate = inputTextureCoordinate;}";
    private final String FRAGMENT_SHADER = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;varying vec2 textureCoordinate;\nuniform samplerExternalOES s_texture;\nvoid main() {  gl_FragColor = texture2D( s_texture, textureCoordinate );\n}";
    private final int VERTEX_SIZE = 2;
    private final int VERTEX_STRIDE = 8;

    public CameraDrawer() {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(VERTEXES.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mVertexBuffer = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(VERTEXES).position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(TEXTURE_BACK.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mBackTextureBuffer = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(TEXTURE_BACK).position(0);
        FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(TEXTURE_FRONT.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mFrontTextureBuffer = floatBufferAsFloatBuffer3;
        floatBufferAsFloatBuffer3.put(TEXTURE_FRONT).position(0);
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(VERTEX_ORDER.length).order(ByteOrder.nativeOrder());
        this.mDrawListBuffer = byteBufferOrder;
        byteBufferOrder.put(VERTEX_ORDER).position(0);
        int iCreateProgram = OpenGLUtils.createProgram("attribute vec4 vPosition;attribute vec2 inputTextureCoordinate;varying vec2 textureCoordinate;void main(){gl_Position = vPosition;textureCoordinate = inputTextureCoordinate;}", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;varying vec2 textureCoordinate;\nuniform samplerExternalOES s_texture;\nvoid main() {  gl_FragColor = texture2D( s_texture, textureCoordinate );\n}");
        this.mProgram = iCreateProgram;
        this.mPositionHandle = GLES20.glGetAttribLocation(iCreateProgram, "vPosition");
        this.mTextureHandle = GLES20.glGetAttribLocation(this.mProgram, "inputTextureCoordinate");
    }

    public void draw(int i, boolean z) {
        GLES20.glUseProgram(this.mProgram);
        GLES20.glEnable(2884);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glEnableVertexAttribArray(this.mPositionHandle);
        GLES20.glVertexAttribPointer(this.mPositionHandle, 2, 5126, false, 8, (Buffer) this.mVertexBuffer);
        GLES20.glEnableVertexAttribArray(this.mTextureHandle);
        if (z) {
            GLES20.glVertexAttribPointer(this.mTextureHandle, 2, 5126, false, 8, (Buffer) this.mFrontTextureBuffer);
        } else {
            GLES20.glVertexAttribPointer(this.mTextureHandle, 2, 5126, false, 8, (Buffer) this.mBackTextureBuffer);
        }
        GLES20.glDrawElements(6, VERTEX_ORDER.length, 5121, this.mDrawListBuffer);
        GLES20.glDisableVertexAttribArray(this.mPositionHandle);
        GLES20.glDisableVertexAttribArray(this.mTextureHandle);
    }
}
