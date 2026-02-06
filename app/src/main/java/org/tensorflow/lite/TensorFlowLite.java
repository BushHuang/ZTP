package org.tensorflow.lite;

public final class TensorFlowLite {
    private static final String FALLBACK_LIBNAME = "tensorflowlite_flex_jni";
    private static final String PRIMARY_LIBNAME = "tensorflowlite_jni";

    static {
        init();
    }

    private TensorFlowLite() {
    }

    static boolean init() {
        try {
            System.loadLibrary("tensorflowlite_jni");
            return true;
        } catch (UnsatisfiedLinkError e) {
            try {
                System.loadLibrary("tensorflowlite_flex_jni");
                return true;
            } catch (UnsatisfiedLinkError unused) {
                System.err.println("TensorFlowLite: failed to load native library: " + e.getMessage());
                return false;
            }
        }
    }

    static native void initTensorFlow();

    public static native String version();
}
