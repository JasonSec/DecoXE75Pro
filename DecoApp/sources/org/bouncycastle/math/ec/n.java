package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.endo.c;
import org.bouncycastle.math.ec.endo.d;

public class n extends b {

    /* renamed from: a  reason: collision with root package name */
    protected final e f100290a;

    /* renamed from: b  reason: collision with root package name */
    protected final d f100291b;

    public n(e eVar, d dVar) {
        if (eVar == null || eVar.y() == null) {
            throw new IllegalArgumentException("Need curve with known group order");
        }
        this.f100290a = eVar;
        this.f100291b = dVar;
    }

    /* access modifiers changed from: protected */
    public i c(i iVar, BigInteger bigInteger) {
        if (this.f100290a.m(iVar.i())) {
            BigInteger[] c10 = this.f100291b.c(bigInteger.mod(iVar.i().y()));
            BigInteger bigInteger2 = c10[0];
            BigInteger bigInteger3 = c10[1];
            return this.f100291b.a() ? c.f(this.f100291b, iVar, bigInteger2, bigInteger3) : c.e(iVar, bigInteger2, c.c(this.f100291b, iVar), bigInteger3);
        }
        throw new IllegalStateException();
    }
}
