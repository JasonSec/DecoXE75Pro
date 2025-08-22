package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.oer.its.e0;

public class w1 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100852c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100853d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100854e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f100855f = 3;

    /* renamed from: a  reason: collision with root package name */
    private final int f100856a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100857b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private h f100858a;

        /* renamed from: b  reason: collision with root package name */
        private int f100859b;

        public w1 a() {
            return new w1(this.f100859b, this.f100858a);
        }

        public a b(k1 k1Var) {
            this.f100859b = 1;
            this.f100858a = k1Var;
            return this;
        }

        public a c(e0.d dVar) {
            this.f100859b = 0;
            this.f100858a = dVar;
            return this;
        }

        public a d(byte[] bArr) {
            this.f100859b = 3;
            this.f100858a = new f2(bArr);
            return this;
        }

        public a e() {
            this.f100859b = 2;
            this.f100858a = d2.f96091b;
            return this;
        }

        public a f(int i10) {
            this.f100859b = i10;
            return this;
        }

        public a g(h hVar) {
            this.f100858a = hVar;
            return this;
        }
    }

    public w1(int i10, h hVar) {
        this.f100856a = i10;
        this.f100857b = hVar;
    }

    public static a J() {
        return new a();
    }

    public static final w1 L(Object obj) {
        if (obj instanceof w1) {
            return (w1) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0) {
            return new w1(k02.n(), e0.J(k02.m0()));
        }
        if (n10 == 1) {
            return new w1(k02.n(), k1.L(k02.m0()));
        }
        throw new IllegalArgumentException("unknown choice " + k02.n());
    }

    public int K() {
        return this.f100856a;
    }

    public h Q() {
        return this.f100857b;
    }

    public c0 o() {
        return new n2(this.f100856a, this.f100857b);
    }
}
