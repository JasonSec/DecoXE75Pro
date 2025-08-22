package org.bouncycastle.math.ec.endo;

import java.math.BigInteger;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.j;
import org.bouncycastle.math.ec.s;

public class g implements d {

    /* renamed from: a  reason: collision with root package name */
    protected final h f100253a;

    /* renamed from: b  reason: collision with root package name */
    protected final j f100254b;

    public g(e eVar, h hVar) {
        this.f100253a = hVar;
        this.f100254b = new s(eVar.n(hVar.a()));
    }

    public boolean a() {
        return true;
    }

    public j b() {
        return this.f100254b;
    }

    public BigInteger[] c(BigInteger bigInteger) {
        return c.b(this.f100253a.c(), bigInteger);
    }
}
