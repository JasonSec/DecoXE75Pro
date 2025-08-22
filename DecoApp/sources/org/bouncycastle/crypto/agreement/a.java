package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.generators.j;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.m;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.r;
import org.bouncycastle.crypto.params.s;
import org.bouncycastle.crypto.params.w1;

public class a {

    /* renamed from: e  reason: collision with root package name */
    private static final BigInteger f34027e = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private r f34028a;

    /* renamed from: b  reason: collision with root package name */
    private q f34029b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f34030c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f34031d;

    public BigInteger a(s sVar, BigInteger bigInteger) {
        if (sVar.f().equals(this.f34029b)) {
            BigInteger f10 = this.f34029b.f();
            BigInteger g10 = sVar.g();
            if (g10 != null) {
                BigInteger bigInteger2 = f34027e;
                if (g10.compareTo(bigInteger2) > 0 && g10.compareTo(f10.subtract(bigInteger2)) < 0) {
                    BigInteger modPow = g10.modPow(this.f34030c, f10);
                    if (!modPow.equals(bigInteger2)) {
                        return bigInteger.modPow(this.f34028a.g(), f10).multiply(modPow).mod(f10);
                    }
                    throw new IllegalStateException("Shared key can't be 1");
                }
            }
            throw new IllegalArgumentException("Diffie-Hellman public key is weak");
        }
        throw new IllegalArgumentException("Diffie-Hellman public key has wrong parameters.");
    }

    public BigInteger b() {
        j jVar = new j();
        jVar.a(new m(this.f34031d, this.f34029b));
        c b10 = jVar.b();
        this.f34030c = ((r) b10.a()).g();
        return ((s) b10.b()).g();
    }

    public void c(k kVar) {
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f34031d = w1Var.b();
            kVar = w1Var.a();
        } else {
            this.f34031d = n.f();
        }
        org.bouncycastle.crypto.params.c cVar = (org.bouncycastle.crypto.params.c) kVar;
        if (cVar instanceof r) {
            r rVar = (r) cVar;
            this.f34028a = rVar;
            this.f34029b = rVar.f();
            return;
        }
        throw new IllegalArgumentException("DHEngine expects DHPrivateKeyParameters");
    }
}
