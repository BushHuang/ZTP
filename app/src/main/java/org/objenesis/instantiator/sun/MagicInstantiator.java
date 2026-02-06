package org.objenesis.instantiator.sun;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;
import org.objenesis.instantiator.util.ClassDefinitionUtils;

@Instantiator(Typology.STANDARD)
public class MagicInstantiator<T> implements ObjectInstantiator<T> {
    private static final byte[] CONSTRUCTOR_CODE;
    private static final int CONSTRUCTOR_CODE_ATTRIBUTE_LENGTH;
    private static final String CONSTRUCTOR_DESC = "()V";
    private static final String CONSTRUCTOR_NAME = "<init>";
    private static final int INDEX_CLASS_INTERFACE = 9;
    private static final int INDEX_CLASS_OBJECT = 14;
    private static final int INDEX_CLASS_SUPERCLASS = 2;
    private static final int INDEX_CLASS_THIS = 1;
    private static final int INDEX_CLASS_TYPE = 17;
    private static final int INDEX_METHODREF_OBJECT_CONSTRUCTOR = 13;
    private static final int INDEX_NAMEANDTYPE_DEFAULT_CONSTRUCTOR = 16;
    private static final int INDEX_UTF8_CODE_ATTRIBUTE = 5;
    private static final int INDEX_UTF8_CONSTRUCTOR_DESC = 4;
    private static final int INDEX_UTF8_CONSTRUCTOR_NAME = 3;
    private static final int INDEX_UTF8_INSTANTIATOR_CLASS = 7;
    private static final int INDEX_UTF8_INTERFACE = 10;
    private static final int INDEX_UTF8_NEWINSTANCE_DESC = 12;
    private static final int INDEX_UTF8_NEWINSTANCE_NAME = 11;
    private static final int INDEX_UTF8_OBJECT = 15;
    private static final int INDEX_UTF8_SUPERCLASS = 8;
    private static final int INDEX_UTF8_TYPE = 18;
    private static final byte[] NEWINSTANCE_CODE;
    private static final int NEWINSTANCE_CODE_ATTRIBUTE_LENGTH;
    private ObjectInstantiator<T> instantiator;
    private static final String MAGIC_ACCESSOR = getMagicClass();
    private static int CONSTANT_POOL_COUNT = 19;

    static {
        byte[] bArr = {42, -73, 0, 13, -79};
        CONSTRUCTOR_CODE = bArr;
        CONSTRUCTOR_CODE_ATTRIBUTE_LENGTH = bArr.length + 12;
        byte[] bArr2 = {-69, 0, 17, 89, -73, 0, 13, -80};
        NEWINSTANCE_CODE = bArr2;
        NEWINSTANCE_CODE_ATTRIBUTE_LENGTH = bArr2.length + 12;
    }

    public MagicInstantiator(Class<T> cls) {
        this.instantiator = newInstantiatorOf(cls);
    }

    private static String getMagicClass() throws ClassNotFoundException {
        try {
            Class.forName("sun.reflect.MagicAccessorImpl", false, MagicInstantiator.class.getClassLoader());
            return "sun/reflect/MagicAccessorImpl";
        } catch (ClassNotFoundException unused) {
            return "jdk/internal/reflect/MagicAccessorImpl";
        }
    }

    private <T> ObjectInstantiator<T> newInstantiatorOf(Class<T> cls) throws Throwable {
        String str = getClass().getName() + "$$$" + cls.getSimpleName();
        Class existingClass = ClassDefinitionUtils.getExistingClass(getClass().getClassLoader(), str);
        if (existingClass == null) {
            try {
                existingClass = ClassDefinitionUtils.defineClass(str, writeExtendingClass(cls, str), getClass().getClassLoader());
            } catch (Exception e) {
                throw new ObjenesisException(e);
            }
        }
        try {
            return (ObjectInstantiator) existingClass.newInstance();
        } catch (IllegalAccessException e2) {
            throw new ObjenesisException(e2);
        } catch (InstantiationException e3) {
            throw new ObjenesisException(e3);
        }
    }

    private byte[] writeExtendingClass(Class<?> cls, String str) throws Throwable {
        String strClassNameToInternalClassName = ClassDefinitionUtils.classNameToInternalClassName(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1000);
        DataOutputStream dataOutputStream = null;
        try {
            try {
                DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream2.write(ClassDefinitionUtils.MAGIC);
                    dataOutputStream2.write(ClassDefinitionUtils.VERSION);
                    dataOutputStream2.writeShort(CONSTANT_POOL_COUNT);
                    dataOutputStream2.writeByte(7);
                    dataOutputStream2.writeShort(7);
                    dataOutputStream2.writeByte(7);
                    dataOutputStream2.writeShort(8);
                    dataOutputStream2.writeByte(1);
                    dataOutputStream2.writeUTF("<init>");
                    dataOutputStream2.writeByte(1);
                    dataOutputStream2.writeUTF("()V");
                    dataOutputStream2.writeByte(1);
                    dataOutputStream2.writeUTF("Code");
                    dataOutputStream2.writeByte(1);
                    dataOutputStream2.writeUTF("L" + strClassNameToInternalClassName + ";");
                    dataOutputStream2.writeByte(1);
                    dataOutputStream2.writeUTF(strClassNameToInternalClassName);
                    dataOutputStream2.writeByte(1);
                    dataOutputStream2.writeUTF(MAGIC_ACCESSOR);
                    dataOutputStream2.writeByte(7);
                    dataOutputStream2.writeShort(10);
                    dataOutputStream2.writeByte(1);
                    dataOutputStream2.writeUTF(ObjectInstantiator.class.getName().replace('.', '/'));
                    dataOutputStream2.writeByte(1);
                    dataOutputStream2.writeUTF("newInstance");
                    dataOutputStream2.writeByte(1);
                    dataOutputStream2.writeUTF("()Ljava/lang/Object;");
                    dataOutputStream2.writeByte(10);
                    dataOutputStream2.writeShort(14);
                    dataOutputStream2.writeShort(16);
                    dataOutputStream2.writeByte(7);
                    dataOutputStream2.writeShort(15);
                    dataOutputStream2.writeByte(1);
                    dataOutputStream2.writeUTF("java/lang/Object");
                    dataOutputStream2.writeByte(12);
                    dataOutputStream2.writeShort(3);
                    dataOutputStream2.writeShort(4);
                    dataOutputStream2.writeByte(7);
                    dataOutputStream2.writeShort(18);
                    dataOutputStream2.writeByte(1);
                    dataOutputStream2.writeUTF(ClassDefinitionUtils.classNameToInternalClassName(cls.getName()));
                    dataOutputStream2.writeShort(49);
                    dataOutputStream2.writeShort(1);
                    dataOutputStream2.writeShort(2);
                    dataOutputStream2.writeShort(1);
                    dataOutputStream2.writeShort(9);
                    dataOutputStream2.writeShort(0);
                    dataOutputStream2.writeShort(2);
                    dataOutputStream2.writeShort(1);
                    dataOutputStream2.writeShort(3);
                    dataOutputStream2.writeShort(4);
                    dataOutputStream2.writeShort(1);
                    dataOutputStream2.writeShort(5);
                    dataOutputStream2.writeInt(CONSTRUCTOR_CODE_ATTRIBUTE_LENGTH);
                    dataOutputStream2.writeShort(0);
                    dataOutputStream2.writeShort(1);
                    dataOutputStream2.writeInt(CONSTRUCTOR_CODE.length);
                    dataOutputStream2.write(CONSTRUCTOR_CODE);
                    dataOutputStream2.writeShort(0);
                    dataOutputStream2.writeShort(0);
                    dataOutputStream2.writeShort(1);
                    dataOutputStream2.writeShort(11);
                    dataOutputStream2.writeShort(12);
                    dataOutputStream2.writeShort(1);
                    dataOutputStream2.writeShort(5);
                    dataOutputStream2.writeInt(NEWINSTANCE_CODE_ATTRIBUTE_LENGTH);
                    dataOutputStream2.writeShort(2);
                    dataOutputStream2.writeShort(1);
                    dataOutputStream2.writeInt(NEWINSTANCE_CODE.length);
                    dataOutputStream2.write(NEWINSTANCE_CODE);
                    dataOutputStream2.writeShort(0);
                    dataOutputStream2.writeShort(0);
                    dataOutputStream2.writeShort(0);
                    try {
                        dataOutputStream2.close();
                        return byteArrayOutputStream.toByteArray();
                    } catch (IOException e) {
                        throw new ObjenesisException(e);
                    }
                } catch (IOException e2) {
                    e = e2;
                    throw new ObjenesisException(e);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException e3) {
                            throw new ObjenesisException(e3);
                        }
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public ObjectInstantiator<T> getInstantiator() {
        return this.instantiator;
    }

    @Override
    public T newInstance() {
        return this.instantiator.newInstance();
    }
}
