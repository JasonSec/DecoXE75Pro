package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.oer.d;

public class b1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final z0 f100588a;

    /* renamed from: b  reason: collision with root package name */
    private final s1 f100589b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private z0 f100590a;

        /* renamed from: b  reason: collision with root package name */
        private s1 f100591b;

        public b1 a() {
            return new b1(this.f100590a, this.f100591b);
        }

        public a b(z0 z0Var) {
            this.f100590a = z0Var;
            return this;
        }

        public a c(s1 s1Var) {
            this.f100591b = s1Var;
            return this;
        }
    }

    public b1(z0 z0Var, s1 s1Var) {
        this.f100588a = z0Var;
        this.f100589b = s1Var;
    }

    public static a J() {
        return new a();
    }

    public static b1 K(Object obj) {
        if (obj instanceof b1) {
            return (b1) obj;
        }
        f0 a02 = f0.a0(obj);
        return new b1(z0.n0(a02.c0(0)), (s1) d.S(s1.class, a02.c0(1)));
    }

    public z0 L() {
        return this.f100588a;
    }

    public s1 Q() {
        return this.f100589b;
    }

    public c0 o() {
        return i2.e(this.f100588a, d.L(this.f100589b));
    }
}
