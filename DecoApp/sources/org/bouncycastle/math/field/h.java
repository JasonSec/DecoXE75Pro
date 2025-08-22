package org.bouncycastle.math.field;

import java.math.BigInteger;

class h implements b {

    /* renamed from: a  reason: collision with root package name */
    protected final BigInteger f100422a;

    h(BigInteger bigInteger) {
        this.f100422a = bigInteger;
    }

    public int b() {
        return 1;
    }

    public BigInteger c() {
        return this.f100422a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        return this.f100422a.equals(((h) obj).f100422a);
    }

    public int hashCode() {
        return this.f100422a.hashCode();
    }
}
