package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.util.j;

public class z extends b {
    /* access modifiers changed from: protected */
    public i c(i iVar, BigInteger bigInteger) {
        i iVar2;
        a0 p10 = b0.p(iVar, b0.l(bigInteger.bitLength()), true);
        i[] c10 = p10.c();
        i[] d10 = p10.d();
        int g10 = p10.g();
        int[] e10 = b0.e(g10, bigInteger);
        i w10 = iVar.i().w();
        int length = e10.length;
        if (length > 1) {
            length--;
            int i10 = e10[length];
            int i11 = i10 >> 16;
            int i12 = i10 & 65535;
            int abs = Math.abs(i11);
            i[] iVarArr = i11 < 0 ? d10 : c10;
            if ((abs << 2) < (1 << g10)) {
                int a10 = 32 - j.a(abs);
                int i13 = g10 - a10;
                iVar2 = iVarArr[((1 << (g10 - 1)) - 1) >>> 1].a(iVarArr[(((abs ^ (1 << (a10 - 1))) << i13) + 1) >>> 1]);
                i12 -= i13;
            } else {
                iVar2 = iVarArr[abs >>> 1];
            }
            w10 = iVar2.L(i12);
        }
        while (length > 0) {
            length--;
            int i14 = e10[length];
            int i15 = i14 >> 16;
            w10 = w10.N((i15 < 0 ? d10 : c10)[Math.abs(i15) >>> 1]).L(i14 & 65535);
        }
        return w10;
    }
}
