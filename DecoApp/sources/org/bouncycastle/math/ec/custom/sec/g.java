package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class g extends e.c {

    /* renamed from: r  reason: collision with root package name */
    public static final BigInteger f99964r = i.f99990h;

    /* renamed from: s  reason: collision with root package name */
    private static final int f99965s = 2;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f99966t = {new i(d.f100195b)};

    /* renamed from: q  reason: collision with root package name */
    protected j f99967q = new j(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f99968a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f99969b;

        a(int i10, int[] iArr) {
            this.f99968a = i10;
            this.f99969b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return g.this.j(new i(iArr), new i(iArr2), g.f99966t);
        }

        public int a() {
            return this.f99968a;
        }

        public i b(int i10) {
            int[] h10 = vo.f.h();
            int[] h11 = vo.f.h();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f99968a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 5; i14++) {
                    int i15 = h10[i14];
                    int[] iArr = this.f99969b;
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
                int[] iArr = this.f99969b;
                h10[i12] = iArr[i11 + i12];
                h11[i12] = iArr[i11 + 5 + i12];
            }
            return d(h10, h11);
        }
    }

    public g() {
        super(f99964r);
        this.f100210b = n(new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFC")));
        this.f100211c = n(new BigInteger(1, h.d("1C97BEFC54BD7A8B65ACF89F81D4D4ADC565FA45")));
        this.f100212d = new BigInteger(1, h.d("0100000000000000000001F4C8F927AED3CA752257"));
        this.f100213e = BigInteger.valueOf(1);
        this.f100214f = 2;
    }

    public f F(SecureRandom secureRandom) {
        int[] h10 = vo.f.h();
        h.k(secureRandom, h10);
        return new i(h10);
    }

    public f G(SecureRandom secureRandom) {
        int[] h10 = vo.f.h();
        h.l(secureRandom, h10);
        return new i(h10);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    public BigInteger M() {
        return f99964r;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new g();
    }

    public org.bouncycastle.math.ec.g f(i[] iVarArr, int i10, int i11) {
        int[] iArr = new int[(i11 * 5 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            vo.f.f(((i) iVar.n()).f99991g, 0, iArr, i12);
            int i14 = i12 + 5;
            vo.f.f(((i) iVar.o()).f99991g, 0, iArr, i14);
            i12 = i14 + 5;
        }
        return new a(i11, iArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new j(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new j(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new i(bigInteger);
    }

    public int v() {
        return f99964r.bitLength();
    }

    public i w() {
        return this.f99967q;
    }
}
