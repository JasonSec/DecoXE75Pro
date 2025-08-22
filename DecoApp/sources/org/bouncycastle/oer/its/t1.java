package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class t1 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100808c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100809d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100810e = 3;

    /* renamed from: f  reason: collision with root package name */
    private static final int f100811f = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f100812a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100813b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100814a;

        /* renamed from: b  reason: collision with root package name */
        private h f100815b;

        public t1 a() {
            return new t1(this.f100814a, this.f100815b);
        }

        public a b(s sVar) {
            this.f100814a = 1;
            this.f100815b = sVar;
            return this;
        }

        public a c(t tVar) {
            this.f100814a = 3;
            this.f100815b = tVar;
            return this;
        }

        public a d(s sVar) {
            this.f100814a = 0;
            this.f100815b = sVar;
            return this;
        }
    }

    public t1(int i10, h hVar) {
        this.f100812a = i10;
        this.f100813b = hVar;
    }

    public static a J() {
        return new a();
    }

    public static t1 L(Object obj) {
        h hVar;
        if (obj instanceof t1) {
            return (t1) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0 || n10 == 1) {
            hVar = s.K(k02.m0());
        } else if (n10 == 2) {
            hVar = z.Z(k02.m0());
        } else if (n10 == 3) {
            hVar = t.J(k02.m0());
        } else {
            throw new IllegalStateException("unknown choice " + k02.n());
        }
        return new t1(k02.n(), hVar);
    }

    public int K() {
        return this.f100812a;
    }

    public h Q() {
        return this.f100813b;
    }

    public c0 o() {
        return new n2(this.f100812a, this.f100813b);
    }
}
