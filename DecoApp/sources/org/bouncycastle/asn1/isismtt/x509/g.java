package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i2;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.h0;

public class g extends w {

    /* renamed from: a  reason: collision with root package name */
    private String f96458a;

    /* renamed from: b  reason: collision with root package name */
    private b f96459b;

    /* renamed from: c  reason: collision with root package name */
    private b0 f96460c;

    /* renamed from: d  reason: collision with root package name */
    private h0 f96461d;

    public g(String str, b bVar, b0 b0Var) {
        this.f96458a = str;
        this.f96459b = bVar;
        this.f96460c = b0Var;
        this.f96461d = null;
    }

    public g(String str, b bVar, h0 h0Var) {
        this.f96458a = str;
        this.f96459b = bVar;
        this.f96460c = null;
        this.f96461d = h0Var;
    }

    private g(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 3) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            n0 k02 = n0.k0(d02.nextElement());
            int n10 = k02.n();
            if (n10 == 1) {
                this.f96458a = d0.a0(k02, true).getString();
            } else if (n10 == 2) {
                this.f96459b = b.K(k02, true);
            } else if (n10 == 3) {
                c0 m02 = k02.m0();
                if (m02 instanceof n0) {
                    this.f96460c = b0.K(m02);
                } else {
                    this.f96461d = h0.J(m02);
                }
            } else {
                throw new IllegalArgumentException("Bad tag number: " + k02.n());
            }
        }
    }

    public static g L(Object obj) {
        if (obj == null || (obj instanceof g)) {
            return (g) obj;
        }
        if (obj instanceof f0) {
            return new g((f0) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public h0 J() {
        return this.f96461d;
    }

    public String K() {
        return this.f96458a;
    }

    public b0 Q() {
        return this.f96460c;
    }

    public b S() {
        return this.f96459b;
    }

    public c0 o() {
        i iVar = new i(3);
        if (this.f96458a != null) {
            iVar.a(new n2(true, 1, (h) new i2(this.f96458a, true)));
        }
        b bVar = this.f96459b;
        if (bVar != null) {
            iVar.a(new n2(true, 2, (h) bVar));
        }
        b0 b0Var = this.f96460c;
        if (b0Var != null) {
            iVar.a(new n2(true, 3, (h) b0Var));
        } else {
            iVar.a(new n2(true, 3, (h) this.f96461d));
        }
        return new j2(iVar);
    }
}
