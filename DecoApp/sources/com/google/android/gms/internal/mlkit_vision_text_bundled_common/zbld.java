package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

final class zbld extends AbstractSequentialList implements Serializable {
    final List zba;
    final zbkh zbb;

    zbld(List list, zbkh zbkh) {
        list.getClass();
        this.zba = list;
        zbkh.getClass();
        this.zbb = zbkh;
    }

    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public final ListIterator listIterator(int i10) {
        return new zblc(this, ((zbkz) this.zba).listIterator(i10));
    }

    public final int size() {
        return this.zba.size();
    }
}
