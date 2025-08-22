package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class s extends w {

    /* renamed from: a  reason: collision with root package name */
    private final q f100788a;

    /* renamed from: b  reason: collision with root package name */
    private final z f100789b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private q f100790a;

        /* renamed from: b  reason: collision with root package name */
        private z f100791b;

        public s a() {
            return new s(this.f100790a, this.f100791b);
        }

        public a b(q qVar) {
            this.f100790a = qVar;
            return this;
        }

        public a c(z zVar) {
            this.f100791b = zVar;
            return this;
        }
    }

    public s(q qVar, z zVar) {
        this.f100788a = qVar;
        this.f100789b = zVar;
    }

    public static a J() {
        return new a();
    }

    public static s K(Object obj) {
        f0 a02 = f0.a0(obj);
        return new a().b(q.Q(a02.c0(0))).c(z.Z(a02.c0(1))).a();
    }

    public q L() {
        return this.f100788a;
    }

    public z Q() {
        return this.f100789b;
    }

    public c0 o() {
        return i2.e(this.f100788a, this.f100789b);
    }
}
