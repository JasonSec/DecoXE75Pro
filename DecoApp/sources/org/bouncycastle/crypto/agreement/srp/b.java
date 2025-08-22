package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.params.i2;
import org.bouncycastle.crypto.s;

public class b {

    /* renamed from: a  reason: collision with root package name */
    protected BigInteger f34140a;

    /* renamed from: b  reason: collision with root package name */
    protected BigInteger f34141b;

    /* renamed from: c  reason: collision with root package name */
    protected BigInteger f34142c;

    /* renamed from: d  reason: collision with root package name */
    protected SecureRandom f34143d;

    /* renamed from: e  reason: collision with root package name */
    protected s f34144e;

    /* renamed from: f  reason: collision with root package name */
    protected BigInteger f34145f;

    /* renamed from: g  reason: collision with root package name */
    protected BigInteger f34146g;

    /* renamed from: h  reason: collision with root package name */
    protected BigInteger f34147h;

    /* renamed from: i  reason: collision with root package name */
    protected BigInteger f34148i;

    /* renamed from: j  reason: collision with root package name */
    protected BigInteger f34149j;

    /* renamed from: k  reason: collision with root package name */
    protected BigInteger f34150k;

    /* renamed from: l  reason: collision with root package name */
    protected BigInteger f34151l;

    /* renamed from: m  reason: collision with root package name */
    protected BigInteger f34152m;

    private BigInteger a() {
        return this.f34142c.modPow(this.f34148i, this.f34140a).multiply(this.f34145f).mod(this.f34140a).modPow(this.f34146g, this.f34140a);
    }

    public BigInteger b(BigInteger bigInteger) throws CryptoException {
        BigInteger k10 = d.k(this.f34140a, bigInteger);
        this.f34145f = k10;
        this.f34148i = d.e(this.f34144e, this.f34140a, k10, this.f34147h);
        BigInteger a10 = a();
        this.f34149j = a10;
        return a10;
    }

    public BigInteger c() throws CryptoException {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        BigInteger bigInteger3 = this.f34145f;
        if (bigInteger3 == null || (bigInteger = this.f34150k) == null || (bigInteger2 = this.f34149j) == null) {
            throw new CryptoException("Impossible to compute M2: some data are missing from the previous operations (A,M1,S)");
        }
        BigInteger d10 = d.d(this.f34144e, this.f34140a, bigInteger3, bigInteger, bigInteger2);
        this.f34151l = d10;
        return d10;
    }

    public BigInteger d() throws CryptoException {
        BigInteger bigInteger = this.f34149j;
        if (bigInteger == null || this.f34150k == null || this.f34151l == null) {
            throw new CryptoException("Impossible to compute Key: some data are missing from the previous operations (S,M1,M2)");
        }
        BigInteger b10 = d.b(this.f34144e, this.f34140a, bigInteger);
        this.f34152m = b10;
        return b10;
    }

    public BigInteger e() {
        BigInteger a10 = d.a(this.f34144e, this.f34140a, this.f34141b);
        this.f34146g = h();
        BigInteger mod = a10.multiply(this.f34142c).mod(this.f34140a).add(this.f34141b.modPow(this.f34146g, this.f34140a)).mod(this.f34140a);
        this.f34147h = mod;
        return mod;
    }

    public void f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, s sVar, SecureRandom secureRandom) {
        this.f34140a = bigInteger;
        this.f34141b = bigInteger2;
        this.f34142c = bigInteger3;
        this.f34143d = secureRandom;
        this.f34144e = sVar;
    }

    public void g(i2 i2Var, BigInteger bigInteger, s sVar, SecureRandom secureRandom) {
        f(i2Var.b(), i2Var.a(), bigInteger, sVar, secureRandom);
    }

    /* access modifiers changed from: protected */
    public BigInteger h() {
        return d.g(this.f34144e, this.f34140a, this.f34141b, this.f34143d);
    }

    public boolean i(BigInteger bigInteger) throws CryptoException {
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        BigInteger bigInteger4 = this.f34145f;
        if (bigInteger4 == null || (bigInteger2 = this.f34147h) == null || (bigInteger3 = this.f34149j) == null) {
            throw new CryptoException("Impossible to compute and verify M1: some data are missing from the previous operations (A,B,S)");
        } else if (!d.c(this.f34144e, this.f34140a, bigInteger4, bigInteger2, bigInteger3).equals(bigInteger)) {
            return false;
        } else {
            this.f34150k = bigInteger;
            return true;
        }
    }
}
