package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;

public class k0 extends g0 {

    /* renamed from: m  reason: collision with root package name */
    private y f51072m;

    public k0(y yVar, l lVar) {
        super(lVar);
        this.f51072m = yVar;
    }

    public k0(y yVar, g0 g0Var) {
        super(g0Var.a(), g0Var.b(), g0Var.e(), g0Var.c(), g0Var.f());
        this.f51072m = yVar;
    }

    public k0(y yVar, e eVar, i iVar, BigInteger bigInteger) {
        this(yVar, eVar, iVar, bigInteger, d.f100195b, (byte[]) null);
    }

    public k0(y yVar, e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(yVar, eVar, iVar, bigInteger, bigInteger2, (byte[]) null);
    }

    public k0(y yVar, e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(eVar, iVar, bigInteger, bigInteger2, bArr);
        this.f51072m = yVar;
    }

    public y j() {
        return this.f51072m;
    }
}
