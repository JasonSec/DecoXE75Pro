package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.NoSuchElementException;

abstract class zbks extends zblj {
    private final int zba;
    private int zbb;

    protected zbks(int i10, int i11) {
        zbkl.zbb(i11, i10, "index");
        this.zba = i10;
        this.zbb = i11;
    }

    public final boolean hasNext() {
        return this.zbb < this.zba;
    }

    public final boolean hasPrevious() {
        return this.zbb > 0;
    }

    public final Object next() {
        if (hasNext()) {
            int i10 = this.zbb;
            this.zbb = i10 + 1;
            return zba(i10);
        }
        throw new NoSuchElementException();
    }

    public final int nextIndex() {
        return this.zbb;
    }

    public final Object previous() {
        if (hasPrevious()) {
            int i10 = this.zbb - 1;
            this.zbb = i10;
            return zba(i10);
        }
        throw new NoSuchElementException();
    }

    public final int previousIndex() {
        return this.zbb - 1;
    }

    /* access modifiers changed from: protected */
    public abstract Object zba(int i10);
}
