package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Iterator;
import java.util.Map;

final class zbws implements Iterator {
    final /* synthetic */ zbww zba;
    private int zbb = -1;
    private boolean zbc;
    private Iterator zbd;

    /* synthetic */ zbws(zbww zbww, zbwr zbwr) {
        this.zba = zbww;
    }

    private final Iterator zba() {
        if (this.zbd == null) {
            this.zbd = this.zba.zbc.entrySet().iterator();
        }
        return this.zbd;
    }

    public final boolean hasNext() {
        if (this.zbb + 1 < this.zba.zbb.size()) {
            return true;
        }
        if (!this.zba.zbc.isEmpty()) {
            return zba().hasNext();
        }
        return false;
    }

    public final /* bridge */ /* synthetic */ Object next() {
        this.zbc = true;
        int i10 = this.zbb + 1;
        this.zbb = i10;
        return (Map.Entry) (i10 < this.zba.zbb.size() ? this.zba.zbb.get(this.zbb) : zba().next());
    }

    public final void remove() {
        if (this.zbc) {
            this.zbc = false;
            this.zba.zbn();
            if (this.zbb < this.zba.zbb.size()) {
                zbww zbww = this.zba;
                int i10 = this.zbb;
                this.zbb = i10 - 1;
                Object unused = zbww.zbl(i10);
                return;
            }
            zba().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }
}
