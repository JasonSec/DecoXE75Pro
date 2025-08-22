package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class k2 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100724c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100725d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100726e = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f100727a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100728b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100729a;

        /* renamed from: b  reason: collision with root package name */
        private h f100730b;

        public k2 a() {
            return new k2(this.f100729a, this.f100730b);
        }

        public a b(byte[] bArr) {
            this.f100730b = new f2(bArr);
            this.f100729a = 2;
            return this;
        }

        public a c(e1 e1Var) {
            this.f100730b = e1Var;
            this.f100729a = 0;
            return this;
        }

        public a d(q qVar) {
            this.f100730b = qVar;
            this.f100729a = 1;
            return this;
        }

        public a e(int i10) {
            this.f100729a = i10;
            return this;
        }

        public a f(h hVar) {
            this.f100730b = hVar;
            return this;
        }
    }

    public k2(int i10, h hVar) {
        this.f100727a = i10;
        this.f100728b = hVar;
    }

    public static a J() {
        return new a();
    }

    public static k2 L(Object obj) {
        a e10;
        h Q;
        if (obj instanceof k2) {
            return (k2) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0) {
            e10 = new a().e(0);
            Q = e1.Q(k02.m0());
        } else if (n10 == 1) {
            e10 = new a().e(1);
            Q = q.Q(k02.m0());
        } else if (n10 == 2) {
            return new k2(2, z.Z(k02.k()));
        } else {
            throw new IllegalArgumentException("unhandled tag " + k02.n());
        }
        return e10.f(Q).a();
    }

    public int K() {
        return this.f100727a;
    }

    public h Q() {
        return this.f100728b;
    }

    public c0 o() {
        return new n2(this.f100727a, this.f100728b);
    }
}
