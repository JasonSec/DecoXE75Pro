package org.bouncycastle.pqc.crypto.newhope;

import org.bouncycastle.crypto.k;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private g f101617a;

    public byte[] a(k kVar) {
        byte[] bArr = new byte[32];
        k.h(bArr, this.f101617a.f101625b, ((h) kVar).f101626b);
        return bArr;
    }

    public void b(k kVar) {
        this.f101617a = (g) kVar;
    }
}
