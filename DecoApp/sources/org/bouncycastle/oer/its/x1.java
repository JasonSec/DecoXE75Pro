package org.bouncycastle.oer.its;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class x1 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    private static final int f100864c = 0;

    /* renamed from: d  reason: collision with root package name */
    private static final int f100865d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f100866e = 2;

    /* renamed from: f  reason: collision with root package name */
    private static final int f100867f = 3;

    /* renamed from: a  reason: collision with root package name */
    private final int f100868a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100869b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100870a;

        /* renamed from: b  reason: collision with root package name */
        private h f100871b;

        public a a() {
            this.f100871b = d2.f96091b;
            this.f100870a = 0;
            return this;
        }

        public a b(d dVar) {
            this.f100871b = dVar;
            this.f100870a = 3;
            return this;
        }

        public x1 c() {
            return new x1(this.f100870a, this.f100871b);
        }

        public a d(byte[] bArr) {
            this.f100871b = new f2(bArr);
            this.f100870a = 2;
            return this;
        }

        public a e(m1 m1Var) {
            this.f100871b = m1Var;
            this.f100870a = 0;
            return this;
        }

        public a f(int i10) {
            this.f100870a = i10;
            return this;
        }

        public a g(h hVar) {
            this.f100871b = hVar;
            return this;
        }
    }

    public x1(int i10, h hVar) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3 && !(hVar instanceof d)) {
                        throw new IllegalArgumentException("value is not BitmapSspRange");
                    }
                } else if (!(hVar instanceof z)) {
                    throw new IllegalArgumentException("value is not ASN1OctetString");
                }
            } else if (!(hVar instanceof u)) {
                throw new IllegalArgumentException("value is not ASN1Null");
            }
        } else if (!(hVar instanceof m1)) {
            throw new IllegalArgumentException("value is not SequenceOfOctetString");
        }
        this.f100868a = i10;
        this.f100869b = hVar;
    }

    public static a J() {
        return new a();
    }

    public static x1 K(Object obj) {
        if (obj instanceof x1) {
            return (x1) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0) {
            return new x1(0, m1.J(k02.m0()));
        }
        if (n10 == 1) {
            return new x1(1, d2.f96091b);
        }
        if (n10 == 2) {
            try {
                return new x1(2, new f2(k02.m0().getEncoded()));
            } catch (IOException e10) {
                throw new RuntimeException(e10.getMessage(), e10);
            }
        } else if (n10 == 3) {
            return new x1(3, d.J(k02.m0()));
        } else {
            throw new IllegalStateException("unknown choice " + n10);
        }
    }

    public c0 o() {
        return new n2(this.f100868a, this.f100869b);
    }
}
