package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.e;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.r;
import org.bouncycastle.crypto.params.s;
import org.bouncycastle.crypto.params.w1;

public class b implements e {

    /* renamed from: c  reason: collision with root package name */
    private static final BigInteger f34032c = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private r f34033a;

    /* renamed from: b  reason: collision with root package name */
    private q f34034b;

    public void a(k kVar) {
        if (kVar instanceof w1) {
            kVar = ((w1) kVar).a();
        }
        c cVar = (c) kVar;
        if (cVar instanceof r) {
            r rVar = (r) cVar;
            this.f34033a = rVar;
            this.f34034b = rVar.f();
            return;
        }
        throw new IllegalArgumentException("DHEngine expects DHPrivateKeyParameters");
    }

    public int b() {
        return (this.f34033a.f().f().bitLength() + 7) / 8;
    }

    public BigInteger c(k kVar) {
        s sVar = (s) kVar;
        if (sVar.f().equals(this.f34034b)) {
            BigInteger f10 = this.f34034b.f();
            BigInteger g10 = sVar.g();
            if (g10 != null) {
                BigInteger bigInteger = f34032c;
                if (g10.compareTo(bigInteger) > 0 && g10.compareTo(f10.subtract(bigInteger)) < 0) {
                    BigInteger modPow = g10.modPow(this.f34033a.g(), f10);
                    if (!modPow.equals(bigInteger)) {
                        return modPow;
                    }
                    throw new IllegalStateException("Shared key can't be 1");
                }
            }
            throw new IllegalArgumentException("Diffie-Hellman public key is weak");
        }
        throw new IllegalArgumentException("Diffie-Hellman public key has wrong parameters.");
    }
}
