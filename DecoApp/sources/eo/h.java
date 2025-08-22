package eo;

import java.lang.reflect.Array;
import org.bouncycastle.util.o;

public class h implements d {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f47087a;

    /* renamed from: b  reason: collision with root package name */
    private long[][][] f47088b;

    public void a(byte[] bArr) {
        long[] jArr = this.f47088b[15][bArr[15] & 255];
        long j10 = jArr[0];
        long j11 = jArr[1];
        for (int i10 = 14; i10 >= 0; i10--) {
            long[] jArr2 = this.f47088b[i10][bArr[i10] & 255];
            j10 ^= jArr2[0];
            j11 ^= jArr2[1];
        }
        o.z(j10, bArr, 0);
        o.z(j11, bArr, 8);
    }

    public void init(byte[] bArr) {
        if (this.f47088b == null) {
            this.f47088b = (long[][][]) Array.newInstance(Long.TYPE, new int[]{16, 256, 2});
        } else if (e.a(this.f47087a, bArr) != 0) {
            return;
        }
        byte[] bArr2 = new byte[16];
        this.f47087a = bArr2;
        e.l(bArr, bArr2);
        for (int i10 = 0; i10 < 16; i10++) {
            long[][][] jArr = this.f47088b;
            long[][] jArr2 = jArr[i10];
            if (i10 == 0) {
                e.j(this.f47087a, jArr2[1]);
                long[] jArr3 = jArr2[1];
                e.z(jArr3, jArr3);
            } else {
                e.D(jArr[i10 - 1][1], jArr2[1]);
            }
            for (int i11 = 2; i11 < 256; i11 += 2) {
                e.o(jArr2[i11 >> 1], jArr2[i11]);
                e.S(jArr2[i11], jArr2[1], jArr2[i11 + 1]);
            }
        }
    }
}
