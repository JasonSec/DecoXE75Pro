package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

abstract class zbkb implements Iterator {
    @CheckForNull
    private Object zba;
    private int zbb = 2;

    protected zbkb() {
    }

    public final boolean hasNext() {
        int i10 = this.zbb;
        if (i10 != 4) {
            int i11 = i10 - 1;
            if (i10 == 0) {
                throw null;
            } else if (i11 == 0) {
                return true;
            } else {
                if (i11 != 2) {
                    this.zbb = 4;
                    this.zba = zba();
                    if (this.zbb != 3) {
                        this.zbb = 1;
                        return true;
                    }
                }
                return false;
            }
        } else {
            throw new IllegalStateException();
        }
    }

    public final Object next() {
        if (hasNext()) {
            this.zbb = 2;
            Object obj = this.zba;
            this.zba = null;
            return obj;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: protected */
    @CheckForNull
    public abstract Object zba();

    /* access modifiers changed from: protected */
    @CheckForNull
    public final Object zbb() {
        this.zbb = 3;
        return null;
    }
}
