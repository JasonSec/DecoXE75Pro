package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class k extends e.c {

    /* renamed from: r  reason: collision with root package name */
    public static final BigInteger f100016r = m.f100040h;

    /* renamed from: s  reason: collision with root package name */
    private static final int f100017s = 2;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100018t = {new m(d.f100195b)};

    /* renamed from: q  reason: collision with root package name */
    protected n f100019q = new n(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100020a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f100021b;

        a(int i10, int[] iArr) {
            this.f100020a = i10;
            this.f100021b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return k.this.j(new m(iArr), new m(iArr2), k.f100018t);
        }

        public int a() {
            return this.f100020a;
        }

        public i b(int i10) {
            int[] h10 = vo.f.h();
            int[] h11 = vo.f.h();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100020a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 5; i14++) {
                    int i15 = h10[i14];
                    int[] iArr = this.f100021b;
                    h10[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    h11[i14] = h11[i14] ^ (iArr[(i11 + 5) + i14] & i13);
                }
                i11 += 10;
            }
            return d(h10, h11);
        }

        public i c(int i10) {
            int[] h10 = vo.f.h();
            int[] h11 = vo.f.h();
            int i11 = i10 * 5 * 2;
            for (int i12 = 0; i12 < 5; i12++) {
                int[] iArr = this.f100021b;
                h10[i12] = iArr[i11 + i12];
                h11[i12] = iArr[i11 + 5 + i12];
            }
            return d(h10, h11);
        }
    }

    public k() {
        super(f100016r);
        this.f100210b = n(new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70")));
        this.f100211c = n(new BigInteger(1, h.d("B4E134D3FB59EB8BAB57274904664D5AF50388BA")));
        this.f100212d = new BigInteger(1, h.d("0100000000000000000000351EE786A818F3A1A16B"));
        this.f100213e = BigInteger.valueOf(1);
        this.f100214f = 2;
    }

    public f F(SecureRandom secureRandom) {
        int[] h10 = vo.f.h();
        l.k(secureRandom, h10);
        return new m(h10);
    }

    public f G(SecureRandom secureRandom) {
        int[] h10 = vo.f.h();
        l.l(secureRandom, h10);
        return new m(h10);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    public BigInteger M() {
        return f100016r;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new k();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        int[] iArr = new int[(i11 * 5 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            vo.f.f(((m) iVar.n()).f100041g, 0, iArr, i12);
            int i14 = i12 + 5;
            vo.f.f(((m) iVar.o()).f100041g, 0, iArr, i14);
            i12 = i14 + 5;
        }
        return new a(i11, iArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new n(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new n(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new m(bigInteger);
    }

    public int v() {
        return f100016r.bitLength();
    }

    public i w() {
        return this.f100019q;
    }
}
