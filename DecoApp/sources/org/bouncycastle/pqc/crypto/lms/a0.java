package org.bouncycastle.pqc.crypto.lms;

import org.bouncycastle.crypto.s;

class a0 {
    a0() {
    }

    static void a(byte[] bArr, int i10, int i11, s sVar) {
        sVar.update(bArr, i10, i11);
    }

    static void b(byte[] bArr, s sVar) {
        sVar.update(bArr, 0, bArr.length);
    }

    static int c(t tVar) {
        if (tVar != null) {
            LMSigParameters b10 = tVar.b();
            return (1 << b10.c()) * b10.d();
        }
        throw new NullPointerException("lmsParameters cannot be null");
    }

    static void d(short s10, s sVar) {
        sVar.update((byte) (s10 >>> 8));
        sVar.update((byte) s10);
    }

    static void e(int i10, s sVar) {
        sVar.update((byte) (i10 >>> 24));
        sVar.update((byte) (i10 >>> 16));
        sVar.update((byte) (i10 >>> 8));
        sVar.update((byte) i10);
    }
}
