package org.jsoup.helper;

import java.util.ArrayList;
import java.util.Collection;

public abstract class ChangeNotifyingArrayList<E> extends ArrayList<E> {
    public ChangeNotifyingArrayList(int i10) {
        super(i10);
    }

    public void add(int i10, E e10) {
        onContentsChanged();
        super.add(i10, e10);
    }

    public boolean add(E e10) {
        onContentsChanged();
        return super.add(e10);
    }

    public boolean addAll(int i10, Collection<? extends E> collection) {
        onContentsChanged();
        return super.addAll(i10, collection);
    }

    public boolean addAll(Collection<? extends E> collection) {
        onContentsChanged();
        return super.addAll(collection);
    }

    public void clear() {
        onContentsChanged();
        super.clear();
    }

    public abstract void onContentsChanged();

    public E remove(int i10) {
        onContentsChanged();
        return super.remove(i10);
    }

    public boolean remove(Object obj) {
        onContentsChanged();
        return super.remove(obj);
    }

    public boolean removeAll(Collection<?> collection) {
        onContentsChanged();
        return super.removeAll(collection);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        onContentsChanged();
        super.removeRange(i10, i11);
    }

    public boolean retainAll(Collection<?> collection) {
        onContentsChanged();
        return super.retainAll(collection);
    }

    public E set(int i10, E e10) {
        onContentsChanged();
        return super.set(i10, e10);
    }
}
