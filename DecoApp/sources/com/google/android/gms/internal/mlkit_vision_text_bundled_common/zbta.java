package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbta extends zbte {
    private final int zbc;

    zbta(byte[] bArr, int i10, int i11) {
        super(bArr);
        zbth.zbj(0, i11, bArr.length);
        this.zbc = i11;
    }

    public final byte zba(int i10) {
        int i11 = this.zbc;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.zba[i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
    }

    /* access modifiers changed from: package-private */
    public final byte zbb(int i10) {
        return this.zba[i10];
    }

    /* access modifiers changed from: protected */
    public final int zbc() {
        return 0;
    }

    public final int zbd() {
        return this.zbc;
    }
}
