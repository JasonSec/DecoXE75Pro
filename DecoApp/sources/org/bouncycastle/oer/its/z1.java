package org.bouncycastle.oer.its;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class z1 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100872c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100873d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100874e = 3;

    /* renamed from: a  reason: collision with root package name */
    private final h f100875a;

    /* renamed from: b  reason: collision with root package name */
    private final int f100876b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f100877a;

        /* renamed from: b  reason: collision with root package name */
        h f100878b;

        public a a() {
            this.f100877a = 1;
            this.f100878b = d2.f96091b;
            return this;
        }

        public a b(int i10) {
            this.f100877a = i10;
            return this;
        }

        public z1 c() {
            return new z1(this.f100877a, this.f100878b);
        }

        public a d(p1 p1Var) {
            this.f100877a = 0;
            this.f100878b = p1Var;
            return this;
        }

        public a e(h hVar) {
            this.f100877a = 3;
            if (hVar instanceof z) {
                this.f100878b = hVar;
            } else {
                try {
                    this.f100878b = new f2(hVar.o().getEncoded());
                } catch (IOException e10) {
                    throw new RuntimeException(e10.getMessage(), e10);
                }
            }
            return this;
        }

        public a f(h hVar) {
            this.f100878b = hVar;
            return this;
        }
    }

    z1(int i10, h hVar) {
        this.f100875a = hVar;
        this.f100876b = i10;
    }

    public static a J() {
        return new a();
    }

    public static z1 K(Object obj) {
        if (obj instanceof z1) {
            return (z1) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0) {
            return new z1(0, p1.K(k02.m0()));
        }
        if (n10 == 1) {
            return new z1(1, d2.f96091b);
        }
        if (n10 != 3) {
            return null;
        }
        try {
            return new z1(3, new f2(k02.m0().getEncoded()));
        } catch (IOException e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public c0 o() {
        return new n2(this.f100876b, this.f100875a);
    }
}
