package ap;

import org.bouncycastle.crypto.s;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private s f98623a;

    public a(s sVar) {
        this.f98623a = sVar;
    }

    private void a(byte[] bArr, byte[] bArr2) {
        byte b10 = 0;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int i11 = (bArr[i10] & 255) + (bArr2[i10] & 255) + b10;
            bArr[i10] = (byte) i11;
            b10 = (byte) (i11 >> 8);
        }
    }

    private void b(byte[] bArr) {
        byte b10 = 1;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int i11 = (bArr[i10] & 255) + b10;
            bArr[i10] = (byte) i11;
            b10 = (byte) (i11 >> 8);
        }
    }

    public byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        this.f98623a.update(bArr, 0, bArr.length);
        byte[] bArr3 = new byte[this.f98623a.e()];
        this.f98623a.doFinal(bArr3, 0);
        a(bArr, bArr3);
        b(bArr);
        return bArr3;
    }
}
