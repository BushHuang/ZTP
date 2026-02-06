package com.xuehai.launcher.data.util;

import android.text.TextUtils;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Deprecated
public class RxUtil {
    private static final Map<String, List<WeakReference<Disposable>>> DISPOSABLE_MAP = new HashMap();

    public static void addDisposable(String str, Disposable disposable) {
        synchronized (DISPOSABLE_MAP) {
            if (!TextUtils.isEmpty(str) && disposable != null) {
                List<WeakReference<Disposable>> arrayList = DISPOSABLE_MAP.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(new WeakReference<>(disposable));
                DISPOSABLE_MAP.put(str, arrayList);
            }
        }
    }

    public static void disposeAll(String str) {
        synchronized (DISPOSABLE_MAP) {
            if (DISPOSABLE_MAP.containsKey(str)) {
                List<WeakReference<Disposable>> list = DISPOSABLE_MAP.get(str);
                if (list != null) {
                    Iterator<WeakReference<Disposable>> it = list.iterator();
                    while (it.hasNext()) {
                        Disposable disposable = it.next().get();
                        if (disposable != null && !disposable.isDisposed()) {
                            disposable.dispose();
                        }
                    }
                }
                DISPOSABLE_MAP.remove(str);
            }
        }
    }

    public static void removeDisposable(String str, Disposable disposable) {
        synchronized (DISPOSABLE_MAP) {
            if (!TextUtils.isEmpty(str) && DISPOSABLE_MAP.containsKey(str)) {
                List<WeakReference<Disposable>> list = DISPOSABLE_MAP.get(str);
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (WeakReference<Disposable> weakReference : list) {
                        Disposable disposable2 = weakReference.get();
                        if (disposable2 != null && !disposable2.isDisposed() && disposable2 != disposable) {
                            arrayList.add(weakReference);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        DISPOSABLE_MAP.put(str, arrayList);
                        return;
                    }
                }
                DISPOSABLE_MAP.remove(str);
            }
        }
    }
}
