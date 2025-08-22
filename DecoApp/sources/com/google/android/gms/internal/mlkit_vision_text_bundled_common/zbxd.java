package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.ListIterator;

final class zbxd implements ListIterator {
    final ListIterator zba;
    final /* synthetic */ int zbb;
    final /* synthetic */ zbxf zbc;

    zbxd(zbxf zbxf, int i10) {
        this.zbc = zbxf;
        this.zbb = i10;
        this.zba = zbxf.zba.listIterator(i10);
    }

    public final /* synthetic */ void add(Object obj) {
        String str = (String) obj;
        throw new UnsupportedOperationException();
    }

    public final boolean hasNext() {
        return this.zba.hasNext();
    }

    public final boolean hasPrevious() {
        return this.zba.hasPrevious();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.zba.next();
    }

    public final int nextIndex() {
        return this.zba.nextIndex();
    }

    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.zba.previous();
    }

    public final int previousIndex() {
        return this.zba.previousIndex();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public final /* synthetic */ void set(Object obj) {
        String str = (String) obj;
        throw new UnsupportedOperationException();
    }
}
