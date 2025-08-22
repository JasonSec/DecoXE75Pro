package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class j extends g {

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f51051c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f51052d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f51053e;

    public j(h hVar, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        super(false, hVar);
        this.f51051c = bigInteger;
        this.f51052d = bigInteger2;
        this.f51053e = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return jVar.g().equals(this.f51051c) && jVar.h().equals(this.f51052d) && jVar.i().equals(this.f51053e) && super.equals(obj);
    }

    public BigInteger g() {
        return this.f51051c;
    }

    public BigInteger h() {
        return this.f51052d;
    }

    public int hashCode() {
        return ((this.f51051c.hashCode() ^ this.f51052d.hashCode()) ^ this.f51053e.hashCode()) ^ super.hashCode();
    }

    public BigInteger i() {
        return this.f51053e;
    }
}
