package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbwi implements zbvu {
    private final zbvx zba;
    private final String zbb;
    private final Object[] zbc;
    private final int zbd;

    zbwi(zbvx zbvx, String str, Object[] objArr) {
        this.zba = zbvx;
        this.zbb = str;
        this.zbc = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.zbd = charAt;
            return;
        }
        char c10 = charAt & 8191;
        int i10 = 1;
        int i11 = 13;
        while (true) {
            int i12 = i10 + 1;
            char charAt2 = str.charAt(i10);
            if (charAt2 >= 55296) {
                c10 |= (charAt2 & 8191) << i11;
                i11 += 13;
                i10 = i12;
            } else {
                this.zbd = c10 | (charAt2 << i11);
                return;
            }
        }
    }

    public final zbvx zba() {
        return this.zba;
    }

    public final boolean zbb() {
        return (this.zbd & 2) == 2;
    }

    public final int zbc() {
        return (this.zbd & 1) == 1 ? 1 : 2;
    }

    /* access modifiers changed from: package-private */
    public final String zbd() {
        return this.zbb;
    }

    /* access modifiers changed from: package-private */
    public final Object[] zbe() {
        return this.zbc;
    }
}
