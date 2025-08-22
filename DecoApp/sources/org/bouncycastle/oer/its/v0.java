package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;

public class v0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final e0 f100839a;

    /* renamed from: b  reason: collision with root package name */
    private final v f100840b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private e0 f100841a;

        /* renamed from: b  reason: collision with root package name */
        private v f100842b;

        public v0 a() {
            return new v0(this.f100841a, this.f100842b);
        }

        public a b(v vVar) {
            this.f100842b = vVar;
            return this;
        }

        public a c(e0 e0Var) {
            this.f100841a = e0Var;
            return this;
        }
    }

    public v0(e0 e0Var, v vVar) {
        this.f100839a = e0Var;
        this.f100840b = vVar;
    }

    public static v0 K(Object obj) {
        if (obj instanceof v0) {
            return (v0) obj;
        }
        f0 a02 = f0.a0(obj);
        return new v0(e0.J(a02.c0(0)), v.K(a02.c0(0)));
    }

    public v J() {
        return this.f100840b;
    }

    public e0 L() {
        return this.f100839a;
    }

    public c0 o() {
        return i2.e(this.f100839a, this.f100840b);
    }
}
