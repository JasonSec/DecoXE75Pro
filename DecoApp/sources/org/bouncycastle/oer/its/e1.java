package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class e1 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100646c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100647d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100648e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f100649f = 3;

    /* renamed from: a  reason: collision with root package name */
    final int f100650a;

    /* renamed from: b  reason: collision with root package name */
    final h f100651b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100652a;

        /* renamed from: b  reason: collision with root package name */
        private h f100653b;

        public e1 a() {
            return new e1(this.f100652a, this.f100653b);
        }

        public a b(q qVar) {
            this.f100653b = qVar;
            return this;
        }

        public a c(r rVar) {
            this.f100653b = rVar;
            return this;
        }

        public a d(q qVar) {
            this.f100653b = qVar;
            return this;
        }

        public a e(byte[] bArr) {
            this.f100653b = new f2(bArr);
            return this;
        }

        public a f(int i10) {
            this.f100652a = i10;
            return this;
        }

        public a g(p pVar) {
            this.f100653b = pVar;
            return this;
        }
    }

    public e1(int i10, h hVar) {
        this.f100650a = i10;
        this.f100651b = hVar;
    }

    public static a J() {
        return new a();
    }

    public static e1 Q(Object obj) {
        h hVar;
        if (obj instanceof e1) {
            return (e1) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0 || n10 == 1) {
            hVar = q.Q(k02.m0());
        } else if (n10 == 2) {
            hVar = z.Z(k02.m0());
        } else if (n10 == 3) {
            hVar = r.Q(k02.m0());
        } else {
            throw new IllegalArgumentException("unknown tag value " + k02.n());
        }
        return new e1(k02.n(), hVar);
    }

    public int K() {
        return this.f100650a;
    }

    public h L() {
        return this.f100651b;
    }

    public c0 o() {
        return new n2(this.f100650a, this.f100651b);
    }
}
