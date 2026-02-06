package org.objenesis.strategy;

import java.io.NotSerializableException;
import java.io.Serializable;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.android.AndroidSerializationInstantiator;
import org.objenesis.instantiator.basic.ObjectInputStreamInstantiator;
import org.objenesis.instantiator.basic.ObjectStreamClassInstantiator;
import org.objenesis.instantiator.gcj.GCJSerializationInstantiator;
import org.objenesis.instantiator.perc.PercSerializationInstantiator;
import org.objenesis.instantiator.sun.SunReflectionFactorySerializationInstantiator;

public class SerializingInstantiatorStrategy extends BaseInstantiatorStrategy {
    @Override
    public <T> ObjectInstantiator<T> newInstantiatorOf(Class<T> cls) {
        if (Serializable.class.isAssignableFrom(cls)) {
            return (PlatformDescription.JVM_NAME.startsWith("Java HotSpot") || PlatformDescription.isThisJVM("OpenJDK")) ? (PlatformDescription.isGoogleAppEngine() && PlatformDescription.SPECIFICATION_VERSION.equals("1.7")) ? new ObjectInputStreamInstantiator(cls) : new SunReflectionFactorySerializationInstantiator(cls) : PlatformDescription.JVM_NAME.startsWith("Dalvik") ? PlatformDescription.isAndroidOpenJDK() ? new ObjectStreamClassInstantiator(cls) : new AndroidSerializationInstantiator(cls) : PlatformDescription.JVM_NAME.startsWith("GNU libgcj") ? new GCJSerializationInstantiator(cls) : PlatformDescription.JVM_NAME.startsWith("PERC") ? new PercSerializationInstantiator(cls) : new SunReflectionFactorySerializationInstantiator(cls);
        }
        throw new ObjenesisException(new NotSerializableException(cls + " not serializable"));
    }
}
