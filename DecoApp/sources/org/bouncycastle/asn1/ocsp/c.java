package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.w;

public class c extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private int f96634a;

    /* renamed from: b  reason: collision with root package name */
    private h f96635b;

    public c() {
        this.f96634a = 0;
        this.f96635b = d2.f96091b;
    }

    public c(int i10, h hVar) {
        this.f96634a = i10;
        this.f96635b = hVar;
    }

    private c(n0 n0Var) {
        h hVar;
        int n10 = n0Var.n();
        if (n10 != 0) {
            if (n10 == 1) {
                hVar = m.K(n0Var, false);
                this.f96635b = hVar;
                this.f96634a = n10;
            } else if (n10 != 2) {
                throw new IllegalArgumentException("Unknown tag encountered: " + v0.m(n0Var));
            }
        }
        hVar = u.a0(n0Var, false);
        this.f96635b = hVar;
        this.f96634a = n10;
    }

    public c(m mVar) {
        this.f96634a = 1;
        this.f96635b = mVar;
    }

    public static c J(Object obj) {
        if (obj == null || (obj instanceof c)) {
            return (c) obj;
        }
        if (obj instanceof n0) {
            return new c((n0) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public static c K(n0 n0Var, boolean z10) {
        return J(n0Var.m0());
    }

    public h L() {
        return this.f96635b;
    }

    public int n() {
        return this.f96634a;
    }

    public c0 o() {
        return new n2(false, this.f96634a, this.f96635b);
    }
}
