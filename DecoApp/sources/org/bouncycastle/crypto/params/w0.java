package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class w0 extends u0 {

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f51169c;

    public w0(BigInteger bigInteger, v0 v0Var) {
        super(true, v0Var);
        this.f51169c = bigInteger;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof w0) && ((w0) obj).g().equals(this.f51169c)) {
            return super.equals(obj);
        }
        return false;
    }

    public BigInteger g() {
        return this.f51169c;
    }

    public int hashCode() {
        return g().hashCode();
    }
}
