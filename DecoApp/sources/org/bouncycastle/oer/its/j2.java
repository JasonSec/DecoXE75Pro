package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class j2 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final t f100707a;

    /* renamed from: b  reason: collision with root package name */
    private final o f100708b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private t f100709a;

        /* renamed from: b  reason: collision with root package name */
        private o f100710b;

        public j2 a() {
            return new j2(this.f100709a, this.f100710b);
        }

        public a b(o oVar) {
            this.f100710b = oVar;
            return this;
        }

        public a c(t tVar) {
            this.f100709a = tVar;
            return this;
        }
    }

    public j2(t tVar, o oVar) {
        this.f100707a = tVar;
        this.f100708b = oVar;
    }

    public static a J() {
        return new a();
    }

    public static j2 L(Object obj) {
        if (obj instanceof j2) {
            return (j2) obj;
        }
        f0 a02 = f0.a0(obj);
        return new a().c(t.Z(a02.c0(0))).b(o.J(a02.c0(1))).a();
    }

    public o K() {
        return this.f100708b;
    }

    public t Q() {
        return this.f100707a;
    }

    public c0 o() {
        return new org.bouncycastle.asn1.j2(new h[]{this.f100707a, this.f100708b});
    }
}
