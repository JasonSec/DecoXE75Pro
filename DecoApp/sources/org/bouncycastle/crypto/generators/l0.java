package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.f2;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.util.b;

public class l0 {

    /* renamed from: c  reason: collision with root package name */
    private static BigInteger f50423c = BigInteger.valueOf(0);

    /* renamed from: d  reason: collision with root package name */
    private static BigInteger f50424d = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private e2 f50425a;

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f50426b;

    public BigInteger a() {
        e2 e2Var = this.f50425a;
        if (e2Var != null) {
            BigInteger g10 = e2Var.g();
            int bitLength = g10.bitLength() - 1;
            while (true) {
                BigInteger f10 = b.f(bitLength, this.f50426b);
                BigInteger gcd = f10.gcd(g10);
                if (!f10.equals(f50423c) && !f10.equals(f50424d) && gcd.equals(f50424d)) {
                    return f10;
                }
            }
        } else {
            throw new IllegalStateException("generator not initialised");
        }
    }

    public void b(k kVar) {
        SecureRandom secureRandom;
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f50425a = (e2) w1Var.a();
            secureRandom = w1Var.b();
        } else {
            this.f50425a = (e2) kVar;
            secureRandom = n.f();
        }
        this.f50426b = secureRandom;
        if (this.f50425a instanceof f2) {
            throw new IllegalArgumentException("generator requires RSA public key");
        }
    }
}
