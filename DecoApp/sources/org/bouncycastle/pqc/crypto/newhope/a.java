package org.bouncycastle.pqc.crypto.newhope;

import org.bouncycastle.crypto.engines.p;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

class a {
    a() {
    }

    static void a(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, int i11) {
        p pVar = new p(20);
        pVar.a(true, new v1(new n1(bArr), bArr2));
        pVar.c(bArr3, i10, i11, bArr3, i10);
    }
}
