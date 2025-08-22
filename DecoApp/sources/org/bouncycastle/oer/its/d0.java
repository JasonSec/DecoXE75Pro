package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class d0 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100609c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100610d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100611e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f100612f = 3;

    /* renamed from: a  reason: collision with root package name */
    private final int f100613a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100614b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100615a;

        /* renamed from: b  reason: collision with root package name */
        private h f100616b;

        public d0 a() {
            return new d0(this.f100615a, this.f100616b);
        }

        public a b(byte[] bArr) {
            this.f100616b = new f2(bArr);
            return this;
        }

        public a c(z zVar) {
            this.f100616b = zVar;
            return this;
        }

        public a d(int i10) {
            this.f100615a = i10;
            return this;
        }

        public a e(h hVar) {
            this.f100616b = hVar;
            return this;
        }

        public a f(z zVar) {
            this.f100616b = zVar;
            return this;
        }
    }

    public d0(int i10, h hVar) {
        this.f100613a = i10;
        this.f100614b = hVar;
    }

    public static d0 K(Object obj) {
        if (obj instanceof d0) {
            return (d0) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0 || n10 == 1 || n10 == 2 || n10 == 3) {
            return new d0(k02.n(), z.Z(k02.m0()));
        }
        throw new IllegalStateException("unknown choice value " + k02.n());
    }

    public int J() {
        return this.f100613a;
    }

    public h L() {
        return this.f100614b;
    }

    public c0 o() {
        return new n2(this.f100613a, this.f100614b);
    }
}
