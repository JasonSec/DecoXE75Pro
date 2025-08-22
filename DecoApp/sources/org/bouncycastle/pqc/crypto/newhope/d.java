package org.bouncycastle.pqc.crypto.newhope;

import java.security.SecureRandom;
import zo.c;

public class d implements zo.d {

    /* renamed from: a  reason: collision with root package name */
    private final SecureRandom f101618a;

    public d(SecureRandom secureRandom) {
        this.f101618a = secureRandom;
    }

    public c a(org.bouncycastle.crypto.params.c cVar) {
        byte[] bArr = new byte[32];
        byte[] bArr2 = new byte[2048];
        k.i(this.f101618a, bArr, bArr2, ((h) cVar).f101626b);
        return new c(new h(bArr2), bArr);
    }

    public c b(org.bouncycastle.crypto.params.c cVar) {
        return a(cVar);
    }
}
