package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class n0 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100741c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100742d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100743e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f100744f = 3;

    /* renamed from: a  reason: collision with root package name */
    private final int f100745a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100746b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f100747a;

        /* renamed from: b  reason: collision with root package name */
        public h f100748b;

        public n0 a() {
            return new n0(this.f100747a, this.f100748b);
        }

        public a b(byte[] bArr) {
            this.f100747a = 2;
            this.f100748b = new f2(bArr);
            return this;
        }

        public a c(c0 c0Var) {
            this.f100747a = 1;
            this.f100748b = c0Var;
            return this;
        }

        public a d(int i10) {
            this.f100747a = i10;
            return this;
        }

        public a e(h hVar) {
            this.f100748b = hVar;
            return this;
        }

        public a f(e0 e0Var) {
            this.f100747a = 0;
            this.f100748b = e0Var;
            return this;
        }

        public a g(e0 e0Var) {
            this.f100747a = 3;
            this.f100748b = e0Var;
            return this;
        }
    }

    public n0(int i10, h hVar) {
        this.f100745a = i10;
        this.f100746b = hVar;
    }

    public static a J() {
        return new a();
    }

    public static n0 L(Object obj) {
        if (obj instanceof n0) {
            return (n0) obj;
        }
        org.bouncycastle.asn1.n0 k02 = org.bouncycastle.asn1.n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0) {
            return new n0(0, e0.J(k02.m0()));
        }
        if (n10 == 1) {
            return new n0(1, c0.J(k02.m0()));
        }
        if (n10 == 2) {
            return new n0(2, z.Z(k02.m0()));
        }
        if (n10 == 3) {
            return new n0(3, e0.J(k02.m0()));
        }
        throw new IllegalArgumentException("unable to decode into known choice" + n10);
    }

    public int K() {
        return this.f100745a;
    }

    public h Q() {
        return this.f100746b;
    }

    public boolean S() {
        return this.f100745a == 1;
    }

    public c0 o() {
        return new n2(this.f100745a, this.f100746b);
    }
}
