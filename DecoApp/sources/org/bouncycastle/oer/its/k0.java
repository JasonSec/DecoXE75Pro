package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class k0 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100713c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100714d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100715e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f100716f = 3;

    /* renamed from: g  reason: collision with root package name */
    public static final int f100717g = 4;

    /* renamed from: a  reason: collision with root package name */
    private final int f100718a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100719b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100720a;

        /* renamed from: b  reason: collision with root package name */
        private h f100721b;

        public k0 a() {
            return new k0(this.f100720a, this.f100721b);
        }

        public a b(u uVar) {
            this.f100721b = uVar;
            this.f100720a = 2;
            return this;
        }

        public a c(byte[] bArr) {
            this.f100721b = new f2(bArr);
            this.f100720a = 4;
            return this;
        }

        public a d(int i10) {
            this.f100720a = i10;
            return this;
        }

        public a e(h hVar) {
            this.f100721b = hVar;
            return this;
        }

        public a f(z zVar) {
            this.f100721b = zVar;
            this.f100720a = 3;
            return this;
        }

        public a g(u1 u1Var) {
            this.f100721b = u1Var;
            this.f100720a = 1;
            return this;
        }

        public a h(z zVar) {
            this.f100721b = zVar;
            this.f100720a = 0;
            return this;
        }
    }

    public k0(int i10, h hVar) {
        this.f100718a = i10;
        this.f100719b = hVar;
    }

    public static a J() {
        return new a();
    }

    public static k0 L(Object obj) {
        if (obj instanceof k0) {
            return (k0) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 != 0) {
            if (n10 == 1) {
                return new k0(k02.n(), u1.L(k02.m0()));
            }
            if (n10 == 2) {
                return new k0(k02.n(), u.K(k02.m0()));
            }
            if (!(n10 == 3 || n10 == 4)) {
                throw new IllegalArgumentException("unknown tag value " + k02.n());
            }
        }
        return new k0(k02.n(), z.Z(k02.m0()));
    }

    public int K() {
        return this.f100718a;
    }

    public h Q() {
        return this.f100719b;
    }

    public c0 o() {
        return new n2(this.f100718a, this.f100719b);
    }
}
