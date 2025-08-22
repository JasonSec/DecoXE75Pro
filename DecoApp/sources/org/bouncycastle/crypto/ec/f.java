package org.bouncycastle.crypto.ec;

import java.math.BigInteger;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.i;

public class f implements j {

    /* renamed from: a  reason: collision with root package name */
    private m0 f34634a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f34635b;

    public f(BigInteger bigInteger) {
        this.f34635b = bigInteger;
    }

    public void a(k kVar) {
        if (kVar instanceof m0) {
            this.f34634a = (m0) kVar;
            return;
        }
        throw new IllegalArgumentException("ECPublicKeyParameters are required for fixed transform.");
    }

    public BigInteger b() {
        return this.f34635b;
    }

    public i c(i iVar) {
        m0 m0Var = this.f34634a;
        if (m0Var != null) {
            g0 f10 = m0Var.f();
            BigInteger e10 = f10.e();
            h d10 = d();
            BigInteger mod = this.f34635b.mod(e10);
            i[] iVarArr = {d10.a(f10.b(), mod).a(c.a(f10.a(), iVar.b())), this.f34634a.g().z(mod).a(c.a(f10.a(), iVar.c()))};
            f10.a().C(iVarArr);
            return new i(iVarArr[0], iVarArr[1]);
        }
        throw new IllegalStateException("ECFixedTransform not initialised");
    }

    /* access modifiers changed from: protected */
    public h d() {
        return new org.bouncycastle.math.ec.k();
    }
}
