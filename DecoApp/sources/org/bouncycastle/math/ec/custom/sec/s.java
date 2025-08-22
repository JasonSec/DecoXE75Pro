package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;
import vo.g;

public class s extends e.c {

    /* renamed from: r  reason: collision with root package name */
    public static final BigInteger f100111r = u.f100138h;

    /* renamed from: s  reason: collision with root package name */
    private static final int f100112s = 2;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100113t = {new u(d.f100195b)};

    /* renamed from: q  reason: collision with root package name */
    protected v f100114q = new v(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100115a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f100116b;

        a(int i10, int[] iArr) {
            this.f100115a = i10;
            this.f100116b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return s.this.j(new u(iArr), new u(iArr2), s.f100113t);
        }

        public int a() {
            return this.f100115a;
        }

        public i b(int i10) {
            int[] j10 = g.j();
            int[] j11 = g.j();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100115a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 6; i14++) {
                    int i15 = j10[i14];
                    int[] iArr = this.f100116b;
                    j10[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    j11[i14] = j11[i14] ^ (iArr[(i11 + 6) + i14] & i13);
                }
                i11 += 12;
            }
            return d(j10, j11);
        }

        public i c(int i10) {
            int[] j10 = g.j();
            int[] j11 = g.j();
            int i11 = i10 * 6 * 2;
            for (int i12 = 0; i12 < 6; i12++) {
                int[] iArr = this.f100116b;
                j10[i12] = iArr[i11 + i12];
                j11[i12] = iArr[i11 + 6 + i12];
            }
            return d(j10, j11);
        }
    }

    public s() {
        super(f100111r);
        this.f100210b = n(new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFC")));
        this.f100211c = n(new BigInteger(1, h.d("64210519E59C80E70FA7E9AB72243049FEB8DEECC146B9B1")));
        this.f100212d = new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFF99DEF836146BC9B1B4D22831"));
        this.f100213e = BigInteger.valueOf(1);
        this.f100214f = 2;
    }

    public f F(SecureRandom secureRandom) {
        int[] j10 = g.j();
        t.l(secureRandom, j10);
        return new u(j10);
    }

    public f G(SecureRandom secureRandom) {
        int[] j10 = g.j();
        t.m(secureRandom, j10);
        return new u(j10);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    public BigInteger M() {
        return f100111r;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new s();
    }

    public org.bouncycastle.math.ec.g f(i[] iVarArr, int i10, int i11) {
        int[] iArr = new int[(i11 * 6 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            g.f(((u) iVar.n()).f100139g, 0, iArr, i12);
            int i14 = i12 + 6;
            g.f(((u) iVar.o()).f100139g, 0, iArr, i14);
            i12 = i14 + 6;
        }
        return new a(i11, iArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new v(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new v(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new u(bigInteger);
    }

    public int v() {
        return f100111r.bitLength();
    }

    public i w() {
        return this.f100114q;
    }
}
