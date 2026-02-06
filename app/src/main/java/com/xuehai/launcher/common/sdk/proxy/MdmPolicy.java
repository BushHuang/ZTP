package com.xuehai.launcher.common.sdk.proxy;

import com.xuehai.launcher.common.sdk.MdmHolder;
import com.xuehai.system.mdm.MdmAidlInterface;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

class MdmPolicy implements InvocationHandler {

    static class NoBinderException extends RuntimeException {
        NoBinderException() {
        }
    }

    MdmPolicy() {
    }

    @Override
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        MdmAidlInterface mdmService = MdmHolder.INSTANCE.getMdmService();
        if (mdmService != null) {
            return method.invoke(mdmService, objArr);
        }
        MdmHolder.registerMdm();
        throw new NoBinderException();
    }
}
