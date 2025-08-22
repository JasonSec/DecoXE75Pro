package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.ListIterator;

abstract class zblh extends zblg implements ListIterator {
    zblh(ListIterator listIterator) {
        super(listIterator);
    }

    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.Iterator, java.util.ListIterator] */
    public final boolean hasPrevious() {
        return this.zbb.hasPrevious();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.Iterator, java.util.ListIterator] */
    public final int nextIndex() {
        return this.zbb.nextIndex();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.Iterator, java.util.ListIterator] */
    public final Object previous() {
        return zba(this.zbb.previous());
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.Iterator, java.util.ListIterator] */
    public final int previousIndex() {
        return this.zbb.previousIndex();
    }

    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
