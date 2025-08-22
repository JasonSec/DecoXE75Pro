package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Date;
import org.bouncycastle.util.Strings;

public class z1 extends o {
    public z1(String str) {
        super(str);
    }

    public z1(Date date) {
        super(date);
    }

    public z1(byte[] bArr) {
        super(bArr);
    }

    private byte[] m0() {
        byte[] bArr = this.f96622a;
        if (bArr[bArr.length - 1] != 90) {
            return bArr;
        }
        if (!i0()) {
            byte[] bArr2 = this.f96622a;
            byte[] bArr3 = new byte[(bArr2.length + 4)];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length - 1);
            System.arraycopy(Strings.i("0000Z"), 0, bArr3, this.f96622a.length - 1, 5);
            return bArr3;
        } else if (!j0()) {
            byte[] bArr4 = this.f96622a;
            byte[] bArr5 = new byte[(bArr4.length + 2)];
            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length - 1);
            System.arraycopy(Strings.i("00Z"), 0, bArr5, this.f96622a.length - 1, 3);
            return bArr5;
        } else if (!h0()) {
            return this.f96622a;
        } else {
            int length = this.f96622a.length - 2;
            while (length > 0 && this.f96622a[length] == 48) {
                length--;
            }
            byte[] bArr6 = this.f96622a;
            if (bArr6[length] == 46) {
                byte[] bArr7 = new byte[(length + 1)];
                System.arraycopy(bArr6, 0, bArr7, 0, length);
                bArr7[length] = 90;
                return bArr7;
            }
            byte[] bArr8 = new byte[(length + 2)];
            int i10 = length + 1;
            System.arraycopy(bArr6, 0, bArr8, 0, i10);
            bArr8[i10] = 90;
            return bArr8;
        }
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 24, m0());
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) {
        return b0.i(z10, m0().length);
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return this;
    }
}
