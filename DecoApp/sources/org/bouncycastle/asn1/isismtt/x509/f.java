package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import nn.a;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.b;
import org.bouncycastle.asn1.y;

public class f extends w {

    /* renamed from: d  reason: collision with root package name */
    public static final y f96454d = new y(a.f93250o + ".1");

    /* renamed from: a  reason: collision with root package name */
    private y f96455a;

    /* renamed from: b  reason: collision with root package name */
    private String f96456b;

    /* renamed from: c  reason: collision with root package name */
    private b f96457c;

    private f(f0 f0Var) {
        if (f0Var.size() <= 3) {
            Enumeration d02 = f0Var.d0();
            if (d02.hasMoreElements()) {
                h hVar = (h) d02.nextElement();
                if (hVar instanceof y) {
                    this.f96455a = (y) hVar;
                } else if (hVar instanceof r) {
                    this.f96456b = r.Z(hVar).getString();
                } else if (hVar instanceof k0) {
                    this.f96457c = b.J(hVar);
                } else {
                    throw new IllegalArgumentException("Bad object encountered: " + hVar.getClass());
                }
            }
            if (d02.hasMoreElements()) {
                h hVar2 = (h) d02.nextElement();
                if (hVar2 instanceof r) {
                    this.f96456b = r.Z(hVar2).getString();
                } else if (hVar2 instanceof k0) {
                    this.f96457c = b.J(hVar2);
                } else {
                    throw new IllegalArgumentException("Bad object encountered: " + hVar2.getClass());
                }
            }
            if (d02.hasMoreElements()) {
                h hVar3 = (h) d02.nextElement();
                if (hVar3 instanceof k0) {
                    this.f96457c = b.J(hVar3);
                    return;
                }
                throw new IllegalArgumentException("Bad object encountered: " + hVar3.getClass());
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public f(y yVar, String str, b bVar) {
        this.f96455a = yVar;
        this.f96456b = str;
        this.f96457c = bVar;
    }

    public static f J(Object obj) {
        if (obj == null || (obj instanceof f)) {
            return (f) obj;
        }
        if (obj instanceof f0) {
            return new f((f0) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static f K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public y L() {
        return this.f96455a;
    }

    public b Q() {
        return this.f96457c;
    }

    public String S() {
        return this.f96456b;
    }

    public c0 o() {
        i iVar = new i(3);
        y yVar = this.f96455a;
        if (yVar != null) {
            iVar.a(yVar);
        }
        if (this.f96456b != null) {
            iVar.a(new c2(this.f96456b, true));
        }
        b bVar = this.f96457c;
        if (bVar != null) {
            iVar.a(bVar);
        }
        return new j2(iVar);
    }
}
