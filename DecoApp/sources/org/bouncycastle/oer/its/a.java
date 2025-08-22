package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private final z f100559a;

    /* renamed from: b  reason: collision with root package name */
    private final m1 f100560b;

    /* renamed from: org.bouncycastle.oer.its.a$a  reason: collision with other inner class name */
    public static class C0674a {

        /* renamed from: a  reason: collision with root package name */
        private z f100561a;

        /* renamed from: b  reason: collision with root package name */
        private m1 f100562b;

        public a a() {
            return new a(this.f100561a, this.f100562b);
        }

        public C0674a b(z zVar) {
            this.f100561a = zVar;
            return this;
        }

        public C0674a c(m1 m1Var) {
            this.f100562b = m1Var;
            return this;
        }
    }

    public a(z zVar, m1 m1Var) {
        this.f100559a = zVar;
        this.f100560b = m1Var;
    }

    public static a J(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        f0 a02 = f0.a0(obj);
        return new C0674a().b(z.Z(a02.c0(0))).c(m1.J(a02.c0(1))).a();
    }

    public c0 o() {
        return i2.e(this.f100559a, this.f100560b);
    }
}
