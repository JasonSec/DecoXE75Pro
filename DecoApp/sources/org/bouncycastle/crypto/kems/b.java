package org.bouncycastle.crypto.kems;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.m1;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.q;
import org.bouncycastle.crypto.w;

public class b implements w {

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f50496d = BigInteger.valueOf(0);

    /* renamed from: e  reason: collision with root package name */
    private static final BigInteger f50497e = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private q f50498a;

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f50499b;

    /* renamed from: c  reason: collision with root package name */
    private e2 f50500c;

    public b(q qVar, SecureRandom secureRandom) {
        this.f50498a = qVar;
        this.f50499b = secureRandom;
    }

    public void a(k kVar) throws IllegalArgumentException {
        if (kVar instanceof e2) {
            this.f50500c = (e2) kVar;
            return;
        }
        throw new IllegalArgumentException("RSA key required");
    }

    public k b(byte[] bArr, int i10, int i11) throws IllegalArgumentException {
        if (!this.f50500c.e()) {
            BigInteger g10 = this.f50500c.g();
            BigInteger f10 = this.f50500c.f();
            BigInteger g11 = org.bouncycastle.util.b.g(f50496d, g10.subtract(f50497e), this.f50499b);
            byte[] b10 = org.bouncycastle.util.b.b((g10.bitLength() + 7) / 8, g11.modPow(f10, g10));
            System.arraycopy(b10, 0, bArr, i10, b10.length);
            return f(g10, g11, i11);
        }
        throw new IllegalArgumentException("Public key required for encryption");
    }

    public k c(byte[] bArr, int i10, int i11, int i12) throws IllegalArgumentException {
        if (this.f50500c.e()) {
            BigInteger g10 = this.f50500c.g();
            BigInteger f10 = this.f50500c.f();
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return f(g10, new BigInteger(1, bArr2).modPow(f10, g10), i12);
        }
        throw new IllegalArgumentException("Private key required for decryption");
    }

    public k d(byte[] bArr, int i10) {
        return c(bArr, 0, bArr.length, i10);
    }

    public k e(byte[] bArr, int i10) {
        return b(bArr, 0, i10);
    }

    /* access modifiers changed from: protected */
    public n1 f(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.f50498a.a(new m1(org.bouncycastle.util.b.b((bigInteger.bitLength() + 7) / 8, bigInteger2), (byte[]) null));
        byte[] bArr = new byte[i10];
        this.f50498a.b(bArr, 0, i10);
        return new n1(bArr);
    }
}
