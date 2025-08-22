package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class v extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100832c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100833d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100834e = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f100835a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100836b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100837a;

        /* renamed from: b  reason: collision with root package name */
        private h f100838b;

        public v a() {
            return new v(this.f100837a, this.f100838b);
        }

        public a b(int i10) {
            this.f100837a = i10;
            return this;
        }

        public a c(h hVar) {
            this.f100838b = hVar;
            return this;
        }
    }

    public v(int i10, h hVar) {
        this.f100835a = i10;
        this.f100836b = hVar;
    }

    public static v K(Object obj) {
        if (obj instanceof v) {
            return (v) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0 || n10 == 1) {
            return new a().b(k02.n()).c(k02.m0()).a();
        }
        throw new IllegalStateException("unknown choice " + k02.n());
    }

    public int J() {
        return this.f100835a;
    }

    public h L() {
        return this.f100836b;
    }

    public c0 o() {
        return new n2(this.f100835a, this.f100836b);
    }
}
