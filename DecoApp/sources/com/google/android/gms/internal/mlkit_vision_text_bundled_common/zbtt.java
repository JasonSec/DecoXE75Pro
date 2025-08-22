package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbtt {
    private final Object zba;
    private final int zbb;

    zbtt(Object obj, int i10) {
        this.zba = obj;
        this.zbb = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zbtt)) {
            return false;
        }
        zbtt zbtt = (zbtt) obj;
        return this.zba == zbtt.zba && this.zbb == zbtt.zbb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zba) * 65535) + this.zbb;
    }
}
