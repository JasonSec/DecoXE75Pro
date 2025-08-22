package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbcr {
    private final int zba;
    private final int zbb;

    public zbcr(int i10, int i11) {
        boolean z10 = true;
        zbkl.zbc(i10 < 32767 && i10 >= 0);
        zbkl.zbc((i11 >= 32767 || i11 < 0) ? false : z10);
        this.zba = i10;
        this.zbb = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zbcr) {
            zbcr zbcr = (zbcr) obj;
            return this.zba == zbcr.zba && this.zbb == zbcr.zbb;
        }
    }

    public final int hashCode() {
        return this.zbb | (this.zba << 16);
    }

    public final String toString() {
        int i10 = this.zba;
        int i11 = this.zbb;
        return i10 + "x" + i11;
    }

    public final int zba() {
        return this.zbb;
    }

    public final int zbb() {
        return this.zba;
    }
}
