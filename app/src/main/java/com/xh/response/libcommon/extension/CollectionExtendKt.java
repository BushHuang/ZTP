package com.xh.response.libcommon.extension;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u001f\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0010%\n\u0002\u0010#\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0004\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"isListEmpty", "", "", "", "", "", "", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class CollectionExtendKt {
    public static final boolean isListEmpty(Collection<? extends Object> collection) {
        return collection == null || collection.isEmpty();
    }

    public static final boolean isListEmpty(List<? extends Object> list) {
        List<? extends Object> list2 = list;
        return list2 == null || list2.isEmpty();
    }

    public static final boolean isListEmpty(Map<Object, Object> map) {
        return map == null || map.isEmpty();
    }

    public static final boolean isListEmpty(Set<? extends Object> set) {
        Set<? extends Object> set2 = set;
        return set2 == null || set2.isEmpty();
    }
}
