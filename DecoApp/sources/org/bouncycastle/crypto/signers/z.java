package org.bouncycastle.crypto.signers;

import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.util.a;

public class z implements b {

    /* renamed from: a  reason: collision with root package name */
    public static final z f67686a = new z();

    public BigInteger[] a(BigInteger bigInteger, byte[] bArr) throws IOException {
        f0 f0Var = (f0) c0.V(bArr);
        if (f0Var.size() == 2) {
            BigInteger d10 = d(bigInteger, f0Var, 0);
            BigInteger d11 = d(bigInteger, f0Var, 1);
            if (a.g(b(bigInteger, d10, d11), bArr)) {
                return new BigInteger[]{d10, d11};
            }
        }
        throw new IllegalArgumentException("Malformed signature");
    }

    public byte[] b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) throws IOException {
        i iVar = new i();
        e(bigInteger, iVar, bigInteger2);
        e(bigInteger, iVar, bigInteger3);
        return new j2(iVar).G(j.f96487a);
    }

    /* access modifiers changed from: protected */
    public BigInteger c(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger2.signum() >= 0 && (bigInteger == null || bigInteger2.compareTo(bigInteger) < 0)) {
            return bigInteger2;
        }
        throw new IllegalArgumentException("Value out of range");
    }

    /* access modifiers changed from: protected */
    public BigInteger d(BigInteger bigInteger, f0 f0Var, int i10) {
        return c(bigInteger, ((t) f0Var.c0(i10)).c0());
    }

    /* access modifiers changed from: protected */
    public void e(BigInteger bigInteger, i iVar, BigInteger bigInteger2) {
        iVar.a(new t(c(bigInteger, bigInteger2)));
    }
}
