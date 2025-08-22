package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import vo.h;

public class w extends e.c {

    /* renamed from: r  reason: collision with root package name */
    public static final BigInteger f100154r = y.f100179h;

    /* renamed from: s  reason: collision with root package name */
    private static final int f100155s = 2;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100156t = {new y(d.f100195b)};

    /* renamed from: q  reason: collision with root package name */
    protected z f100157q = new z(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100158a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f100159b;

        a(int i10, int[] iArr) {
            this.f100158a = i10;
            this.f100159b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return w.this.j(new y(iArr), new y(iArr2), w.f100156t);
        }

        public int a() {
            return this.f100158a;
        }

        public i b(int i10) {
            int[] j10 = h.j();
            int[] j11 = h.j();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100158a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 7; i14++) {
                    int i15 = j10[i14];
                    int[] iArr = this.f100159b;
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
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100158a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 7; i14++) {
                    int i15 = j10[i14];
                    int[] iArr = this.f100159b;
                    j10[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    j11[i14] = j11[i14] ^ (iArr[(i11 + 7) + i14] & i13);
                }
                i11 += 14;
            }
            return d(j10, j11);
        }
    }

    public w() {
        super(f100154r);
        this.f100210b = n(d.f100194a);
        this.f100211c = n(BigInteger.valueOf(5));
        this.f100212d = new BigInteger(1, org.bouncycastle.util.encoders.h.d("010000000000000000000000000001DCE8D2EC6184CAF0A971769FB1F7"));
        this.f100213e = BigInteger.valueOf(1);
        this.f100214f = 2;
    }

    public f F(SecureRandom secureRandom) {
        int[] j10 = h.j();
        x.k(secureRandom, j10);
        return new y(j10);
    }

    public f G(SecureRandom secureRandom) {
        int[] j10 = h.j();
        x.l(secureRandom, j10);
        return new y(j10);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    public BigInteger M() {
        return f100154r;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new w();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        int[] iArr = new int[(i11 * 7 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            h.h(((y) iVar.n()).f100181g, 0, iArr, i12);
            int i14 = i12 + 7;
            h.h(((y) iVar.o()).f100181g, 0, iArr, i14);
            i12 = i14 + 7;
        }
        return new a(i11, iArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new z(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new z(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new y(bigInteger);
    }

    public int v() {
        return f100154r.bitLength();
    }

    public i w() {
        return this.f100157q;
    }
}
