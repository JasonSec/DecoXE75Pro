package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.params.f;
import org.bouncycastle.crypto.params.h;
import org.bouncycastle.crypto.params.i;
import org.bouncycastle.crypto.params.j;
import org.bouncycastle.crypto.y;
import org.bouncycastle.util.b;

public class d implements org.bouncycastle.crypto.d {

    /* renamed from: h  reason: collision with root package name */
    private static final BigInteger f50382h = BigInteger.valueOf(1);

    /* renamed from: g  reason: collision with root package name */
    private f f50383g;

    private j c(h hVar, i iVar) {
        BigInteger a10 = hVar.a();
        BigInteger b10 = hVar.b();
        BigInteger d10 = hVar.d();
        return new j(hVar, a10.modPow(iVar.h(), d10).multiply(b10.modPow(iVar.i(), d10)), a10.modPow(iVar.j(), d10).multiply(b10.modPow(iVar.k(), d10)), a10.modPow(iVar.l(), d10));
    }

    private i d(SecureRandom secureRandom, h hVar) {
        BigInteger d10 = hVar.d();
        return new i(hVar, e(d10, secureRandom), e(d10, secureRandom), e(d10, secureRandom), e(d10, secureRandom), e(d10, secureRandom));
    }

    private BigInteger e(BigInteger bigInteger, SecureRandom secureRandom) {
        BigInteger bigInteger2 = f50382h;
        return b.g(bigInteger2, bigInteger.subtract(bigInteger2), secureRandom);
    }

    public void a(y yVar) {
        this.f50383g = (f) yVar;
    }

    public c b() {
        h c10 = this.f50383g.c();
        i d10 = d(this.f50383g.a(), c10);
        j c11 = c(c10, d10);
        d10.m(c11);
        return new c((org.bouncycastle.crypto.params.c) c11, (org.bouncycastle.crypto.params.c) d10);
    }
}
