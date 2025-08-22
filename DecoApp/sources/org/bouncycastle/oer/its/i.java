package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;

public class i extends w implements j1 {

    /* renamed from: a  reason: collision with root package name */
    private final f2 f100688a;

    /* renamed from: b  reason: collision with root package name */
    private final g2 f100689b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private f2 f100690a;

        /* renamed from: b  reason: collision with root package name */
        private g2 f100691b;

        public i a() {
            return new i(this.f100690a, this.f100691b);
        }

        public a b(f2 f2Var) {
            this.f100690a = f2Var;
            return this;
        }

        public a c(g2 g2Var) {
            this.f100691b = g2Var;
            return this;
        }
    }

    public i(f2 f2Var, g2 g2Var) {
        this.f100688a = f2Var;
        this.f100689b = g2Var;
    }

    public static i K(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        f0 a02 = f0.a0(obj);
        return new i(f2.J(a02.c0(0)), g2.J(a02.c0(1)));
    }

    public f2 J() {
        return this.f100688a;
    }

    public g2 L() {
        return this.f100689b;
    }

    public c0 o() {
        return i2.e(this.f100688a, this.f100689b);
    }
}
