package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.util.b;

public class l extends w {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f97366a;

    public l(BigInteger bigInteger) {
        if (b.f102378a.compareTo(bigInteger) <= 0) {
            this.f97366a = bigInteger;
            return;
        }
        throw new IllegalArgumentException("Invalid CRL number : not in (0..MAX)");
    }

    public static l K(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(t.Z(obj).c0());
        }
        return null;
    }

    public BigInteger J() {
        return this.f97366a;
    }

    public c0 o() {
        return new t(this.f97366a);
    }

    public String toString() {
        return "CRLNumber: " + J();
    }
}
