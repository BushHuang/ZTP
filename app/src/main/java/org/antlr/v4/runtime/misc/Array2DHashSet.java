package org.antlr.v4.runtime.misc;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

public class Array2DHashSet<T> implements Set<T> {
    static final boolean $assertionsDisabled = false;
    public static final int INITAL_BUCKET_CAPACITY = 8;
    public static final int INITAL_CAPACITY = 16;
    public static final double LOAD_FACTOR = 0.75d;
    protected T[][] buckets;
    protected final AbstractEqualityComparator<? super T> comparator;
    protected int currentPrime;
    protected int initialBucketCapacity;
    protected int n;
    protected int threshold;

    protected class SetIterator implements Iterator<T> {
        final T[] data;
        int nextIndex = 0;
        boolean removed = true;

        public SetIterator(T[] tArr) {
            this.data = tArr;
        }

        @Override
        public boolean hasNext() {
            return this.nextIndex < this.data.length;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.removed = false;
            T[] tArr = this.data;
            int i = this.nextIndex;
            this.nextIndex = i + 1;
            return tArr[i];
        }

        @Override
        public void remove() {
            if (this.removed) {
                throw new IllegalStateException();
            }
            Array2DHashSet.this.remove(this.data[this.nextIndex - 1]);
            this.removed = true;
        }
    }

    public Array2DHashSet() {
        this(null, 16, 8);
    }

    public Array2DHashSet(AbstractEqualityComparator<? super T> abstractEqualityComparator) {
        this(abstractEqualityComparator, 16, 8);
    }

    public Array2DHashSet(AbstractEqualityComparator<? super T> abstractEqualityComparator, int i, int i2) {
        this.n = 0;
        this.threshold = (int) Math.floor(12.0d);
        this.currentPrime = 1;
        this.initialBucketCapacity = 8;
        this.comparator = abstractEqualityComparator == null ? ObjectEqualityComparator.INSTANCE : abstractEqualityComparator;
        this.buckets = createBuckets(i);
        this.initialBucketCapacity = i2;
    }

    @Override
    public final boolean add(T t) {
        return getOrAdd(t) == t;
    }

    @Override
    public boolean addAll(Collection<? extends T> collection) {
        boolean z = false;
        for (T t : collection) {
            if (getOrAdd(t) != t) {
                z = true;
            }
        }
        return z;
    }

    protected T asElementType(Object obj) {
        return obj;
    }

    @Override
    public void clear() {
        this.buckets = createBuckets(16);
        this.n = 0;
        this.threshold = (int) Math.floor(12.0d);
    }

    @Override
    public final boolean contains(Object obj) {
        return containsFast(asElementType(obj));
    }

    @Override
    public boolean containsAll(Collection<?> collection) {
        if (!(collection instanceof Array2DHashSet)) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!containsFast(asElementType(it.next()))) {
                    return false;
                }
            }
            return true;
        }
        for (T[] tArr : ((Array2DHashSet) collection).buckets) {
            if (tArr != null) {
                for (T t : tArr) {
                    if (t == null) {
                        break;
                    }
                    if (!containsFast(asElementType(t))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean containsFast(T t) {
        return (t == null || get(t) == null) ? false : true;
    }

    protected T[] createBucket(int i) {
        return (T[]) new Object[i];
    }

    protected T[][] createBuckets(int i) {
        return (T[][]) new Object[i][];
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Array2DHashSet)) {
            return false;
        }
        Array2DHashSet array2DHashSet = (Array2DHashSet) obj;
        if (array2DHashSet.size() != size()) {
            return false;
        }
        return containsAll(array2DHashSet);
    }

    protected void expand() {
        T[] tArrCreateBucket;
        T[][] tArr = this.buckets;
        this.currentPrime += 4;
        int length = tArr.length * 2;
        T[][] tArrCreateBuckets = createBuckets(length);
        int[] iArr = new int[tArrCreateBuckets.length];
        this.buckets = tArrCreateBuckets;
        this.threshold = (int) (length * 0.75d);
        size();
        for (T[] tArr2 : tArr) {
            if (tArr2 != null) {
                for (T t : tArr2) {
                    if (t == null) {
                        break;
                    }
                    int bucket = getBucket(t);
                    int i = iArr[bucket];
                    if (i == 0) {
                        tArrCreateBucket = createBucket(this.initialBucketCapacity);
                        tArrCreateBuckets[bucket] = tArrCreateBucket;
                    } else {
                        tArrCreateBucket = tArrCreateBuckets[bucket];
                        if (i == tArrCreateBucket.length) {
                            tArrCreateBucket = (T[]) Arrays.copyOf(tArrCreateBucket, tArrCreateBucket.length * 2);
                            tArrCreateBuckets[bucket] = tArrCreateBucket;
                        }
                    }
                    tArrCreateBucket[i] = t;
                    iArr[bucket] = iArr[bucket] + 1;
                }
            }
        }
    }

    public T get(T t) {
        if (t == null) {
            return t;
        }
        T[] tArr = this.buckets[getBucket(t)];
        if (tArr == null) {
            return null;
        }
        for (T t2 : tArr) {
            if (t2 == null) {
                return null;
            }
            if (this.comparator.equals(t2, t)) {
                return t2;
            }
        }
        return null;
    }

    protected final int getBucket(T t) {
        return this.comparator.hashCode(t) & (this.buckets.length - 1);
    }

    public final T getOrAdd(T t) {
        if (this.n > this.threshold) {
            expand();
        }
        return getOrAddImpl(t);
    }

    protected T getOrAddImpl(T t) {
        int bucket = getBucket(t);
        T[] tArr = this.buckets[bucket];
        if (tArr == null) {
            T[] tArrCreateBucket = createBucket(this.initialBucketCapacity);
            tArrCreateBucket[0] = t;
            this.buckets[bucket] = tArrCreateBucket;
            this.n++;
            return t;
        }
        for (int i = 0; i < tArr.length; i++) {
            T t2 = tArr[i];
            if (t2 == null) {
                tArr[i] = t;
                this.n++;
                return t;
            }
            if (this.comparator.equals(t2, t)) {
                return t2;
            }
        }
        int length = tArr.length;
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length * 2);
        ((T[][]) this.buckets)[bucket] = objArrCopyOf;
        objArrCopyOf[length] = t;
        this.n++;
        return t;
    }

    @Override
    public int hashCode() {
        int iInitialize = MurmurHash.initialize();
        for (T[] tArr : this.buckets) {
            if (tArr != null) {
                for (T t : tArr) {
                    if (t == null) {
                        break;
                    }
                    iInitialize = MurmurHash.update(iInitialize, this.comparator.hashCode(t));
                }
            }
        }
        return MurmurHash.finish(iInitialize, size());
    }

    @Override
    public final boolean isEmpty() {
        return this.n == 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new SetIterator(toArray());
    }

    @Override
    public final boolean remove(Object obj) {
        return removeFast(asElementType(obj));
    }

    @Override
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemoveFast = false;
        while (it.hasNext()) {
            zRemoveFast |= removeFast(asElementType(it.next()));
        }
        return zRemoveFast;
    }

    public boolean removeFast(T t) {
        T t2;
        if (t == null) {
            return false;
        }
        T[] tArr = this.buckets[getBucket(t)];
        if (tArr == null) {
            return false;
        }
        for (int i = 0; i < tArr.length && (t2 = tArr[i]) != null; i++) {
            if (this.comparator.equals(t2, t)) {
                System.arraycopy(tArr, i + 1, tArr, i, (tArr.length - i) - 1);
                tArr[tArr.length - 1] = null;
                this.n--;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean retainAll(Collection<?> collection) {
        int i = 0;
        for (T[] tArr : this.buckets) {
            if (tArr != null) {
                int i2 = 0;
                int i3 = 0;
                while (i2 < tArr.length && tArr[i2] != null) {
                    if (collection.contains(tArr[i2])) {
                        if (i2 != i3) {
                            tArr[i3] = tArr[i2];
                        }
                        i3++;
                        i++;
                    }
                    i2++;
                }
                i += i3;
                while (i3 < i2) {
                    tArr[i3] = null;
                    i3++;
                }
            }
        }
        boolean z = i != this.n;
        this.n = i;
        return z;
    }

    @Override
    public final int size() {
        return this.n;
    }

    @Override
    public T[] toArray() {
        T[] tArrCreateBucket = createBucket(size());
        int i = 0;
        for (T[] tArr : this.buckets) {
            if (tArr != null) {
                int length = tArr.length;
                int i2 = 0;
                while (i2 < length) {
                    T t = tArr[i2];
                    if (t == null) {
                        break;
                    }
                    tArrCreateBucket[i] = t;
                    i2++;
                    i++;
                }
            }
        }
        return tArrCreateBucket;
    }

    @Override
    public <U> U[] toArray(U[] uArr) {
        if (uArr.length < size()) {
            uArr = (U[]) Arrays.copyOf(uArr, size());
        }
        int i = 0;
        for (T[] tArr : this.buckets) {
            if (tArr != null) {
                int length = tArr.length;
                int i2 = 0;
                while (i2 < length) {
                    T t = tArr[i2];
                    if (t == null) {
                        break;
                    }
                    uArr[i] = t;
                    i2++;
                    i++;
                }
            }
        }
        return uArr;
    }

    public String toString() {
        if (size() == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        boolean z = true;
        for (T[] tArr : this.buckets) {
            if (tArr != null) {
                for (T t : tArr) {
                    if (t == null) {
                        break;
                    }
                    if (z) {
                        z = false;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(t.toString());
                }
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public String toTableString() {
        StringBuilder sb = new StringBuilder();
        for (T[] tArr : this.buckets) {
            if (tArr == null) {
                sb.append("null\n");
            } else {
                sb.append('[');
                boolean z = true;
                for (T t : tArr) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append(" ");
                    }
                    if (t == null) {
                        sb.append("_");
                    } else {
                        sb.append(t.toString());
                    }
                }
                sb.append("]\n");
            }
        }
        return sb.toString();
    }
}
