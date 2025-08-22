package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class g extends w implements org.bouncycastle.asn1.g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100672c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100673d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100674e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f100675f = 3;

    /* renamed from: g  reason: collision with root package name */
    public static final int f100676g = 4;

    /* renamed from: a  reason: collision with root package name */
    private final int f100677a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100678b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100679a;

        /* renamed from: b  reason: collision with root package name */
        private h f100680b;

        public a a(f2 f2Var) {
            this.f100679a = 1;
            this.f100680b = f2Var;
            return this;
        }

        public g b() {
            return new g(this.f100679a, this.f100680b);
        }

        public a c(byte[] bArr) {
            this.f100679a = 4;
            this.f100680b = new f2(bArr);
            return this;
        }

        public a d(p0 p0Var) {
            this.f100679a = 0;
            this.f100680b = p0Var;
            return this;
        }

        public a e(h0 h0Var) {
            this.f100679a = 1;
            this.f100680b = h0Var;
            return this;
        }

        public a f() {
            this.f100679a = 1;
            this.f100680b = d2.f96091b;
            return this;
        }

        public a g(int i10) {
            this.f100679a = i10;
            return this;
        }

        public a h(h hVar) {
            this.f100680b = hVar;
            return this;
        }
    }

    public g(int i10, h hVar) {
        this.f100677a = i10;
        this.f100678b = hVar;
    }

    public static a J() {
        return new a();
    }

    public static g L(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0) {
            return new g(n10, p0.J(k02.m0()));
        }
        if (n10 == 1) {
            return new g(n10, h0.J(k02.m0()));
        }
        if (n10 != 2) {
            if (n10 == 3) {
                return new g(n10, k02.m0());
            }
            if (n10 != 4) {
                throw new IllegalArgumentException("unknown choice in CertificateId");
            }
        }
        return new g(n10, z.Z(k02.m0()));
    }

    public int K() {
        return this.f100677a;
    }

    public h Q() {
        return this.f100678b;
    }

    public c0 o() {
        return new n2(this.f100677a, this.f100678b).o();
    }
}
