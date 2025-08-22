package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class i extends g {

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f51041c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f51042d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f51043e;

    /* renamed from: f  reason: collision with root package name */
    private BigInteger f51044f;

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f51045g;

    /* renamed from: h  reason: collision with root package name */
    private j f51046h;

    public i(h hVar, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
        super(true, hVar);
        this.f51041c = bigInteger;
        this.f51042d = bigInteger2;
        this.f51043e = bigInteger3;
        this.f51044f = bigInteger4;
        this.f51045g = bigInteger5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return iVar.h().equals(this.f51041c) && iVar.i().equals(this.f51042d) && iVar.j().equals(this.f51043e) && iVar.k().equals(this.f51044f) && iVar.l().equals(this.f51045g) && super.equals(obj);
    }

    public j g() {
        return this.f51046h;
    }

    public BigInteger h() {
        return this.f51041c;
    }

    public int hashCode() {
        return ((((this.f51041c.hashCode() ^ this.f51042d.hashCode()) ^ this.f51043e.hashCode()) ^ this.f51044f.hashCode()) ^ this.f51045g.hashCode()) ^ super.hashCode();
    }

    public BigInteger i() {
        return this.f51042d;
    }

    public BigInteger j() {
        return this.f51043e;
    }

    public BigInteger k() {
        return this.f51044f;
    }

    public BigInteger l() {
        return this.f51045g;
    }

    public void m(j jVar) {
        this.f51046h = jVar;
    }
}
