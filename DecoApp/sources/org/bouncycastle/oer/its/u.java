package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;

public class u extends w {

    /* renamed from: a  reason: collision with root package name */
    private final q1 f100816a;

    /* renamed from: b  reason: collision with root package name */
    private final c2 f100817b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private q1 f100818a;

        /* renamed from: b  reason: collision with root package name */
        private c2 f100819b;

        public u a() {
            return new u(this.f100818a, this.f100819b);
        }

        public a b(c2 c2Var) {
            this.f100819b = c2Var;
            return this;
        }

        public a c(q1 q1Var) {
            this.f100818a = q1Var;
            return this;
        }
    }

    public u(q1 q1Var, c2 c2Var) {
        this.f100816a = q1Var;
        this.f100817b = c2Var;
    }

    public static u K(Object obj) {
        if (obj == null || (obj instanceof u)) {
            return (u) obj;
        }
        f0 a02 = f0.a0(obj);
        return new u(q1.J(a02.c0(0)), c2.K(a02.c0(1)));
    }

    public c2 J() {
        return this.f100817b;
    }

    public q1 L() {
        return this.f100816a;
    }

    public c0 o() {
        return i2.e(this.f100816a, this.f100817b);
    }
}
