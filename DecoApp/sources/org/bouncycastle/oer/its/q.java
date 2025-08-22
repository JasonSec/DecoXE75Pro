package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.b;

public class q extends p {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100767c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100768d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100769e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f100770f = 3;

    /* renamed from: g  reason: collision with root package name */
    public static final int f100771g = 4;

    /* renamed from: a  reason: collision with root package name */
    private final int f100772a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100773b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100774a;

        /* renamed from: b  reason: collision with root package name */
        private h f100775b;

        /* access modifiers changed from: private */
        public q d() {
            return new q(this.f100774a, this.f100775b);
        }

        public q b(BigInteger bigInteger) {
            this.f100774a = 2;
            throw new IllegalStateException("not fully implemented.");
        }

        public q c(BigInteger bigInteger) {
            this.f100774a = 3;
            throw new IllegalStateException("not fully implemented.");
        }

        public q e() {
            this.f100774a = 1;
            this.f100775b = d2.f96091b;
            return d();
        }

        public q f(BigInteger bigInteger, BigInteger bigInteger2) {
            this.f100774a = 4;
            this.f100775b = new j2(new h[]{new f2(b.b(32, bigInteger)), new f2(b.b(32, bigInteger2))});
            return d();
        }

        public q g(BigInteger bigInteger) {
            this.f100774a = 0;
            this.f100775b = new f2(b.c(bigInteger));
            return d();
        }

        /* access modifiers changed from: package-private */
        public a h(int i10) {
            this.f100774a = i10;
            return this;
        }

        /* access modifiers changed from: package-private */
        public a i(h hVar) {
            this.f100775b = hVar;
            return this;
        }
    }

    public q(int i10, h hVar) {
        this.f100772a = i10;
        this.f100773b = hVar;
    }

    public static a K() {
        return new a();
    }

    public static q Q(Object obj) {
        h hVar;
        if (obj instanceof q) {
            return (q) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 != 0) {
            if (n10 == 1) {
                hVar = u.Z(k02.m0());
            } else if (!(n10 == 2 || n10 == 3)) {
                if (n10 == 4) {
                    hVar = f0.a0(k02.m0());
                } else {
                    throw new IllegalArgumentException("unknown tag " + k02.n());
                }
            }
            return new a().h(k02.n()).i(hVar).d();
        }
        hVar = z.Z(k02.m0());
        return new a().h(k02.n()).i(hVar).d();
    }

    public byte[] J() {
        byte[] bArr;
        int i10 = this.f100772a;
        if (i10 != 0) {
            if (i10 == 2) {
                byte[] b02 = z.Z(this.f100773b).b0();
                bArr = new byte[(b02.length + 1)];
                bArr[0] = 2;
                System.arraycopy(b02, 0, bArr, 1, b02.length);
            } else if (i10 == 3) {
                byte[] b03 = z.Z(this.f100773b).b0();
                bArr = new byte[(b03.length + 1)];
                bArr[0] = 3;
                System.arraycopy(b03, 0, bArr, 1, b03.length);
            } else if (i10 == 4) {
                f0 a02 = f0.a0(this.f100773b);
                return org.bouncycastle.util.a.C(new byte[]{4}, z.Z(a02.c0(0)).b0(), z.Z(a02.c0(1)).b0());
            } else {
                throw new IllegalStateException("unknown point choice");
            }
            return bArr;
        }
        throw new IllegalStateException("x Only not implemented");
    }

    public int L() {
        return this.f100772a;
    }

    public h S() {
        return this.f100773b;
    }

    public c0 o() {
        return new n2(this.f100772a, this.f100773b);
    }
}
