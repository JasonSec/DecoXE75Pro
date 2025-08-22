package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.modes.m;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.params.x1;
import org.bouncycastle.crypto.params.z1;
import org.bouncycastle.util.o;

public class r extends a0 {
    private static boolean e(byte b10, int i10) {
        return (b10 & (1 << i10)) != 0;
    }

    private static byte[] f(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i10 = 0; i10 != 8; i10++) {
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 != 8; i13++) {
                int r10 = o.r(bArr, i13 * 4);
                if (e(bArr2[i10], i13)) {
                    i11 += r10;
                } else {
                    i12 += r10;
                }
            }
            byte[] bArr4 = new byte[8];
            o.m(i11, bArr4, 0);
            o.m(i12, bArr4, 4);
            m mVar = new m(new z());
            mVar.a(true, new v1(new x1(new n1(bArr), bArr3), bArr4));
            mVar.d(bArr, 0, bArr, 0);
            mVar.d(bArr, 8, bArr, 8);
            mVar.d(bArr, 16, bArr, 16);
            mVar.d(bArr, 24, bArr, 24);
        }
        return bArr;
    }

    public void a(boolean z10, k kVar) {
        byte[] bArr;
        n1 n1Var;
        z1 z1Var;
        if (kVar instanceof w1) {
            kVar = ((w1) kVar).a();
        }
        z1 z1Var2 = (z1) kVar;
        if (z1Var2.a() instanceof x1) {
            n1Var = (n1) ((x1) z1Var2.a()).a();
            bArr = ((x1) z1Var2.a()).b();
        } else {
            n1Var = (n1) z1Var2.a();
            bArr = null;
        }
        n1 n1Var2 = new n1(f(n1Var.a(), z1Var2.b(), bArr));
        if (bArr != null) {
            x1 x1Var = new x1(n1Var2, bArr);
            byte[] b10 = z1Var2.b();
        } else {
            z1Var = new z1(n1Var2, z1Var2.b());
        }
        super.a(z10, z1Var);
    }
}
