package com.xuehai.launcher.router;

import defpackage.C$r8$backportedMethods$utility$Boolean$1$hashCode;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0007J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/router/ModelMeta;", "", "interfaceName", "", "(Ljava/lang/String;)V", "defaultImpl", "Lcom/xuehai/launcher/router/ModelMeta$ModelImpl;", "getDefaultImpl", "()Lcom/xuehai/launcher/router/ModelMeta$ModelImpl;", "setDefaultImpl", "(Lcom/xuehai/launcher/router/ModelMeta$ModelImpl;)V", "implList", "", "getImplList", "()Ljava/util/Map;", "setImplList", "(Ljava/util/Map;)V", "getInterfaceName", "()Ljava/lang/String;", "getInterfaceImpl", "key", "put", "", "modelImpl", "ModelImpl", "router_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ModelMeta {
    private ModelImpl defaultImpl;
    private Map<String, ModelImpl> implList;
    private final String interfaceName;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/router/ModelMeta$ModelImpl;", "", "interfaceImplName", "", "key", "isDefault", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getInterfaceImplName", "()Ljava/lang/String;", "()Z", "getKey", "equals", "other", "hashCode", "", "toString", "router_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ModelImpl {
        private final String interfaceImplName;
        private final boolean isDefault;
        private final String key;

        public ModelImpl(String str, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "interfaceImplName");
            Intrinsics.checkNotNullParameter(str2, "key");
            this.interfaceImplName = str;
            this.key = str2;
            this.isDefault = z;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.router.ModelMeta.ModelImpl");
            }
            ModelImpl modelImpl = (ModelImpl) other;
            return Intrinsics.areEqual(this.interfaceImplName, modelImpl.interfaceImplName) && Intrinsics.areEqual(this.key, modelImpl.key) && this.isDefault == modelImpl.isDefault;
        }

        public final String getInterfaceImplName() {
            return this.interfaceImplName;
        }

        public final String getKey() {
            return this.key;
        }

        public int hashCode() {
            return (((this.interfaceImplName.hashCode() * 31) + this.key.hashCode()) * 31) + C$r8$backportedMethods$utility$Boolean$1$hashCode.hashCode(this.isDefault);
        }

        public final boolean getIsDefault() {
            return this.isDefault;
        }

        public String toString() {
            return "ModelImpl(interfaceImplName='" + this.interfaceImplName + "', key='" + this.key + "', isDefault=" + this.isDefault + ')';
        }
    }

    public ModelMeta(String str) {
        Intrinsics.checkNotNullParameter(str, "interfaceName");
        this.interfaceName = str;
        this.implList = new HashMap();
    }

    public static String getInterfaceImpl$default(ModelMeta modelMeta, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return modelMeta.getInterfaceImpl(str);
    }

    public final ModelImpl getDefaultImpl() {
        return this.defaultImpl;
    }

    public final Map<String, ModelImpl> getImplList() {
        return this.implList;
    }

    public final String getInterfaceImpl() {
        return getInterfaceImpl$default(this, null, 1, null);
    }

    public final String getInterfaceImpl(String key) {
        if (key == null) {
            ModelImpl modelImpl = this.defaultImpl;
            if (modelImpl != null) {
                return modelImpl.getInterfaceImplName();
            }
            return null;
        }
        ModelImpl modelImpl2 = this.implList.get(key);
        if (modelImpl2 != null) {
            return modelImpl2.getInterfaceImplName();
        }
        return null;
    }

    public final String getInterfaceName() {
        return this.interfaceName;
    }

    public final void put(ModelImpl modelImpl) {
        Intrinsics.checkNotNullParameter(modelImpl, "modelImpl");
        this.implList.put(modelImpl.getKey(), modelImpl);
        if (modelImpl.getIsDefault()) {
            this.defaultImpl = modelImpl;
        }
    }

    public final void setDefaultImpl(ModelImpl modelImpl) {
        this.defaultImpl = modelImpl;
    }

    public final void setImplList(Map<String, ModelImpl> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.implList = map;
    }
}
