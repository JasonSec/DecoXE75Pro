package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.e;
import org.bouncycastle.crypto.params.o;
import org.bouncycastle.crypto.params.p;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.r;
import org.bouncycastle.crypto.params.s;

public class k implements e {

    /* renamed from: b  reason: collision with root package name */
    private static final BigInteger f34112b = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    o f34113a;

    private BigInteger e(q qVar, r rVar, s sVar, r rVar2, s sVar2, s sVar3) {
        BigInteger g10 = qVar.g();
        BigInteger pow = BigInteger.valueOf(2).pow((g10.bitLength() + 1) / 2);
        return sVar3.g().multiply(sVar.g().modPow(sVar3.g().mod(pow).add(pow), qVar.f())).modPow(rVar2.g().add(sVar2.g().mod(pow).add(pow).multiply(rVar.g())).mod(g10), qVar.f());
    }

    public void a(org.bouncycastle.crypto.k kVar) {
        this.f34113a = (o) kVar;
    }

    public int b() {
        return (this.f34113a.c().f().f().bitLength() + 7) / 8;
    }

    public BigInteger c(org.bouncycastle.crypto.k kVar) {
        p pVar = (p) kVar;
        r c10 = this.f34113a.c();
        if (!this.f34113a.c().f().equals(pVar.b().f())) {
            throw new IllegalStateException("MQV public key components have wrong domain parameters");
        } else if (this.f34113a.c().f().g() != null) {
            BigInteger e10 = e(c10.f(), c10, pVar.b(), this.f34113a.a(), this.f34113a.b(), pVar.a());
            if (!e10.equals(f34112b)) {
                return e10;
            }
            throw new IllegalStateException("1 is not a valid agreement value for MQV");
        } else {
            throw new IllegalStateException("MQV key domain parameters do not have Q set");
        }
    }
}
