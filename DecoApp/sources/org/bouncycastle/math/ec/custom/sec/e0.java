package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class e0 extends e.c {

    /* renamed from: r  reason: collision with root package name */
    public static final BigInteger f99941r = g0.f99971h;

    /* renamed from: s  reason: collision with root package name */
    private static final int f99942s = 2;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f99943t = {new g0(d.f100195b)};

    /* renamed from: q  reason: collision with root package name */
    protected h0 f99944q = new h0(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f99945a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f99946b;

        a(int i10, int[] iArr) {
            this.f99945a = i10;
            this.f99946b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return e0.this.j(new g0(iArr), new g0(iArr2), e0.f99943t);
        }

        public int a() {
            return this.f99945a;
        }

        public i b(int i10) {
            int[] l10 = vo.i.l();
            int[] l11 = vo.i.l();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f99945a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 8; i14++) {
                    int i15 = l10[i14];
                    int[] iArr = this.f99946b;
                    l10[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    l11[i14] = l11[i14] ^ (iArr[(i11 + 8) + i14] & i13);
                }
                i11 += 16;
            }
            return d(l10, l11);
        }

        public i c(int i10) {
            int[] l10 = vo.i.l();
            int[] l11 = vo.i.l();
            int i11 = i10 * 8 * 2;
            for (int i12 = 0; i12 < 8; i12++) {
                int[] iArr = this.f99946b;
                l10[i12] = iArr[i11 + i12];
                l11[i12] = iArr[i11 + 8 + i12];
            }
            return d(l10, l11);
        }
    }

    public e0() {
        super(f99941r);
        this.f100210b = n(d.f100194a);
        this.f100211c = n(BigInteger.valueOf(7));
        this.f100212d = new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEBAAEDCE6AF48A03BBFD25E8CD0364141"));
        this.f100213e = BigInteger.valueOf(1);
        this.f100214f = 2;
    }

    public f F(SecureRandom secureRandom) {
        int[] l10 = vo.i.l();
        f0.k(secureRandom, l10);
        return new g0(l10);
    }

    public f G(SecureRandom secureRandom) {
        int[] l10 = vo.i.l();
        f0.l(secureRandom, l10);
        return new g0(l10);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    public BigInteger M() {
        return f99941r;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new e0();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        int[] iArr = new int[(i11 * 8 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            vo.i.h(((g0) iVar.n()).f99972g, 0, iArr, i12);
            int i14 = i12 + 8;
            vo.i.h(((g0) iVar.o()).f99972g, 0, iArr, i14);
            i12 = i14 + 8;
        }
        return new a(i11, iArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new h0(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new h0(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new g0(bigInteger);
    }

    public int v() {
        return f99941r.bitLength();
    }

    public i w() {
        return this.f99944q;
    }
}
