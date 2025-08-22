package org.bouncycastle.math.ec;

import java.math.BigInteger;
import vo.o;

public class k extends b {
    /* access modifiers changed from: protected */
    public i c(i iVar, BigInteger bigInteger) {
        e i10 = iVar.i();
        int a10 = m.a(i10);
        if (bigInteger.bitLength() <= a10) {
            l c10 = m.c(iVar);
            g a11 = c10.a();
            int c11 = c10.c();
            int i11 = ((a10 + c11) - 1) / c11;
            i w10 = i10.w();
            int i12 = c11 * i11;
            int[] T = o.T(i12, bigInteger);
            int i13 = i12 - 1;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = 0;
                for (int i16 = i13 - i14; i16 >= 0; i16 -= i11) {
                    int i17 = T[i16 >>> 5] >>> (i16 & 31);
                    i15 = ((i15 ^ (i17 >>> 1)) << 1) ^ i17;
                }
                w10 = w10.N(a11.b(i15));
            }
            return w10.a(c10.b());
        }
        throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
    }
}
