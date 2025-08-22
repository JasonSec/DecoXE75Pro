package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class u extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f87749c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f87750d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f87751e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f87752f = 3;

    /* renamed from: a  reason: collision with root package name */
    private int f87753a;

    /* renamed from: b  reason: collision with root package name */
    private h f87754b;

    public u() {
        this.f87753a = 0;
        this.f87754b = d2.f96091b;
    }

    public u(int i10, r rVar) {
        this.f87753a = i10;
        this.f87754b = rVar;
    }

    public u(s sVar) {
        this.f87753a = 1;
        this.f87754b = sVar;
    }

    private u(n0 n0Var) {
        h hVar;
        int n10 = n0Var.n();
        this.f87753a = n10;
        if (n10 == 0) {
            hVar = d2.f96091b;
        } else if (n10 == 1) {
            hVar = s.L(n0Var, false);
        } else if (n10 == 2 || n10 == 3) {
            hVar = r.K(n0Var, true);
        } else {
            throw new IllegalArgumentException("unknown tag: " + this.f87753a);
        }
        this.f87754b = hVar;
    }

    public static u J(Object obj) {
        if (obj == null || (obj instanceof u)) {
            return (u) obj;
        }
        if (obj instanceof n0) {
            return new u((n0) obj);
        }
        throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public h K() {
        return this.f87754b;
    }

    public int L() {
        return this.f87753a;
    }

    public c0 o() {
        return new n2(false, this.f87753a, this.f87754b);
    }
}
