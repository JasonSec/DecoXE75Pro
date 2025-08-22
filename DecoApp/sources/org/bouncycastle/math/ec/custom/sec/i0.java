package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class i0 extends e.c {

    /* renamed from: r  reason: collision with root package name */
    public static final BigInteger f99992r = k0.f100023h;

    /* renamed from: s  reason: collision with root package name */
    private static final int f99993s = 2;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f99994t = {new k0(d.f100195b)};

    /* renamed from: q  reason: collision with root package name */
    protected l0 f99995q = new l0(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f99996a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f99997b;

        a(int i10, int[] iArr) {
            this.f99996a = i10;
            this.f99997b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return i0.this.j(new k0(iArr), new k0(iArr2), i0.f99994t);
        }

        public int a() {
            return this.f99996a;
        }

        public i b(int i10) {
            int[] l10 = vo.i.l();
            int[] l11 = vo.i.l();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f99996a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 8; i14++) {
                    int i15 = l10[i14];
                    int[] iArr = this.f99997b;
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
                int[] iArr = this.f99997b;
                l10[i12] = iArr[i11 + i12];
                l11[i12] = iArr[i11 + 8 + i12];
            }
            return d(l10, l11);
        }
    }

    public i0() {
        super(f99992r);
        this.f100210b = n(new BigInteger(1, h.d("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f100211c = n(new BigInteger(1, h.d("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B")));
        this.f100212d = new BigInteger(1, h.d("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551"));
        this.f100213e = BigInteger.valueOf(1);
        this.f100214f = 2;
    }

    public f F(SecureRandom secureRandom) {
        int[] l10 = vo.i.l();
        j0.l(secureRandom, l10);
        return new k0(l10);
    }

    public f G(SecureRandom secureRandom) {
        int[] l10 = vo.i.l();
        j0.m(secureRandom, l10);
        return new k0(l10);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    public BigInteger M() {
        return f99992r;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new i0();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        int[] iArr = new int[(i11 * 8 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            vo.i.h(((k0) iVar.n()).f100024g, 0, iArr, i12);
            int i14 = i12 + 8;
            vo.i.h(((k0) iVar.o()).f100024g, 0, iArr, i14);
            i12 = i14 + 8;
        }
        return new a(i11, iArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new l0(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new l0(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new k0(bigInteger);
    }

    public int v() {
        return f99992r.bitLength();
    }

    public i w() {
        return this.f99995q;
    }
}
