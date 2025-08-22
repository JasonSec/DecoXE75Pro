package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class e2 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final v1 f100654a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f100655b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private v1 f100656a;

        /* renamed from: b  reason: collision with root package name */
        private f0 f100657b;

        public e2 a() {
            return new e2(this.f100656a, this.f100657b);
        }

        public a b(f0 f0Var) {
            this.f100657b = f0Var;
            return this;
        }

        public a c(v1 v1Var) {
            this.f100656a = v1Var;
            return this;
        }
    }

    public e2(v1 v1Var, f0 f0Var) {
        this.f100654a = v1Var;
        this.f100655b = f0Var;
    }

    public static e2 K(Object obj) {
        if (obj instanceof e2) {
            return (e2) obj;
        }
        f0 a02 = f0.a0(obj);
        return new a().c(v1.Q(a02.c0(0))).b(f0.J(a02.c0(1))).a();
    }

    public f0 J() {
        return this.f100655b;
    }

    public v1 L() {
        return this.f100654a;
    }

    public c0 o() {
        return new j2(new h[]{this.f100654a, this.f100655b});
    }
}
