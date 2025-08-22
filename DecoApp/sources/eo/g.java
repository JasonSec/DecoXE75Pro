package eo;

import java.lang.reflect.Array;
import org.bouncycastle.util.o;

public class g implements d {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f47085a;

    /* renamed from: b  reason: collision with root package name */
    private long[][] f47086b;

    public void a(byte[] bArr) {
        byte[] bArr2 = bArr;
        long[] jArr = this.f47086b[bArr2[15] & 255];
        long j10 = jArr[0];
        long j11 = jArr[1];
        for (int i10 = 14; i10 >= 0; i10--) {
            long[] jArr2 = this.f47086b[bArr2[i10] & 255];
            long j12 = j11 << 56;
            j11 = ((j11 >>> 8) | (j10 << 56)) ^ jArr2[1];
            j10 = (((((j10 >>> 8) ^ jArr2[0]) ^ j12) ^ (j12 >>> 1)) ^ (j12 >>> 2)) ^ (j12 >>> 7);
        }
        o.z(j10, bArr2, 0);
        o.z(j11, bArr2, 8);
    }

    public void init(byte[] bArr) {
        if (this.f47086b == null) {
            this.f47086b = (long[][]) Array.newInstance(Long.TYPE, new int[]{256, 2});
        } else if (e.a(this.f47085a, bArr) != 0) {
            return;
        }
        byte[] bArr2 = new byte[16];
        this.f47085a = bArr2;
        e.l(bArr, bArr2);
        e.j(this.f47085a, this.f47086b[1]);
        long[] jArr = this.f47086b[1];
        e.z(jArr, jArr);
        for (int i10 = 2; i10 < 256; i10 += 2) {
            long[][] jArr2 = this.f47086b;
            e.o(jArr2[i10 >> 1], jArr2[i10]);
            long[][] jArr3 = this.f47086b;
            e.S(jArr3[i10], jArr3[1], jArr3[i10 + 1]);
        }
    }
}
