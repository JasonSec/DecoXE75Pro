package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.params.v0;

public class t {

    /* renamed from: a  reason: collision with root package name */
    private int f50449a;

    /* renamed from: b  reason: collision with root package name */
    private int f50450b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f50451c;

    public v0 a() {
        BigInteger[] a10 = l.a(this.f50449a, this.f50450b, this.f50451c);
        BigInteger bigInteger = a10[0];
        return new v0(bigInteger, l.b(bigInteger, a10[1], this.f50451c));
    }

    public void b(int i10, int i11, SecureRandom secureRandom) {
        this.f50449a = i10;
        this.f50450b = i11;
        this.f50451c = secureRandom;
    }
}
