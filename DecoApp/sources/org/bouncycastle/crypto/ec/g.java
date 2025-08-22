package org.bouncycastle.crypto.ec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.i;

public class g implements k {

    /* renamed from: a  reason: collision with root package name */
    private m0 f34636a;

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f34637b;

    public void a(k kVar) {
        SecureRandom secureRandom;
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            if (w1Var.a() instanceof m0) {
                this.f34636a = (m0) w1Var.a();
                secureRandom = w1Var.b();
            } else {
                throw new IllegalArgumentException("ECPublicKeyParameters are required for new public key transform.");
            }
        } else if (kVar instanceof m0) {
            this.f34636a = (m0) kVar;
            secureRandom = n.f();
        } else {
            throw new IllegalArgumentException("ECPublicKeyParameters are required for new public key transform.");
        }
        this.f34637b = secureRandom;
    }

    public i c(i iVar) {
        m0 m0Var = this.f34636a;
        if (m0Var != null) {
            g0 f10 = m0Var.f();
            BigInteger e10 = f10.e();
            h d10 = d();
            BigInteger a10 = l.a(e10, this.f34637b);
            i[] iVarArr = {d10.a(f10.b(), a10), this.f34636a.g().z(a10).a(c.a(f10.a(), iVar.c()))};
            f10.a().C(iVarArr);
            return new i(iVarArr[0], iVarArr[1]);
        }
        throw new IllegalStateException("ECNewPublicKeyTransform not initialised");
    }

    /* access modifiers changed from: protected */
    public h d() {
        return new org.bouncycastle.math.ec.k();
    }
}
