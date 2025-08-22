package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class s1 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100794c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100795d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100796e = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f100797a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100798b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100799a;

        /* renamed from: b  reason: collision with root package name */
        private h f100800b;

        public a a(z zVar) {
            return e(2).f(zVar);
        }

        public s1 b() {
            return new s1(this.f100799a, this.f100800b);
        }

        public a c(byte[] bArr) {
            return e(2).f(new f2(bArr));
        }

        public a d() {
            return e(0);
        }

        public a e(int i10) {
            this.f100799a = i10;
            return this;
        }

        public a f(h hVar) {
            this.f100800b = hVar;
            return this;
        }
    }

    public s1(int i10, h hVar) {
        this.f100797a = i10;
        this.f100798b = hVar;
    }

    public static a J() {
        return new a();
    }

    public static s1 L(Object obj) {
        if (obj instanceof s1) {
            return (s1) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0 || n10 == 1) {
            return new s1(k02.n(), z.Z(k02.m0()));
        }
        if (n10 == 2) {
            return new s1(k02.n(), z.Z(k02.m0()));
        }
        throw new IllegalArgumentException("unknown choice " + k02.n());
    }

    public int K() {
        return this.f100797a;
    }

    public h Q() {
        return this.f100798b;
    }

    public c0 o() {
        return new n2(this.f100797a, this.f100798b);
    }
}
