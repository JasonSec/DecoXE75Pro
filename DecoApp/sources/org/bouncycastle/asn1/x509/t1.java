package org.bouncycastle.asn1.x509;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;

public class t1 {
    public static final y A = new y("1.3.6.1.5.5.7.1.11");
    public static final y B = new y("1.3.6.1.5.5.7.1.12");
    public static final y C = new y("1.3.6.1.5.5.7.1.2");
    public static final y D = new y("1.3.6.1.5.5.7.1.3");
    public static final y E = new y("1.3.6.1.5.5.7.1.4");
    public static final y F = new y("2.5.29.56");
    public static final y G = new y("2.5.29.55");

    /* renamed from: c  reason: collision with root package name */
    public static final y f97516c = new y("2.5.29.9");

    /* renamed from: d  reason: collision with root package name */
    public static final y f97517d = new y("2.5.29.14");

    /* renamed from: e  reason: collision with root package name */
    public static final y f97518e = new y("2.5.29.15");

    /* renamed from: f  reason: collision with root package name */
    public static final y f97519f = new y("2.5.29.16");

    /* renamed from: g  reason: collision with root package name */
    public static final y f97520g = new y("2.5.29.17");

    /* renamed from: h  reason: collision with root package name */
    public static final y f97521h = new y("2.5.29.18");

    /* renamed from: i  reason: collision with root package name */
    public static final y f97522i = new y("2.5.29.19");

    /* renamed from: j  reason: collision with root package name */
    public static final y f97523j = new y("2.5.29.20");

    /* renamed from: k  reason: collision with root package name */
    public static final y f97524k = new y("2.5.29.21");

    /* renamed from: l  reason: collision with root package name */
    public static final y f97525l = new y("2.5.29.23");

    /* renamed from: m  reason: collision with root package name */
    public static final y f97526m = new y("2.5.29.24");

    /* renamed from: n  reason: collision with root package name */
    public static final y f97527n = new y("2.5.29.27");

    /* renamed from: o  reason: collision with root package name */
    public static final y f97528o = new y("2.5.29.28");

    /* renamed from: p  reason: collision with root package name */
    public static final y f97529p = new y("2.5.29.29");

    /* renamed from: q  reason: collision with root package name */
    public static final y f97530q = new y("2.5.29.30");

    /* renamed from: r  reason: collision with root package name */
    public static final y f97531r = new y("2.5.29.31");

    /* renamed from: s  reason: collision with root package name */
    public static final y f97532s = new y("2.5.29.32");

    /* renamed from: t  reason: collision with root package name */
    public static final y f97533t = new y("2.5.29.33");

    /* renamed from: u  reason: collision with root package name */
    public static final y f97534u = new y("2.5.29.35");

    /* renamed from: v  reason: collision with root package name */
    public static final y f97535v = new y("2.5.29.36");

    /* renamed from: w  reason: collision with root package name */
    public static final y f97536w = new y("2.5.29.37");

    /* renamed from: x  reason: collision with root package name */
    public static final y f97537x = new y("2.5.29.46");

    /* renamed from: y  reason: collision with root package name */
    public static final y f97538y = new y("2.5.29.54");

    /* renamed from: z  reason: collision with root package name */
    public static final y f97539z = new y("1.3.6.1.5.5.7.1.1");

    /* renamed from: a  reason: collision with root package name */
    boolean f97540a;

    /* renamed from: b  reason: collision with root package name */
    z f97541b;

    public t1(f fVar, z zVar) {
        this.f97540a = fVar.d0();
        this.f97541b = zVar;
    }

    public t1(boolean z10, z zVar) {
        this.f97540a = z10;
        this.f97541b = zVar;
    }

    public static c0 a(t1 t1Var) throws IllegalArgumentException {
        try {
            return c0.V(t1Var.c().b0());
        } catch (IOException e10) {
            throw new IllegalArgumentException("can't convert extension: " + e10);
        }
    }

    public h b() {
        return a(this);
    }

    public z c() {
        return this.f97541b;
    }

    public boolean d() {
        return this.f97540a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return t1Var.c().T(c()) && t1Var.d() == d();
    }

    public int hashCode() {
        return d() ? c().hashCode() : ~c().hashCode();
    }
}
