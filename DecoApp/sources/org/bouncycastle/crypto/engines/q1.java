package org.bouncycastle.crypto.engines;

import org.bouncycastle.util.o;

public class q1 extends f1 {
    public String b() {
        return "XSalsa20";
    }

    /* access modifiers changed from: protected */
    public int i() {
        return 24;
    }

    /* access modifiers changed from: protected */
    public void r(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new IllegalArgumentException(b() + " doesn't support re-init with null key");
        } else if (bArr.length == 32) {
            super.r(bArr, bArr2);
            o.t(bArr2, 8, this.f49812c, 8, 2);
            int[] iArr = this.f49812c;
            int[] iArr2 = new int[iArr.length];
            f1.q(20, iArr, iArr2);
            int[] iArr3 = this.f49812c;
            iArr3[1] = iArr2[0] - iArr3[0];
            iArr3[2] = iArr2[5] - iArr3[5];
            iArr3[3] = iArr2[10] - iArr3[10];
            iArr3[4] = iArr2[15] - iArr3[15];
            iArr3[11] = iArr2[6] - iArr3[6];
            iArr3[12] = iArr2[7] - iArr3[7];
            iArr3[13] = iArr2[8] - iArr3[8];
            iArr3[14] = iArr2[9] - iArr3[9];
            o.t(bArr2, 16, iArr3, 6, 2);
        } else {
            throw new IllegalArgumentException(b() + " requires a 256 bit key");
        }
    }
}
