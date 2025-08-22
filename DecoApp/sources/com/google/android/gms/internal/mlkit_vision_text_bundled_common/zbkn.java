package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbkn extends zbkp {
    final /* synthetic */ zbko zba;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zbkn(zbko zbko, zbkq zbkq, CharSequence charSequence) {
        super(zbkq, charSequence);
        this.zba = zbko;
    }

    public final int zbc(int i10) {
        return i10 + this.zba.zba.length();
    }

    public final int zbd(int i10) {
        int length = this.zba.zba.length();
        int length2 = this.zbb.length() - length;
        while (i10 <= length2) {
            int i11 = 0;
            while (i11 < length) {
                if (this.zbb.charAt(i11 + i10) != this.zba.zba.charAt(i11)) {
                    i10++;
                } else {
                    i11++;
                }
            }
            return i10;
        }
        return -1;
    }
}
