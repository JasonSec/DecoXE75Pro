package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

final class zblb extends AbstractList implements RandomAccess, Serializable {
    final List zba;
    final zbkh zbb;

    zblb(List list, zbkh zbkh) {
        list.getClass();
        this.zba = list;
        zbkh.getClass();
        this.zbb = zbkh;
    }

    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public final Object get(int i10) {
        return this.zbb.zba(this.zba.get(i10));
    }

    public final boolean isEmpty() {
        return this.zba.isEmpty();
    }

    public final Iterator iterator() {
        return listIterator();
    }

    public final ListIterator listIterator(int i10) {
        return new zbla(this, ((zbkz) this.zba).listIterator(i10));
    }

    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    public final int size() {
        return this.zba.size();
    }
}
