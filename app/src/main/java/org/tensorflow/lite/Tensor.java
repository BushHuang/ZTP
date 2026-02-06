package org.tensorflow.lite;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

public final class Tensor {
    private final DataType dtype;
    private long nativeHandle;
    private int[] shapeCopy;

    static {
        TensorFlowLite.init();
    }

    private Tensor(long j) {
        this.nativeHandle = j;
        this.dtype = DataType.fromC(dtype(j));
        this.shapeCopy = shape(j);
    }

    private ByteBuffer buffer() {
        return buffer(this.nativeHandle).order(ByteOrder.nativeOrder());
    }

    private static native ByteBuffer buffer(long j);

    static int computeNumDimensions(Object obj) {
        if (obj == null || !obj.getClass().isArray()) {
            return 0;
        }
        if (Array.getLength(obj) != 0) {
            return computeNumDimensions(Array.get(obj, 0)) + 1;
        }
        throw new IllegalArgumentException("Array lengths cannot be 0.");
    }

    static int computeNumElements(int[] iArr) {
        int i = 1;
        for (int i2 : iArr) {
            i *= i2;
        }
        return i;
    }

    static int[] computeShapeOf(Object obj) {
        int[] iArr = new int[computeNumDimensions(obj)];
        fillShape(obj, 0, iArr);
        return iArr;
    }

    private static native long create(long j, int i);

    static DataType dataTypeOf(Object obj) {
        if (obj != null) {
            Class<?> componentType = obj.getClass();
            while (componentType.isArray()) {
                componentType = componentType.getComponentType();
            }
            if (Float.TYPE.equals(componentType)) {
                return DataType.FLOAT32;
            }
            if (Integer.TYPE.equals(componentType)) {
                return DataType.INT32;
            }
            if (Byte.TYPE.equals(componentType)) {
                return DataType.UINT8;
            }
            if (Long.TYPE.equals(componentType)) {
                return DataType.INT64;
            }
            if (String.class.equals(componentType)) {
                return DataType.STRING;
            }
        }
        throw new IllegalArgumentException("DataType error: cannot resolve DataType of " + obj.getClass().getName());
    }

    private static native void delete(long j);

    private static native int dtype(long j);

    static void fillShape(Object obj, int i, int[] iArr) {
        if (iArr == null || i == iArr.length) {
            return;
        }
        int length = Array.getLength(obj);
        if (iArr[i] == 0) {
            iArr[i] = length;
        } else if (iArr[i] != length) {
            throw new IllegalArgumentException(String.format("Mismatched lengths (%d and %d) in dimension %d", Integer.valueOf(iArr[i]), Integer.valueOf(length), Integer.valueOf(i)));
        }
        for (int i2 = 0; i2 < length; i2++) {
            fillShape(Array.get(obj, i2), i + 1, iArr);
        }
    }

    static Tensor fromIndex(long j, int i) {
        return new Tensor(create(j, i));
    }

    private static boolean isByteBuffer(Object obj) {
        return obj instanceof ByteBuffer;
    }

    private static native int numBytes(long j);

    private static native void readMultiDimensionalArray(long j, Object obj);

    private static native int[] shape(long j);

    private void throwExceptionIfTypeIsIncompatible(Object obj) {
        if (isByteBuffer(obj)) {
            ByteBuffer byteBuffer = (ByteBuffer) obj;
            if (byteBuffer.capacity() != numBytes()) {
                throw new IllegalArgumentException(String.format("Cannot convert between a TensorFlowLite buffer with %d bytes and a ByteBuffer with %d bytes.", Integer.valueOf(numBytes()), Integer.valueOf(byteBuffer.capacity())));
            }
        } else {
            DataType dataTypeDataTypeOf = dataTypeOf(obj);
            if (dataTypeDataTypeOf != this.dtype) {
                throw new IllegalArgumentException(String.format("Cannot convert between a TensorFlowLite tensor with type %s and a Java object of type %s (which is compatible with the TensorFlowLite type %s).", this.dtype, obj.getClass().getName(), dataTypeDataTypeOf));
            }
            int[] iArrComputeShapeOf = computeShapeOf(obj);
            if (!Arrays.equals(iArrComputeShapeOf, this.shapeCopy)) {
                throw new IllegalArgumentException(String.format("Cannot copy between a TensorFlowLite tensor with shape %s and a Java object with shape %s.", Arrays.toString(this.shapeCopy), Arrays.toString(iArrComputeShapeOf)));
            }
        }
    }

    private static native void writeDirectBuffer(long j, ByteBuffer byteBuffer);

    private static native void writeMultiDimensionalArray(long j, Object obj);

    void close() {
        delete(this.nativeHandle);
        this.nativeHandle = 0L;
    }

    Object copyTo(Object obj) {
        throwExceptionIfTypeIsIncompatible(obj);
        if (obj instanceof ByteBuffer) {
            ((ByteBuffer) obj).put(buffer());
            return obj;
        }
        readMultiDimensionalArray(this.nativeHandle, obj);
        return obj;
    }

    public DataType dataType() {
        return this.dtype;
    }

    int[] getInputShapeIfDifferent(Object obj) {
        if (isByteBuffer(obj)) {
            return null;
        }
        int[] iArrComputeShapeOf = computeShapeOf(obj);
        if (Arrays.equals(this.shapeCopy, iArrComputeShapeOf)) {
            return null;
        }
        return iArrComputeShapeOf;
    }

    public int numBytes() {
        return numBytes(this.nativeHandle);
    }

    public int numDimensions() {
        return this.shapeCopy.length;
    }

    public int numElements() {
        return computeNumElements(this.shapeCopy);
    }

    void refreshShape() {
        this.shapeCopy = shape(this.nativeHandle);
    }

    void setTo(Object obj) {
        throwExceptionIfTypeIsIncompatible(obj);
        if (!isByteBuffer(obj)) {
            writeMultiDimensionalArray(this.nativeHandle, obj);
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (byteBuffer.isDirect() && byteBuffer.order() == ByteOrder.nativeOrder()) {
            writeDirectBuffer(this.nativeHandle, byteBuffer);
        } else {
            buffer().put(byteBuffer);
        }
    }

    public int[] shape() {
        return this.shapeCopy;
    }
}
