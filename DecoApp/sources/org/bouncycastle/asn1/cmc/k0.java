package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.x509.y;

class k0 {
    k0() {
    }

    static a[] a(a[] aVarArr) {
        a[] aVarArr2 = new a[aVarArr.length];
        System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
        return aVarArr2;
    }

    static y[] b(y[] yVarArr) {
        y[] yVarArr2 = new y[yVarArr.length];
        System.arraycopy(yVarArr, 0, yVarArr2, 0, yVarArr.length);
        return yVarArr2;
    }

    static a[] c(f0 f0Var) {
        a[] aVarArr = new a[f0Var.size()];
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            aVarArr[i10] = a.L(f0Var.c0(i10));
        }
        return aVarArr;
    }
}
