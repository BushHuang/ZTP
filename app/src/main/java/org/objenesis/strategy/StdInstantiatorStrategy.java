package org.objenesis.strategy;

import java.io.Serializable;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.android.Android10Instantiator;
import org.objenesis.instantiator.android.Android17Instantiator;
import org.objenesis.instantiator.android.Android18Instantiator;
import org.objenesis.instantiator.basic.AccessibleInstantiator;
import org.objenesis.instantiator.basic.ObjectInputStreamInstantiator;
import org.objenesis.instantiator.gcj.GCJInstantiator;
import org.objenesis.instantiator.perc.PercInstantiator;
import org.objenesis.instantiator.sun.SunReflectionFactoryInstantiator;
import org.objenesis.instantiator.sun.UnsafeFactoryInstantiator;

public class StdInstantiatorStrategy extends BaseInstantiatorStrategy {
    @Override
    public <T> ObjectInstantiator<T> newInstantiatorOf(Class<T> cls) {
        return (PlatformDescription.isThisJVM("Java HotSpot") || PlatformDescription.isThisJVM("OpenJDK")) ? (PlatformDescription.isGoogleAppEngine() && PlatformDescription.SPECIFICATION_VERSION.equals("1.7")) ? Serializable.class.isAssignableFrom(cls) ? new ObjectInputStreamInstantiator(cls) : new AccessibleInstantiator(cls) : new SunReflectionFactoryInstantiator(cls) : PlatformDescription.isThisJVM("Dalvik") ? PlatformDescription.isAndroidOpenJDK() ? new UnsafeFactoryInstantiator(cls) : PlatformDescription.ANDROID_VERSION <= 10 ? new Android10Instantiator(cls) : PlatformDescription.ANDROID_VERSION <= 17 ? new Android17Instantiator(cls) : new Android18Instantiator(cls) : PlatformDescription.isThisJVM("BEA") ? new SunReflectionFactoryInstantiator(cls) : PlatformDescription.isThisJVM("GNU libgcj") ? new GCJInstantiator(cls) : PlatformDescription.isThisJVM("PERC") ? new PercInstantiator(cls) : new UnsafeFactoryInstantiator(cls);
    }
}
