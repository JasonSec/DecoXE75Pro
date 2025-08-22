package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class b extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100579c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100580d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100581e = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f100582a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100583b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100584a;

        /* renamed from: b  reason: collision with root package name */
        private h f100585b;

        public b a() {
            return new b(this.f100584a, this.f100585b);
        }

        public a b(int i10) {
            this.f100584a = i10;
            return this;
        }

        public a c(p pVar) {
            this.f100585b = pVar;
            return this;
        }
    }

    public b(int i10, h hVar) {
        this.f100582a = i10;
        this.f100583b = hVar;
    }

    public static b K(Object obj) {
        h hVar;
        if (obj instanceof b) {
            return (b) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0 || n10 == 1) {
            hVar = q.Q(k02.m0());
        } else if (n10 == 2) {
            hVar = z.Z(k02.m0());
        } else {
            throw new IllegalStateException("unknown choice " + k02.n());
        }
        return new b(k02.n(), hVar);
    }

    public int J() {
        return this.f100582a;
    }

    public h L() {
        return this.f100583b;
    }

    public c0 o() {
        return new n2(this.f100582a, this.f100583b);
    }
}
