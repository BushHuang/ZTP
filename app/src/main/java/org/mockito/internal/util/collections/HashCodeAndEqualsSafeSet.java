package org.mockito.internal.util.collections;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.mockito.internal.util.Checks;

public class HashCodeAndEqualsSafeSet implements Set<Object> {
    static final boolean $assertionsDisabled = false;
    private final HashSet<HashCodeAndEqualsMockWrapper> backingHashSet = new HashSet<>();

    private HashSet<HashCodeAndEqualsMockWrapper> asWrappedMocks(Collection<?> collection) {
        Checks.checkNotNull(collection, "Passed collection should notify() be null");
        HashSet<HashCodeAndEqualsMockWrapper> hashSet = new HashSet<>();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            hashSet.add(HashCodeAndEqualsMockWrapper.of(it.next()));
        }
        return hashSet;
    }

    public static HashCodeAndEqualsSafeSet of(Iterable<Object> iterable) {
        HashCodeAndEqualsSafeSet hashCodeAndEqualsSafeSet = new HashCodeAndEqualsSafeSet();
        if (iterable != null) {
            Iterator<Object> it = iterable.iterator();
            while (it.hasNext()) {
                hashCodeAndEqualsSafeSet.add(it.next());
            }
        }
        return hashCodeAndEqualsSafeSet;
    }

    public static HashCodeAndEqualsSafeSet of(Object... objArr) {
        return of((Iterable<Object>) Arrays.asList(objArr));
    }

    private <T> T[] unwrapTo(T[] tArr) {
        Iterator<Object> it = iterator();
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            if (it.hasNext()) {
                tArr[i] = it.next();
            }
        }
        return tArr;
    }

    @Override
    public boolean add(Object obj) {
        return this.backingHashSet.add(HashCodeAndEqualsMockWrapper.of(obj));
    }

    @Override
    public boolean addAll(Collection<?> collection) {
        return this.backingHashSet.addAll(asWrappedMocks(collection));
    }

    @Override
    public void clear() {
        this.backingHashSet.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }

    @Override
    public boolean contains(Object obj) {
        return this.backingHashSet.contains(HashCodeAndEqualsMockWrapper.of(obj));
    }

    @Override
    public boolean containsAll(Collection<?> collection) {
        return this.backingHashSet.containsAll(asWrappedMocks(collection));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof HashCodeAndEqualsSafeSet) {
            return this.backingHashSet.equals(((HashCodeAndEqualsSafeSet) obj).backingHashSet);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.backingHashSet.hashCode();
    }

    @Override
    public boolean isEmpty() {
        return this.backingHashSet.isEmpty();
    }

    @Override
    public Iterator<Object> iterator() {
        return new Iterator<Object>() {
            private final Iterator<HashCodeAndEqualsMockWrapper> iterator;

            {
                this.iterator = HashCodeAndEqualsSafeSet.this.backingHashSet.iterator();
            }

            @Override
            public boolean hasNext() {
                return this.iterator.hasNext();
            }

            @Override
            public Object next() {
                return this.iterator.next().get();
            }

            @Override
            public void remove() {
                this.iterator.remove();
            }
        };
    }

    @Override
    public boolean remove(Object obj) {
        return this.backingHashSet.remove(HashCodeAndEqualsMockWrapper.of(obj));
    }

    @Override
    public boolean removeAll(Collection<?> collection) {
        return this.backingHashSet.removeAll(asWrappedMocks(collection));
    }

    @Override
    public boolean retainAll(Collection<?> collection) {
        return this.backingHashSet.retainAll(asWrappedMocks(collection));
    }

    @Override
    public int size() {
        return this.backingHashSet.size();
    }

    @Override
    public Object[] toArray() {
        return unwrapTo(new Object[size()]);
    }

    @Override
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < size()) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size()));
        }
        return (T[]) unwrapTo(tArr);
    }

    public String toString() {
        return this.backingHashSet.toString();
    }
}
