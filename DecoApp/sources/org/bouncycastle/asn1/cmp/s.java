package org.bouncycastle.asn1.cmp;

import gn.d;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.pkcs.e;
import org.bouncycastle.asn1.w;

public class s extends w implements g {
    public static final int A = 24;
    public static final int B = 25;
    public static final int C = 26;

    /* renamed from: c  reason: collision with root package name */
    public static final int f95761c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f95762d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f95763e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f95764f = 3;

    /* renamed from: g  reason: collision with root package name */
    public static final int f95765g = 4;

    /* renamed from: h  reason: collision with root package name */
    public static final int f95766h = 5;

    /* renamed from: i  reason: collision with root package name */
    public static final int f95767i = 6;

    /* renamed from: j  reason: collision with root package name */
    public static final int f95768j = 7;

    /* renamed from: k  reason: collision with root package name */
    public static final int f95769k = 8;

    /* renamed from: l  reason: collision with root package name */
    public static final int f95770l = 9;

    /* renamed from: m  reason: collision with root package name */
    public static final int f95771m = 10;

    /* renamed from: n  reason: collision with root package name */
    public static final int f95772n = 11;

    /* renamed from: o  reason: collision with root package name */
    public static final int f95773o = 12;

    /* renamed from: p  reason: collision with root package name */
    public static final int f95774p = 13;

    /* renamed from: q  reason: collision with root package name */
    public static final int f95775q = 14;

    /* renamed from: r  reason: collision with root package name */
    public static final int f95776r = 15;

    /* renamed from: s  reason: collision with root package name */
    public static final int f95777s = 16;

    /* renamed from: t  reason: collision with root package name */
    public static final int f95778t = 17;

    /* renamed from: u  reason: collision with root package name */
    public static final int f95779u = 18;

    /* renamed from: v  reason: collision with root package name */
    public static final int f95780v = 19;

    /* renamed from: w  reason: collision with root package name */
    public static final int f95781w = 20;

    /* renamed from: x  reason: collision with root package name */
    public static final int f95782x = 21;

    /* renamed from: y  reason: collision with root package name */
    public static final int f95783y = 22;

    /* renamed from: z  reason: collision with root package name */
    public static final int f95784z = 23;

    /* renamed from: a  reason: collision with root package name */
    private int f95785a;

    /* renamed from: b  reason: collision with root package name */
    private h f95786b;

    public s(int i10, h hVar) {
        this.f95785a = i10;
        this.f95786b = J(i10, hVar);
    }

    private s(n0 n0Var) {
        int n10 = n0Var.n();
        this.f95785a = n10;
        this.f95786b = J(n10, n0Var.m0());
    }

    private static h J(int i10, h hVar) {
        switch (i10) {
            case 0:
                return d.J(hVar);
            case 1:
                return g.K(hVar);
            case 2:
                return d.J(hVar);
            case 3:
                return g.K(hVar);
            case 4:
                return e.K(hVar);
            case 5:
                return c0.J(hVar);
            case 6:
                return d0.J(hVar);
            case 7:
                return d.J(hVar);
            case 8:
                return g.K(hVar);
            case 9:
                return d.J(hVar);
            case 10:
                return p.L(hVar);
            case 11:
                return l0.J(hVar);
            case 12:
                return j0.L(hVar);
            case 13:
                return d.J(hVar);
            case 14:
                return g.K(hVar);
            case 15:
                return a.J(hVar);
            case 16:
                return b.J(hVar);
            case 17:
                return h0.Q(hVar);
            case 18:
                return d.K(hVar);
            case 19:
                return t.J(hVar);
            case 20:
                return z.J(hVar);
            case 21:
                return m.J(hVar);
            case 22:
                return n.J(hVar);
            case 23:
                return l.Q(hVar);
            case 24:
                return e.J(hVar);
            case 25:
                return f0.L(hVar);
            case 26:
                return e0.L(hVar);
            default:
                throw new IllegalArgumentException("unknown tag number: " + i10);
        }
    }

    public static s L(Object obj) {
        if (obj == null || (obj instanceof s)) {
            return (s) obj;
        }
        if (obj instanceof n0) {
            return new s((n0) obj);
        }
        throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public h K() {
        return this.f95786b;
    }

    public int Q() {
        return this.f95785a;
    }

    public c0 o() {
        return new n2(true, this.f95785a, this.f95786b);
    }
}
