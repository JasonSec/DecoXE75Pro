package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class v1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final l0 f100843a;

    /* renamed from: b  reason: collision with root package name */
    private final d0 f100844b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private l0 f100845a;

        /* renamed from: b  reason: collision with root package name */
        private d0 f100846b;

        public v1 a() {
            return new v1(this.f100845a, this.f100846b);
        }

        public a b(l0 l0Var) {
            this.f100845a = l0Var;
            return this;
        }

        public a c(d0 d0Var) {
            this.f100846b = d0Var;
            return this;
        }
    }

    public v1(l0 l0Var, d0 d0Var) {
        this.f100843a = l0Var;
        this.f100844b = d0Var;
    }

    public static a J() {
        return new a();
    }

    public static v1 Q(Object obj) {
        if (obj instanceof v1) {
            return (v1) obj;
        }
        f0 a02 = f0.a0(obj);
        return new v1(l0.L(a02.c0(0)), d0.K(a02.c0(1)));
    }

    public l0 K() {
        return this.f100843a;
    }

    public d0 L() {
        return this.f100844b;
    }

    public c0 o() {
        return new j2(new i());
    }
}
