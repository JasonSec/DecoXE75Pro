package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.z;

public class w extends org.bouncycastle.asn1.w {

    /* renamed from: m  reason: collision with root package name */
    public static final b0 f95812m = new b0(d.L(new j2()));

    /* renamed from: n  reason: collision with root package name */
    public static final int f95813n = 1;

    /* renamed from: o  reason: collision with root package name */
    public static final int f95814o = 2;

    /* renamed from: a  reason: collision with root package name */
    private t f95815a;

    /* renamed from: b  reason: collision with root package name */
    private b0 f95816b;

    /* renamed from: c  reason: collision with root package name */
    private b0 f95817c;

    /* renamed from: d  reason: collision with root package name */
    private o f95818d;

    /* renamed from: e  reason: collision with root package name */
    private b f95819e;

    /* renamed from: f  reason: collision with root package name */
    private z f95820f;

    /* renamed from: g  reason: collision with root package name */
    private z f95821g;

    /* renamed from: h  reason: collision with root package name */
    private z f95822h;

    /* renamed from: i  reason: collision with root package name */
    private z f95823i;

    /* renamed from: j  reason: collision with root package name */
    private z f95824j;

    /* renamed from: k  reason: collision with root package name */
    private v f95825k;

    /* renamed from: l  reason: collision with root package name */
    private f0 f95826l;

    public w(int i10, b0 b0Var, b0 b0Var2) {
        this(new t((long) i10), b0Var, b0Var2);
    }

    private w(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f95815a = t.Z(d02.nextElement());
        this.f95816b = b0.K(d02.nextElement());
        this.f95817c = b0.K(d02.nextElement());
        while (d02.hasMoreElements()) {
            n0 n0Var = (n0) d02.nextElement();
            switch (n0Var.n()) {
                case 0:
                    this.f95818d = o.e0(n0Var, true);
                    break;
                case 1:
                    this.f95819e = b.L(n0Var, true);
                    break;
                case 2:
                    this.f95820f = z.a0(n0Var, true);
                    break;
                case 3:
                    this.f95821g = z.a0(n0Var, true);
                    break;
                case 4:
                    this.f95822h = z.a0(n0Var, true);
                    break;
                case 5:
                    this.f95823i = z.a0(n0Var, true);
                    break;
                case 6:
                    this.f95824j = z.a0(n0Var, true);
                    break;
                case 7:
                    this.f95825k = v.K(n0Var, true);
                    break;
                case 8:
                    this.f95826l = f0.b0(n0Var, true);
                    break;
                default:
                    throw new IllegalArgumentException("unknown tag number: " + n0Var.n());
            }
        }
    }

    private w(t tVar, b0 b0Var, b0 b0Var2) {
        this.f95815a = tVar;
        this.f95816b = b0Var;
        this.f95817c = b0Var2;
    }

    private void J(i iVar, int i10, h hVar) {
        if (hVar != null) {
            iVar.a(new n2(true, i10, hVar));
        }
    }

    public static w Q(Object obj) {
        if (obj instanceof w) {
            return (w) obj;
        }
        if (obj != null) {
            return new w(f0.a0(obj));
        }
        return null;
    }

    public v K() {
        return this.f95825k;
    }

    public o[] L() {
        f0 f0Var = this.f95826l;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        o[] oVarArr = new o[size];
        for (int i10 = 0; i10 < size; i10++) {
            oVarArr[i10] = o.L(this.f95826l.c0(i10));
        }
        return oVarArr;
    }

    public o S() {
        return this.f95818d;
    }

    public b T() {
        return this.f95819e;
    }

    public t V() {
        return this.f95815a;
    }

    public z W() {
        return this.f95821g;
    }

    public z X() {
        return this.f95824j;
    }

    public b0 Y() {
        return this.f95817c;
    }

    public b0 Z() {
        return this.f95816b;
    }

    public z a0() {
        return this.f95820f;
    }

    public z b0() {
        return this.f95823i;
    }

    public z c0() {
        return this.f95822h;
    }

    public c0 o() {
        i iVar = new i(12);
        iVar.a(this.f95815a);
        iVar.a(this.f95816b);
        iVar.a(this.f95817c);
        J(iVar, 0, this.f95818d);
        J(iVar, 1, this.f95819e);
        J(iVar, 2, this.f95820f);
        J(iVar, 3, this.f95821g);
        J(iVar, 4, this.f95822h);
        J(iVar, 5, this.f95823i);
        J(iVar, 6, this.f95824j);
        J(iVar, 7, this.f95825k);
        J(iVar, 8, this.f95826l);
        return new j2(iVar);
    }
}
