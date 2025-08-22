package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i2;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;

public class h extends w {

    /* renamed from: f  reason: collision with root package name */
    public static final y f96462f;

    /* renamed from: g  reason: collision with root package name */
    public static final y f96463g;

    /* renamed from: h  reason: collision with root package name */
    public static final y f96464h;

    /* renamed from: i  reason: collision with root package name */
    public static final y f96465i;

    /* renamed from: j  reason: collision with root package name */
    public static final y f96466j;

    /* renamed from: k  reason: collision with root package name */
    public static final y f96467k;

    /* renamed from: l  reason: collision with root package name */
    public static final y f96468l;

    /* renamed from: m  reason: collision with root package name */
    public static final y f96469m;

    /* renamed from: n  reason: collision with root package name */
    public static final y f96470n;

    /* renamed from: o  reason: collision with root package name */
    public static final y f96471o;

    /* renamed from: p  reason: collision with root package name */
    public static final y f96472p;

    /* renamed from: q  reason: collision with root package name */
    public static final y f96473q;

    /* renamed from: r  reason: collision with root package name */
    public static final y f96474r;

    /* renamed from: s  reason: collision with root package name */
    public static final y f96475s;

    /* renamed from: t  reason: collision with root package name */
    public static final y f96476t;

    /* renamed from: u  reason: collision with root package name */
    public static final y f96477u;

    /* renamed from: v  reason: collision with root package name */
    public static final y f96478v;

    /* renamed from: w  reason: collision with root package name */
    public static final y f96479w;

    /* renamed from: x  reason: collision with root package name */
    public static final y f96480x;

    /* renamed from: a  reason: collision with root package name */
    private f f96481a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f96482b;

    /* renamed from: c  reason: collision with root package name */
    private f0 f96483c;

    /* renamed from: d  reason: collision with root package name */
    private String f96484d;

    /* renamed from: e  reason: collision with root package name */
    private z f96485e;

    static {
        StringBuilder sb2 = new StringBuilder();
        y yVar = f.f96454d;
        sb2.append(yVar);
        sb2.append(".1");
        f96462f = new y(sb2.toString());
        f96463g = new y(yVar + ".2");
        f96464h = new y(yVar + ".3");
        f96465i = new y(yVar + ".4");
        f96466j = new y(yVar + ".5");
        f96467k = new y(yVar + ".6");
        f96468l = new y(yVar + ".7");
        f96469m = new y(yVar + ".8");
        f96470n = new y(yVar + ".9");
        f96471o = new y(yVar + ".10");
        f96472p = new y(yVar + ".11");
        f96473q = new y(yVar + ".12");
        f96474r = new y(yVar + ".13");
        f96475s = new y(yVar + ".14");
        f96476t = new y(yVar + ".15");
        f96477u = new y(yVar + ".16");
        f96478v = new y(yVar + ".17");
        f96479w = new y(yVar + ".18");
        f96480x = new y(yVar + ".19");
    }

    private h(f0 f0Var) {
        if (f0Var.size() <= 5) {
            Enumeration d02 = f0Var.d0();
            org.bouncycastle.asn1.h hVar = (org.bouncycastle.asn1.h) d02.nextElement();
            if (hVar instanceof n0) {
                n0 n0Var = (n0) hVar;
                if (n0Var.n() == 0) {
                    this.f96481a = f.K(n0Var, true);
                    hVar = (org.bouncycastle.asn1.h) d02.nextElement();
                } else {
                    throw new IllegalArgumentException("Bad tag number: " + n0Var.n());
                }
            }
            this.f96482b = f0.a0(hVar);
            if (d02.hasMoreElements()) {
                org.bouncycastle.asn1.h hVar2 = (org.bouncycastle.asn1.h) d02.nextElement();
                if (hVar2 instanceof f0) {
                    this.f96483c = f0.a0(hVar2);
                } else if (hVar2 instanceof d0) {
                    this.f96484d = d0.Z(hVar2).getString();
                } else if (hVar2 instanceof z) {
                    this.f96485e = z.Z(hVar2);
                } else {
                    throw new IllegalArgumentException("Bad object encountered: " + hVar2.getClass());
                }
            }
            if (d02.hasMoreElements()) {
                org.bouncycastle.asn1.h hVar3 = (org.bouncycastle.asn1.h) d02.nextElement();
                if (hVar3 instanceof d0) {
                    this.f96484d = d0.Z(hVar3).getString();
                } else if (hVar3 instanceof f2) {
                    this.f96485e = (f2) hVar3;
                } else {
                    throw new IllegalArgumentException("Bad object encountered: " + hVar3.getClass());
                }
            }
            if (d02.hasMoreElements()) {
                org.bouncycastle.asn1.h hVar4 = (org.bouncycastle.asn1.h) d02.nextElement();
                if (hVar4 instanceof f2) {
                    this.f96485e = (f2) hVar4;
                    return;
                }
                throw new IllegalArgumentException("Bad object encountered: " + hVar4.getClass());
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public h(f fVar, b[] bVarArr, y[] yVarArr, String str, z zVar) {
        this.f96481a = fVar;
        this.f96482b = new j2((org.bouncycastle.asn1.h[]) bVarArr);
        if (yVarArr != null) {
            this.f96483c = new j2((org.bouncycastle.asn1.h[]) yVarArr);
        }
        this.f96484d = str;
        this.f96485e = zVar;
    }

    public static h K(Object obj) {
        if (obj == null || (obj instanceof h)) {
            return (h) obj;
        }
        if (obj instanceof f0) {
            return new h((f0) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public z J() {
        return this.f96485e;
    }

    public f L() {
        return this.f96481a;
    }

    public b[] Q() {
        b[] bVarArr = new b[this.f96482b.size()];
        Enumeration d02 = this.f96482b.d0();
        int i10 = 0;
        while (d02.hasMoreElements()) {
            bVarArr[i10] = b.J(d02.nextElement());
            i10++;
        }
        return bVarArr;
    }

    public y[] S() {
        f0 f0Var = this.f96483c;
        int i10 = 0;
        if (f0Var == null) {
            return new y[0];
        }
        y[] yVarArr = new y[f0Var.size()];
        Enumeration d02 = this.f96483c.d0();
        while (d02.hasMoreElements()) {
            yVarArr[i10] = y.e0(d02.nextElement());
            i10++;
        }
        return yVarArr;
    }

    public String T() {
        return this.f96484d;
    }

    public c0 o() {
        i iVar = new i(5);
        f fVar = this.f96481a;
        if (fVar != null) {
            iVar.a(new n2(true, 0, (org.bouncycastle.asn1.h) fVar));
        }
        iVar.a(this.f96482b);
        f0 f0Var = this.f96483c;
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        if (this.f96484d != null) {
            iVar.a(new i2(this.f96484d, true));
        }
        z zVar = this.f96485e;
        if (zVar != null) {
            iVar.a(zVar);
        }
        return new j2(iVar);
    }
}
