package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import javax.annotation.CheckForNull;

abstract class zbkp extends zbkb {
    final CharSequence zbb;
    final zbkf zbc;
    int zbd = 0;
    int zbe;

    protected zbkp(zbkq zbkq, CharSequence charSequence) {
        this.zbc = zbkq.zba;
        this.zbe = Integer.MAX_VALUE;
        this.zbb = charSequence;
    }

    /* access modifiers changed from: protected */
    @CheckForNull
    public final /* bridge */ /* synthetic */ Object zba() {
        int i10;
        int i11 = this.zbd;
        while (true) {
            int i12 = this.zbd;
            if (i12 != -1) {
                int zbd2 = zbd(i12);
                if (zbd2 == -1) {
                    zbd2 = this.zbb.length();
                    this.zbd = -1;
                    i10 = -1;
                } else {
                    i10 = zbc(zbd2);
                    this.zbd = i10;
                }
                if (i10 == i11) {
                    int i13 = i10 + 1;
                    this.zbd = i13;
                    if (i13 > this.zbb.length()) {
                        this.zbd = -1;
                    }
                } else {
                    if (i11 < zbd2) {
                        this.zbb.charAt(i11);
                    }
                    if (i11 < zbd2) {
                        this.zbb.charAt(zbd2 - 1);
                    }
                    int i14 = this.zbe;
                    if (i14 == 1) {
                        zbd2 = this.zbb.length();
                        this.zbd = -1;
                        if (zbd2 > i11) {
                            this.zbb.charAt(zbd2 - 1);
                        }
                    } else {
                        this.zbe = i14 - 1;
                    }
                    return this.zbb.subSequence(i11, zbd2).toString();
                }
            } else {
                zbb();
                return null;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public abstract int zbc(int i10);

    /* access modifiers changed from: package-private */
    public abstract int zbd(int i10);
}
