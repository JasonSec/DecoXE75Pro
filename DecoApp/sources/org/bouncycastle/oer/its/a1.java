package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.oer.d;

public class a1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final z1 f100570a;

    /* renamed from: b  reason: collision with root package name */
    private final t f100571b;

    /* renamed from: c  reason: collision with root package name */
    private final t f100572c;

    /* renamed from: d  reason: collision with root package name */
    private final w f100573d;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private z1 f100574a;

        /* renamed from: b  reason: collision with root package name */
        private t f100575b;

        /* renamed from: c  reason: collision with root package name */
        private t f100576c;

        /* renamed from: d  reason: collision with root package name */
        private w f100577d;

        public a1 a() {
            return new a1(this.f100574a, this.f100575b, this.f100576c, this.f100577d);
        }

        public a b(long j10) {
            this.f100576c = new t(j10);
            return this;
        }

        public a c(BigInteger bigInteger) {
            this.f100576c = new t(bigInteger);
            return this;
        }

        public a d(t tVar) {
            this.f100576c = tVar;
            return this;
        }

        public a e(w wVar) {
            this.f100577d = wVar;
            return this;
        }

        public a f(long j10) {
            this.f100575b = new t(j10);
            return this;
        }

        public a g(BigInteger bigInteger) {
            this.f100575b = new t(bigInteger);
            return this;
        }

        public a h(t tVar) {
            this.f100575b = tVar;
            return this;
        }

        public a i(z1 z1Var) {
            this.f100574a = z1Var;
            return this;
        }
    }

    private a1(f0 f0Var) {
        this.f100570a = z1.K(f0Var.c0(0));
        Class cls = t.class;
        this.f100571b = (t) d.L(f0Var.c0(1)).Q(cls);
        this.f100572c = (t) d.L(f0Var.c0(2)).Q(cls);
        this.f100573d = (w) d.L(f0Var.c0(3)).Q(w.class);
    }

    public a1(z1 z1Var, t tVar, t tVar2, w wVar) {
        this.f100570a = z1Var;
        this.f100571b = tVar;
        this.f100572c = tVar2;
        this.f100573d = wVar;
    }

    public static a J() {
        return new a();
    }

    public static a1 Q(Object obj) {
        if (obj instanceof a1) {
            return (a1) obj;
        }
        if (obj != null) {
            return new a1(f0.a0(obj));
        }
        return null;
    }

    public t K() {
        return this.f100572c;
    }

    public w L() {
        return this.f100573d;
    }

    public t S() {
        return this.f100571b;
    }

    public z1 T() {
        return this.f100570a;
    }

    public c0 o() {
        return new j2(new h[]{this.f100570a, d.L(this.f100571b), d.L(this.f100572c), d.L(this.f100573d)});
    }
}
