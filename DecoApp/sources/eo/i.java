package eo;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.lang.reflect.Array;
import org.bouncycastle.util.o;

public class i implements d {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f47089a;

    /* renamed from: b  reason: collision with root package name */
    private long[][][] f47090b;

    public void a(byte[] bArr) {
        long j10 = 0;
        long j11 = 0;
        for (int i10 = 15; i10 >= 0; i10--) {
            long[][][] jArr = this.f47090b;
            int i11 = i10 + i10;
            long[][] jArr2 = jArr[i11 + 1];
            byte b10 = bArr[i10];
            long[] jArr3 = jArr2[b10 & BinaryMemcacheOpcodes.PREPEND];
            long[] jArr4 = jArr[i11][(b10 & 240) >>> 4];
            j10 ^= jArr3[0] ^ jArr4[0];
            j11 ^= jArr4[1] ^ jArr3[1];
        }
        o.z(j10, bArr, 0);
        o.z(j11, bArr, 8);
    }

    public void init(byte[] bArr) {
        if (this.f47090b == null) {
            this.f47090b = (long[][][]) Array.newInstance(Long.TYPE, new int[]{32, 16, 2});
        } else if (e.a(this.f47089a, bArr) != 0) {
            return;
        }
        byte[] bArr2 = new byte[16];
        this.f47089a = bArr2;
        e.l(bArr, bArr2);
        for (int i10 = 0; i10 < 32; i10++) {
            long[][][] jArr = this.f47090b;
            long[][] jArr2 = jArr[i10];
            if (i10 == 0) {
                e.j(this.f47089a, jArr2[1]);
                long[] jArr3 = jArr2[1];
                e.x(jArr3, jArr3);
            } else {
                e.y(jArr[i10 - 1][1], jArr2[1]);
            }
            for (int i11 = 2; i11 < 16; i11 += 2) {
                e.o(jArr2[i11 >> 1], jArr2[i11]);
                e.S(jArr2[i11], jArr2[1], jArr2[i11 + 1]);
            }
        }
    }
}
