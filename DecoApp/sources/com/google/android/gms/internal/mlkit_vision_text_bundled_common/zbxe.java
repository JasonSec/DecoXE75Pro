package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Iterator;

final class zbxe implements Iterator {
    final Iterator zba;
    final /* synthetic */ zbxf zbb;

    zbxe(zbxf zbxf) {
        this.zbb = zbxf;
        this.zba = zbxf.zba.iterator();
    }

    public final boolean hasNext() {
        return this.zba.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.zba.next();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
