package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

abstract class zbso extends AbstractList implements zbut {
    private boolean zba;

    zbso(boolean z10) {
        this.zba = z10;
    }

    public void add(int i10, Object obj) {
        zba();
        super.add(i10, obj);
    }

    public boolean add(Object obj) {
        zba();
        return super.add(obj);
    }

    public boolean addAll(int i10, Collection collection) {
        zba();
        return super.addAll(i10, collection);
    }

    public boolean addAll(Collection collection) {
        zba();
        return super.addAll(collection);
    }

    public void clear() {
        zba();
        super.clear();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!get(i10).equals(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = (i10 * 31) + get(i11).hashCode();
        }
        return i10;
    }

    public Object remove(int i10) {
        zba();
        return super.remove(i10);
    }

    public final boolean remove(Object obj) {
        zba();
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        zba();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        zba();
        return super.retainAll(collection);
    }

    public Object set(int i10, Object obj) {
        zba();
        return super.set(i10, obj);
    }

    /* access modifiers changed from: protected */
    public final void zba() {
        if (!this.zba) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zbb() {
        if (this.zba) {
            this.zba = false;
        }
    }

    public final boolean zbc() {
        return this.zba;
    }
}
