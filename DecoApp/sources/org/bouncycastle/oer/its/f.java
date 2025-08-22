package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.oer.d;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private final t f100658a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100659b;

    /* renamed from: c  reason: collision with root package name */
    private final n0 f100660c;

    /* renamed from: d  reason: collision with root package name */
    private final d2 f100661d;

    /* renamed from: e  reason: collision with root package name */
    private final t1 f100662e;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private t f100663a;

        /* renamed from: b  reason: collision with root package name */
        private h f100664b;

        /* renamed from: c  reason: collision with root package name */
        private n0 f100665c;

        /* renamed from: d  reason: collision with root package name */
        private d2 f100666d;

        /* renamed from: e  reason: collision with root package name */
        private t1 f100667e;

        public f a() {
            return new f(this.f100663a, this.f100664b, this.f100665c, this.f100666d, this.f100667e);
        }

        public a b(n0 n0Var) {
            this.f100665c = n0Var;
            return this;
        }

        public a c(t1 t1Var) {
            this.f100667e = t1Var;
            return this;
        }

        public a d(d2 d2Var) {
            this.f100666d = d2Var;
            return this;
        }

        public a e(h hVar) {
            this.f100664b = hVar;
            return this;
        }

        public a f(t tVar) {
            this.f100663a = tVar;
            return this;
        }
    }

    public f(t tVar, h hVar, n0 n0Var, d2 d2Var, t1 t1Var) {
        this.f100658a = tVar;
        this.f100659b = hVar;
        this.f100660c = n0Var;
        this.f100661d = d2Var;
        this.f100662e = t1Var;
    }

    public static a J() {
        return new a();
    }

    public static f K(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        f0 a02 = f0.a0(obj);
        t Z = t.Z(a02.c0(0));
        h f02 = h.f0(a02.c0(1));
        n0 L = n0.L(a02.c0(2));
        Class cls = t1.class;
        return new a().f(Z).e(f02).b(L).d(d2.l0(a02.c0(3))).c((t1) d.S(cls, a02.c0(4))).a();
    }

    public n0 L() {
        return this.f100660c;
    }

    public t1 Q() {
        return this.f100662e;
    }

    public d2 S() {
        return this.f100661d;
    }

    public h T() {
        return this.f100659b;
    }

    public t V() {
        return this.f100658a;
    }

    public c0 o() {
        return i2.e(this.f100658a, this.f100659b, this.f100660c, this.f100661d, d.L(this.f100662e));
    }
}
