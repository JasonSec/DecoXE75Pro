package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class t extends w {

    /* renamed from: a  reason: collision with root package name */
    private final r f100801a;

    /* renamed from: b  reason: collision with root package name */
    private final z f100802b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private r f100803a;

        /* renamed from: b  reason: collision with root package name */
        private z f100804b;

        public t a() {
            return new t(this.f100803a, this.f100804b);
        }

        public a b(r rVar) {
            this.f100803a = rVar;
            return this;
        }

        public a c(z zVar) {
            this.f100804b = zVar;
            return this;
        }
    }

    public t(r rVar, z zVar) {
        this.f100801a = rVar;
        this.f100802b = zVar;
    }

    public static t J(Object obj) {
        f0 a02 = f0.a0(obj);
        return new a().b(r.Q(a02.c0(0))).c(z.Z(a02.c0(1))).a();
    }

    public r K() {
        return this.f100801a;
    }

    public z L() {
        return this.f100802b;
    }

    public c0 o() {
        return i2.e(this.f100801a, this.f100802b);
    }
}
