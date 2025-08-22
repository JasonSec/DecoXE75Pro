package org.bouncycastle.pqc.crypto.sphincs;

import org.bouncycastle.crypto.engines.p;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.pqc.crypto.sphincs.l;
import org.bouncycastle.util.o;

class k {
    k() {
    }

    static void a(a aVar, byte[] bArr, int i10, byte[] bArr2, l.a aVar2) {
        byte[] bArr3 = new byte[40];
        for (int i11 = 0; i11 < 32; i11++) {
            bArr3[i11] = bArr2[i11];
        }
        o.F((aVar2.f101815c << 59) | ((long) aVar2.f101813a) | (aVar2.f101814b << 4), bArr3, 32);
        aVar.f(bArr, i10, bArr3, 40);
    }

    static void b(byte[] bArr, int i10, long j10, byte[] bArr2, int i11) {
        p pVar = new p(12);
        pVar.a(true, new v1(new n1(bArr2, i11, 32), new byte[8]));
        pVar.c(bArr, i10, (int) j10, bArr, i10);
    }
}
