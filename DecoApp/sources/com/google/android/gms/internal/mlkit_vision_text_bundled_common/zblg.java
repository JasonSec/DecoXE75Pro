package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Iterator;

abstract class zblg implements Iterator {
    final Iterator zbb;

    zblg(Iterator it2) {
        it2.getClass();
        this.zbb = it2;
    }

    public final boolean hasNext() {
        return this.zbb.hasNext();
    }

    public final Object next() {
        return zba(this.zbb.next());
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: package-private */
    public abstract Object zba(Object obj);
}
