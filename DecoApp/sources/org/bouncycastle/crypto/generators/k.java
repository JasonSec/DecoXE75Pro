package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.v;

public class k {

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f50415d = BigInteger.valueOf(2);

    /* renamed from: a  reason: collision with root package name */
    private int f50416a;

    /* renamed from: b  reason: collision with root package name */
    private int f50417b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f50418c;

    public q a() {
        BigInteger[] a10 = l.a(this.f50416a, this.f50417b, this.f50418c);
        BigInteger bigInteger = a10[0];
        BigInteger bigInteger2 = a10[1];
        return new q(bigInteger, l.b(bigInteger, bigInteger2, this.f50418c), bigInteger2, f50415d, (v) null);
    }

    public void b(int i10, int i11, SecureRandom secureRandom) {
        this.f50416a = i10;
        this.f50417b = i11;
        this.f50418c = secureRandom;
    }
}
