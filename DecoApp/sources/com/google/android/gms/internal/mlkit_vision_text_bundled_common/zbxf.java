package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

@Deprecated
public final class zbxf extends AbstractList implements RandomAccess, zbve {
    /* access modifiers changed from: private */
    public final zbve zba;

    public zbxf(zbve zbve) {
        this.zba = zbve;
    }

    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return ((zbvd) this.zba).get(i10);
    }

    public final Iterator iterator() {
        return new zbxe(this);
    }

    public final ListIterator listIterator(int i10) {
        return new zbxd(this, i10);
    }

    public final int size() {
        return this.zba.size();
    }

    public final zbve zbe() {
        return this;
    }

    public final Object zbf(int i10) {
        return this.zba.zbf(i10);
    }

    public final List zbh() {
        return this.zba.zbh();
    }
}
