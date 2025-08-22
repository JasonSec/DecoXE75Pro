package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;
import vo.o;

public class m0 extends e.c {

    /* renamed from: r  reason: collision with root package name */
    public static final BigInteger f100042r = o0.f100074h;

    /* renamed from: s  reason: collision with root package name */
    private static final int f100043s = 2;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100044t = {new o0(d.f100195b)};

    /* renamed from: q  reason: collision with root package name */
    protected p0 f100045q = new p0(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100046a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f100047b;

        a(int i10, int[] iArr) {
            this.f100046a = i10;
            this.f100047b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return m0.this.j(new o0(iArr), new o0(iArr2), m0.f100044t);
        }

        public int a() {
            return this.f100046a;
        }

        public i b(int i10) {
            int[] D = o.D(12);
            int[] D2 = o.D(12);
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100046a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 12; i14++) {
                    int i15 = D[i14];
                    int[] iArr = this.f100047b;
                    D[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    D2[i14] = D2[i14] ^ (iArr[(i11 + 12) + i14] & i13);
                }
                i11 += 24;
            }
            return d(D, D2);
        }

        public i c(int i10) {
            int[] D = o.D(12);
            int[] D2 = o.D(12);
            int i11 = i10 * 12 * 2;
            for (int i12 = 0; i12 < 12; i12++) {
                int[] iArr = this.f100047b;
                D[i12] = iArr[i11 + i12];
                D2[i12] = iArr[i11 + 12 + i12];
            }
            return d(D, D2);
        }
    }

    public m0() {
        super(f100042r);
        this.f100210b = n(new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC")));
        this.f100211c = n(new BigInteger(1, h.d("B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF")));
        this.f100212d = new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973"));
        this.f100213e = BigInteger.valueOf(1);
        this.f100214f = 2;
    }

    public f F(SecureRandom secureRandom) {
        int[] D = o.D(12);
        n0.k(secureRandom, D);
        return new o0(D);
    }

    public f G(SecureRandom secureRandom) {
        int[] D = o.D(12);
        n0.l(secureRandom, D);
        return new o0(D);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    public BigInteger M() {
        return f100042r;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new m0();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        int[] iArr = new int[(i11 * 12 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            o.x(12, ((o0) iVar.n()).f100075g, 0, iArr, i12);
            int i14 = i12 + 12;
            o.x(12, ((o0) iVar.o()).f100075g, 0, iArr, i14);
            i12 = i14 + 12;
        }
        return new a(i11, iArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new p0(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new p0(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new o0(bigInteger);
    }

    public int v() {
        return f100042r.bitLength();
    }

    public i w() {
        return this.f100045q;
    }
}
