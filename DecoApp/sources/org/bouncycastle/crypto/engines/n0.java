package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.e;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.q;
import org.bouncycastle.util.o;

public class n0 extends h0 {
    public n0(e eVar, q qVar, a0 a0Var) {
        super(eVar, qVar, a0Var);
    }

    public n0(e eVar, q qVar, a0 a0Var, h hVar) {
        super(eVar, qVar, a0Var, hVar);
    }

    /* access modifiers changed from: protected */
    public byte[] e(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        if (bArr != null) {
            o.h(bArr.length * 8, bArr2, 0);
        }
        return bArr2;
    }
}
