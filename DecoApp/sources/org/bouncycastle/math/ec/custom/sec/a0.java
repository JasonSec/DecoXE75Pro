package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import vo.h;

public class a0 extends e.c {

    /* renamed from: r  reason: collision with root package name */
    public static final BigInteger f99892r = c0.f99920h;

    /* renamed from: s  reason: collision with root package name */
    private static final int f99893s = 2;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f99894t = {new c0(d.f100195b)};

    /* renamed from: q  reason: collision with root package name */
    protected d0 f99895q = new d0(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f99896a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f99897b;

        a(int i10, int[] iArr) {
            this.f99896a = i10;
            this.f99897b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return a0.this.j(new c0(iArr), new c0(iArr2), a0.f99894t);
        }

        public int a() {
            return this.f99896a;
        }

        public i b(int i10) {
            int[] j10 = h.j();
            int[] j11 = h.j();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f99896a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 7; i14++) {
                    int i15 = j10[i14];
                    int[] iArr = this.f99897b;
                    j10[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    j11[i14] = j11[i14] ^ (iArr[(i11 + 7) + i14] & i13);
                }
                i11 += 14;
            }
            return d(j10, j11);
        }

        public i c(int i10) {
            int[] j10 = h.j();
            int[] j11 = h.j();
            int i11 = i10 * 7 * 2;
            for (int i12 = 0; i12 < 7; i12++) {
                int[] iArr = this.f99897b;
                j10[i12] = iArr[i11 + i12];
                j11[i12] = iArr[i11 + 7 + i12];
            }
            return d(j10, j11);
        }
    }

    public a0() {
        super(f99892r);
        this.f100210b = n(new BigInteger(1, org.bouncycastle.util.encoders.h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFE")));
        this.f100211c = n(new BigInteger(1, org.bouncycastle.util.encoders.h.d("B4050A850C04B3ABF54132565044B0B7D7BFD8BA270B39432355FFB4")));
        this.f100212d = new BigInteger(1, org.bouncycastle.util.encoders.h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFF16A2E0B8F03E13DD29455C5C2A3D"));
        this.f100213e = BigInteger.valueOf(1);
        this.f100214f = 2;
    }

    public f F(SecureRandom secureRandom) {
        int[] j10 = h.j();
        b0.l(secureRandom, j10);
        return new c0(j10);
    }

    public f G(SecureRandom secureRandom) {
        int[] j10 = h.j();
        b0.m(secureRandom, j10);
        return new c0(j10);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    public BigInteger M() {
        return f99892r;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new a0();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        int[] iArr = new int[(i11 * 7 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            h.h(((c0) iVar.n()).f99921g, 0, iArr, i12);
            int i14 = i12 + 7;
            h.h(((c0) iVar.o()).f99921g, 0, iArr, i14);
            i12 = i14 + 7;
        }
        return new a(i11, iArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new d0(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new d0(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new c0(bigInteger);
    }

    public int v() {
        return f99892r.bitLength();
    }

    public i w() {
        return this.f99895q;
    }
}
