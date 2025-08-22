package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class j extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private c0 f97749a;

    private j(c0 c0Var) {
        this.f97749a = c0Var;
    }

    public j(u uVar) {
        this.f97749a = uVar;
    }

    public j(l lVar) {
        this.f97749a = null;
        this.f97749a = lVar.o();
    }

    public j(y yVar) {
        this.f97749a = yVar;
    }

    public static j J(Object obj) {
        if (obj == null || (obj instanceof j)) {
            return (j) obj;
        }
        if (obj instanceof c0) {
            return new j((c0) obj);
        }
        if (obj instanceof byte[]) {
            try {
                return new j(c0.V((byte[]) obj));
            } catch (Exception e10) {
                throw new IllegalArgumentException("unable to parse encoded data: " + e10.getMessage());
            }
        } else {
            throw new IllegalArgumentException("unknown object in getInstance()");
        }
    }

    public static j K(n0 n0Var, boolean z10) {
        return J(n0Var.m0());
    }

    public c0 L() {
        return this.f97749a;
    }

    public boolean Q() {
        return this.f97749a instanceof u;
    }

    public boolean S() {
        return this.f97749a instanceof y;
    }

    public c0 o() {
        return this.f97749a;
    }
}
