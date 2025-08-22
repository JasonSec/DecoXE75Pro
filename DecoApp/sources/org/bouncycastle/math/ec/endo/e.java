package org.bouncycastle.math.ec.endo;

import java.math.BigInteger;
import org.bouncycastle.math.ec.j;
import org.bouncycastle.math.ec.t;

public class e implements d {

    /* renamed from: a  reason: collision with root package name */
    protected final f f100248a;

    /* renamed from: b  reason: collision with root package name */
    protected final j f100249b;

    public e(org.bouncycastle.math.ec.e eVar, f fVar) {
        this.f100248a = fVar;
        this.f100249b = new t(eVar.n(fVar.a()));
    }

    public boolean a() {
        return true;
    }

    public j b() {
        return this.f100249b;
    }

    public BigInteger[] c(BigInteger bigInteger) {
        return c.b(this.f100248a.c(), bigInteger);
    }
}
