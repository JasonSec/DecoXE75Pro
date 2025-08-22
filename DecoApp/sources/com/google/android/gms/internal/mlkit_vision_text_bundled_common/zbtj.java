package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbtj extends zbtl {
    private final byte[] zbb;
    private int zbc;
    private int zbd;
    private int zbe = Integer.MAX_VALUE;

    /* synthetic */ zbtj(byte[] bArr, int i10, int i11, boolean z10, zbti zbti) {
        super((zbtk) null);
        this.zbb = bArr;
        this.zbc = 0;
    }

    public final int zba(int i10) throws zbuw {
        int i11 = this.zbe;
        this.zbe = 0;
        int i12 = this.zbc + this.zbd;
        this.zbc = i12;
        if (i12 > 0) {
            this.zbd = i12;
            this.zbc = i12 - i12;
        } else {
            this.zbd = 0;
        }
        return i11;
    }
}
