package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class c0 extends w implements s {

    /* renamed from: a  reason: collision with root package name */
    private t f96742a;

    /* renamed from: b  reason: collision with root package name */
    private h0 f96743b;

    /* renamed from: c  reason: collision with root package name */
    private g f96744c;

    /* renamed from: d  reason: collision with root package name */
    private h0 f96745d;

    /* renamed from: e  reason: collision with root package name */
    private h0 f96746e;

    /* renamed from: f  reason: collision with root package name */
    private h0 f96747f;

    public c0(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96742a = (t) d02.nextElement();
        this.f96743b = (h0) d02.nextElement();
        this.f96744c = g.L(d02.nextElement());
        while (d02.hasMoreElements()) {
            org.bouncycastle.asn1.c0 c0Var = (org.bouncycastle.asn1.c0) d02.nextElement();
            if (c0Var instanceof n0) {
                n0 n0Var = (n0) c0Var;
                int n10 = n0Var.n();
                if (n10 == 0) {
                    this.f96745d = h0.a0(n0Var, false);
                } else if (n10 == 1) {
                    this.f96746e = h0.a0(n0Var, false);
                } else {
                    throw new IllegalArgumentException("unknown tag value " + n0Var.n());
                }
            } else {
                this.f96747f = (h0) c0Var;
            }
        }
    }

    public c0(t tVar, h0 h0Var, g gVar, h0 h0Var2, h0 h0Var3, h0 h0Var4) {
        this.f96742a = tVar;
        this.f96743b = h0Var;
        this.f96744c = gVar;
        this.f96745d = h0Var2;
        this.f96746e = h0Var3;
        this.f96747f = h0Var4;
    }

    public static c0 S(Object obj) {
        if (obj instanceof c0) {
            return (c0) obj;
        }
        if (obj != null) {
            return new c0(f0.a0(obj));
        }
        return null;
    }

    public h0 J() {
        return this.f96746e;
    }

    public h0 K() {
        return this.f96745d;
    }

    public g L() {
        return this.f96744c;
    }

    public h0 Q() {
        return this.f96743b;
    }

    public h0 T() {
        return this.f96747f;
    }

    public t V() {
        return this.f96742a;
    }

    public org.bouncycastle.asn1.c0 o() {
        i iVar = new i(6);
        iVar.a(this.f96742a);
        iVar.a(this.f96743b);
        iVar.a(this.f96744c);
        h0 h0Var = this.f96745d;
        if (h0Var != null) {
            iVar.a(new n2(false, 0, (h) h0Var));
        }
        h0 h0Var2 = this.f96746e;
        if (h0Var2 != null) {
            iVar.a(new n2(false, 1, (h) h0Var2));
        }
        iVar.a(this.f96747f);
        return new i1(iVar);
    }
}
