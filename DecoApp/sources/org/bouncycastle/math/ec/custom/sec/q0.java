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

public class q0 extends e.c {

    /* renamed from: r  reason: collision with root package name */
    public static final BigInteger f100093r = s0.f100118h;

    /* renamed from: s  reason: collision with root package name */
    private static final int f100094s = 2;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100095t = {new s0(d.f100195b)};

    /* renamed from: q  reason: collision with root package name */
    protected t0 f100096q = new t0(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100097a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f100098b;

        a(int i10, int[] iArr) {
            this.f100097a = i10;
            this.f100098b = iArr;
        }

        private i d(int[] iArr, int[] iArr2) {
            return q0.this.j(new s0(iArr), new s0(iArr2), q0.f100095t);
        }

        public int a() {
            return this.f100097a;
        }

        public i b(int i10) {
            int[] D = o.D(17);
            int[] D2 = o.D(17);
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100097a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 17; i14++) {
                    int i15 = D[i14];
                    int[] iArr = this.f100098b;
                    D[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    D2[i14] = D2[i14] ^ (iArr[(i11 + 17) + i14] & i13);
                }
                i11 += 34;
            }
            return d(D, D2);
        }

        public i c(int i10) {
            int[] D = o.D(17);
            int[] D2 = o.D(17);
            int i11 = i10 * 17 * 2;
            for (int i12 = 0; i12 < 17; i12++) {
                int i13 = D[i12];
                int[] iArr = this.f100098b;
                D[i12] = i13 ^ iArr[i11 + i12];
                D2[i12] = D2[i12] ^ iArr[(i11 + 17) + i12];
            }
            return d(D, D2);
        }
    }

    public q0() {
        super(f100093r);
        this.f100210b = n(new BigInteger(1, h.d("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f100211c = n(new BigInteger(1, h.d("0051953EB9618E1C9A1F929A21A0B68540EEA2DA725B99B315F3B8B489918EF109E156193951EC7E937B1652C0BD3BB1BF073573DF883D2C34F1EF451FD46B503F00")));
        this.f100212d = new BigInteger(1, h.d("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFA51868783BF2F966B7FCC0148F709A5D03BB5C9B8899C47AEBB6FB71E91386409"));
        this.f100213e = BigInteger.valueOf(1);
        this.f100214f = 2;
    }

    public f F(SecureRandom secureRandom) {
        int[] D = o.D(17);
        r0.k(secureRandom, D);
        return new s0(D);
    }

    public f G(SecureRandom secureRandom) {
        int[] D = o.D(17);
        r0.l(secureRandom, D);
        return new s0(D);
    }

    public boolean H(int i10) {
        return i10 == 2;
    }

    public BigInteger M() {
        return f100093r;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new q0();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        int[] iArr = new int[(i11 * 17 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            o.x(17, ((s0) iVar.n()).f100119g, 0, iArr, i12);
            int i14 = i12 + 17;
            o.x(17, ((s0) iVar.o()).f100119g, 0, iArr, i14);
            i12 = i14 + 17;
        }
        return new a(i11, iArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new t0(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new t0(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new s0(bigInteger);
    }

    public int v() {
        return f100093r.bitLength();
    }

    public i w() {
        return this.f100096q;
    }
}
