package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.nio.charset.Charset;

class zbte extends zbtd {
    protected final byte[] zba;

    zbte(byte[] bArr) {
        bArr.getClass();
        this.zba = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zbth) || zbd() != ((zbth) obj).zbd()) {
            return false;
        }
        if (zbd() == 0) {
            return true;
        }
        if (!(obj instanceof zbte)) {
            return obj.equals(this);
        }
        zbte zbte = (zbte) obj;
        int zbk = zbk();
        int zbk2 = zbte.zbk();
        if (zbk != 0 && zbk2 != 0 && zbk != zbk2) {
            return false;
        }
        int zbd = zbd();
        if (zbd > zbte.zbd()) {
            throw new IllegalArgumentException("Length too large: " + zbd + zbd());
        } else if (zbd <= zbte.zbd()) {
            byte[] bArr = this.zba;
            byte[] bArr2 = zbte.zba;
            zbte.zbc();
            int i10 = 0;
            int i11 = 0;
            while (i10 < zbd) {
                if (bArr[i10] != bArr2[i11]) {
                    return false;
                }
                i10++;
                i11++;
            }
            return true;
        } else {
            throw new IllegalArgumentException("Ran off end of other: 0, " + zbd + ", " + zbte.zbd());
        }
    }

    public byte zba(int i10) {
        return this.zba[i10];
    }

    /* access modifiers changed from: package-private */
    public byte zbb(int i10) {
        return this.zba[i10];
    }

    /* access modifiers changed from: protected */
    public int zbc() {
        return 0;
    }

    public int zbd() {
        return this.zba.length;
    }

    /* access modifiers changed from: protected */
    public final int zbe(int i10, int i11, int i12) {
        return zbuu.zbb(i10, this.zba, 0, i12);
    }

    public final zbth zbf(int i10, int i11) {
        int zbj = zbth.zbj(0, i11, zbd());
        return zbj == 0 ? zbth.zbb : new zbta(this.zba, 0, zbj);
    }

    /* access modifiers changed from: protected */
    public final String zbg(Charset charset) {
        return new String(this.zba, 0, zbd(), charset);
    }

    /* access modifiers changed from: package-private */
    public final void zbh(zbsw zbsw) throws IOException {
        ((zbtm) zbsw).zbc(this.zba, 0, zbd());
    }

    public final boolean zbi() {
        return zbxp.zbe(this.zba, 0, zbd());
    }
}
