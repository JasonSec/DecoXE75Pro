package org.bouncycastle.dvcs;

import org.bouncycastle.asn1.x509.t;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private final t f67755a;

    public k(t tVar) {
        this.f67755a = tVar;
    }

    public t a() {
        return this.f67755a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            return this.f67755a.equals(((k) obj).f67755a);
        }
        return false;
    }

    public int hashCode() {
        return this.f67755a.hashCode();
    }
}
