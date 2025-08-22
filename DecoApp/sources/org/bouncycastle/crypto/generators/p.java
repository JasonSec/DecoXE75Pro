package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.i0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.y;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.k;
import org.bouncycastle.util.b;

public class p implements d, org.bouncycastle.math.ec.d {

    /* renamed from: g  reason: collision with root package name */
    g0 f50443g;

    /* renamed from: h  reason: collision with root package name */
    SecureRandom f50444h;

    public void a(y yVar) {
        i0 i0Var = (i0) yVar;
        this.f50444h = i0Var.a();
        this.f50443g = i0Var.c();
    }

    public c b() {
        BigInteger e10 = this.f50443g.e();
        int bitLength = e10.bitLength();
        int i10 = bitLength >>> 2;
        while (true) {
            BigInteger f10 = b.f(bitLength, this.f50444h);
            if (f10.compareTo(org.bouncycastle.math.ec.d.f100195b) >= 0 && f10.compareTo(e10) < 0 && b0.i(f10) >= i10) {
                return new c((org.bouncycastle.crypto.params.c) new m0(c().a(this.f50443g.b(), f10), this.f50443g), (org.bouncycastle.crypto.params.c) new l0(f10, this.f50443g));
            }
        }
    }

    /* access modifiers changed from: protected */
    public h c() {
        return new k();
    }
}
