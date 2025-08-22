package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class r extends n {

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f51129c;

    public r(BigInteger bigInteger, q qVar) {
        super(true, qVar);
        this.f51129c = bigInteger;
    }

    public boolean equals(Object obj) {
        return (obj instanceof r) && ((r) obj).g().equals(this.f51129c) && super.equals(obj);
    }

    public BigInteger g() {
        return this.f51129c;
    }

    public int hashCode() {
        return this.f51129c.hashCode() ^ super.hashCode();
    }
}
