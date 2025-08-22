package org.bouncycastle.jce.spec;

import java.math.BigInteger;

public class p {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f99809a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f99810b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f99811c;

    public p(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f99809a = bigInteger;
        this.f99810b = bigInteger2;
        this.f99811c = bigInteger3;
    }

    public BigInteger a() {
        return this.f99811c;
    }

    public BigInteger b() {
        return this.f99809a;
    }

    public BigInteger c() {
        return this.f99810b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f99811c.equals(pVar.f99811c) && this.f99809a.equals(pVar.f99809a) && this.f99810b.equals(pVar.f99810b);
    }

    public int hashCode() {
        return (this.f99811c.hashCode() ^ this.f99809a.hashCode()) ^ this.f99810b.hashCode();
    }
}
