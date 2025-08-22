package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.params.i2;
import org.bouncycastle.crypto.s;

public class a {

    /* renamed from: a  reason: collision with root package name */
    protected BigInteger f34127a;

    /* renamed from: b  reason: collision with root package name */
    protected BigInteger f34128b;

    /* renamed from: c  reason: collision with root package name */
    protected BigInteger f34129c;

    /* renamed from: d  reason: collision with root package name */
    protected BigInteger f34130d;

    /* renamed from: e  reason: collision with root package name */
    protected BigInteger f34131e;

    /* renamed from: f  reason: collision with root package name */
    protected BigInteger f34132f;

    /* renamed from: g  reason: collision with root package name */
    protected BigInteger f34133g;

    /* renamed from: h  reason: collision with root package name */
    protected BigInteger f34134h;

    /* renamed from: i  reason: collision with root package name */
    protected BigInteger f34135i;

    /* renamed from: j  reason: collision with root package name */
    protected BigInteger f34136j;

    /* renamed from: k  reason: collision with root package name */
    protected BigInteger f34137k;

    /* renamed from: l  reason: collision with root package name */
    protected s f34138l;

    /* renamed from: m  reason: collision with root package name */
    protected SecureRandom f34139m;

    private BigInteger b() {
        BigInteger a10 = d.a(this.f34138l, this.f34127a, this.f34128b);
        return this.f34131e.subtract(this.f34128b.modPow(this.f34132f, this.f34127a).multiply(a10).mod(this.f34127a)).mod(this.f34127a).modPow(this.f34133g.multiply(this.f34132f).add(this.f34129c), this.f34127a);
    }

    public BigInteger a() throws CryptoException {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        BigInteger bigInteger3 = this.f34130d;
        if (bigInteger3 == null || (bigInteger = this.f34131e) == null || (bigInteger2 = this.f34134h) == null) {
            throw new CryptoException("Impossible to compute M1: some data are missing from the previous operations (A,B,S)");
        }
        BigInteger c10 = d.c(this.f34138l, this.f34127a, bigInteger3, bigInteger, bigInteger2);
        this.f34135i = c10;
        return c10;
    }

    public BigInteger c(BigInteger bigInteger) throws CryptoException {
        BigInteger k10 = d.k(this.f34127a, bigInteger);
        this.f34131e = k10;
        this.f34133g = d.e(this.f34138l, this.f34127a, this.f34130d, k10);
        BigInteger b10 = b();
        this.f34134h = b10;
        return b10;
    }

    public BigInteger d() throws CryptoException {
        BigInteger bigInteger = this.f34134h;
        if (bigInteger == null || this.f34135i == null || this.f34136j == null) {
            throw new CryptoException("Impossible to compute Key: some data are missing from the previous operations (S,M1,M2)");
        }
        BigInteger b10 = d.b(this.f34138l, this.f34127a, bigInteger);
        this.f34137k = b10;
        return b10;
    }

    public BigInteger e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f34132f = d.f(this.f34138l, this.f34127a, bArr, bArr2, bArr3);
        BigInteger h10 = h();
        this.f34129c = h10;
        BigInteger modPow = this.f34128b.modPow(h10, this.f34127a);
        this.f34130d = modPow;
        return modPow;
    }

    public void f(BigInteger bigInteger, BigInteger bigInteger2, s sVar, SecureRandom secureRandom) {
        this.f34127a = bigInteger;
        this.f34128b = bigInteger2;
        this.f34138l = sVar;
        this.f34139m = secureRandom;
    }

    public void g(i2 i2Var, s sVar, SecureRandom secureRandom) {
        f(i2Var.b(), i2Var.a(), sVar, secureRandom);
    }

    /* access modifiers changed from: protected */
    public BigInteger h() {
        return d.g(this.f34138l, this.f34127a, this.f34128b, this.f34139m);
    }

    public boolean i(BigInteger bigInteger) throws CryptoException {
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        BigInteger bigInteger4 = this.f34130d;
        if (bigInteger4 == null || (bigInteger2 = this.f34135i) == null || (bigInteger3 = this.f34134h) == null) {
            throw new CryptoException("Impossible to compute and verify M2: some data are missing from the previous operations (A,M1,S)");
        } else if (!d.d(this.f34138l, this.f34127a, bigInteger4, bigInteger2, bigInteger3).equals(bigInteger)) {
            return false;
        } else {
            this.f34136j = bigInteger;
            return true;
        }
    }
}
