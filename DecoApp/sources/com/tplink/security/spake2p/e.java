package com.tplink.security.spake2p;

import com.tplink.security.spake2p.cipher.k;
import com.tplink.security.spake2p.cipher.l;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.generators.j0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.util.f;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final k f57511a;

    /* renamed from: b  reason: collision with root package name */
    private final BigInteger f57512b;

    /* renamed from: c  reason: collision with root package name */
    private final BigInteger f57513c;

    /* renamed from: d  reason: collision with root package name */
    private final BigInteger f57514d;

    public e(l lVar, String str, byte[] bArr, int i10) {
        this.f57511a = new k(lVar);
        s e10 = f.e();
        int e11 = e10.e() + 8;
        j0 j0Var = new j0(e10);
        j0Var.j(str.getBytes(), bArr, i10);
        byte[] a10 = ((n1) j0Var.e(e11 * 2 * 8)).a();
        byte[] bArr2 = new byte[e11];
        System.arraycopy(a10, 0, bArr2, 0, e11);
        BigInteger bigInteger = new BigInteger(h.j(bArr2), 16);
        System.arraycopy(a10, e11, bArr2, 0, e11);
        BigInteger bigInteger2 = new BigInteger(h.j(bArr2), 16);
        BigInteger y10 = c().K().y();
        this.f57512b = bigInteger.mod(y10);
        this.f57513c = bigInteger2.mod(y10);
        this.f57514d = a(y10.subtract(BigInteger.ONE));
    }

    private BigInteger a(BigInteger bigInteger) {
        BigInteger bigInteger2 = BigInteger.ZERO;
        if (bigInteger2.compareTo(bigInteger) > 0) {
            BigInteger bigInteger3 = bigInteger2;
            bigInteger2 = bigInteger;
            bigInteger = bigInteger3;
        }
        return new BigInteger(bigInteger.bitLength(), new SecureRandom()).mod(bigInteger.subtract(bigInteger2).add(BigInteger.ONE)).add(bigInteger2);
    }

    public k b() {
        return this.f57511a;
    }

    public org.bouncycastle.asn1.x9.l c() {
        return this.f57511a.a().a();
    }

    public i d() {
        return this.f57511a.a().b();
    }

    public i e() {
        return this.f57511a.a().c();
    }

    public BigInteger f() {
        return this.f57514d;
    }

    public BigInteger g() {
        return this.f57512b;
    }

    public BigInteger h() {
        return this.f57513c;
    }
}
