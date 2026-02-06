package org.antlr.v4.runtime.misc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

public class OrderedHashSet<T> extends LinkedHashSet<T> {
    protected ArrayList<T> elements = new ArrayList<>();

    @Override
    public boolean add(T t) {
        boolean zAdd = super.add(t);
        if (zAdd) {
            this.elements.add(t);
        }
        return zAdd;
    }

    @Override
    public void clear() {
        this.elements.clear();
        super.clear();
    }

    @Override
    public Object clone() {
        OrderedHashSet orderedHashSet = (OrderedHashSet) super.clone();
        orderedHashSet.elements = new ArrayList<>(this.elements);
        return orderedHashSet;
    }

    public List<T> elements() {
        return this.elements;
    }

    @Override
    public boolean equals(Object obj) {
        ArrayList<T> arrayList;
        return (obj instanceof OrderedHashSet) && (arrayList = this.elements) != null && arrayList.equals(((OrderedHashSet) obj).elements);
    }

    public T get(int i) {
        return this.elements.get(i);
    }

    @Override
    public int hashCode() {
        return this.elements.hashCode();
    }

    @Override
    public Iterator<T> iterator() {
        return this.elements.iterator();
    }

    public boolean remove(int i) {
        return super.remove(this.elements.remove(i));
    }

    @Override
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public T set(int i, T t) {
        T t2 = this.elements.get(i);
        this.elements.set(i, t);
        super.remove(t2);
        super.add(t);
        return t2;
    }

    @Override
    public Object[] toArray() {
        return this.elements.toArray();
    }

    @Override
    public String toString() {
        return this.elements.toString();
    }
}
