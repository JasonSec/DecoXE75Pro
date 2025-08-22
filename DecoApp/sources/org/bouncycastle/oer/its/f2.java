package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class f2 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final o0 f100668a;

    /* renamed from: b  reason: collision with root package name */
    private final r0 f100669b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private o0 f100670a;

        /* renamed from: b  reason: collision with root package name */
        private r0 f100671b;

        public f2 a() {
            return new f2(this.f100670a, this.f100671b);
        }

        public a b(o0 o0Var) {
            this.f100670a = o0Var;
            return this;
        }

        public a c(r0 r0Var) {
            this.f100671b = r0Var;
            return this;
        }
    }

    public f2(o0 o0Var, r0 r0Var) {
        this.f100668a = o0Var;
        this.f100669b = r0Var;
    }

    public static f2 J(Object obj) {
        if (obj instanceof f2) {
            return (f2) obj;
        }
        f0 a02 = f0.a0(obj);
        return new f2(o0.p0(a02.c0(0)), r0.p0(a02.c0(1)));
    }

    public o0 K() {
        return this.f100668a;
    }

    public r0 L() {
        return this.f100669b;
    }

    public c0 o() {
        return new j2(new h[]{this.f100668a, this.f100669b});
    }
}
