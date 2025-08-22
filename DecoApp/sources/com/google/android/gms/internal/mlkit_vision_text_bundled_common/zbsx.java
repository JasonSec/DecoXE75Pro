package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.NoSuchElementException;

final class zbsx extends zbsz {
    final /* synthetic */ zbth zba;
    private int zbb = 0;
    private final int zbc;

    zbsx(zbth zbth) {
        this.zba = zbth;
        this.zbc = zbth.zbd();
    }

    public final boolean hasNext() {
        return this.zbb < this.zbc;
    }

    public final byte zba() {
        int i10 = this.zbb;
        if (i10 < this.zbc) {
            this.zbb = i10 + 1;
            return this.zba.zbb(i10);
        }
        throw new NoSuchElementException();
    }
}
