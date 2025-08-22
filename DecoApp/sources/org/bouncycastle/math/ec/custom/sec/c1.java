package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;
import vo.g;

public class c1 extends e.b {

    /* renamed from: s  reason: collision with root package name */
    private static final int f99922s = 6;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f99923t = {new b1(d.f100195b)};

    /* renamed from: r  reason: collision with root package name */
    protected d1 f99924r = new d1(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f99925a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f99926b;

        a(int i10, long[] jArr) {
            this.f99925a = i10;
            this.f99926b = jArr;
        }

        private i d(long[] jArr, long[] jArr2) {
            return c1.this.j(new b1(jArr), new b1(jArr2), c1.f99923t);
        }

        public int a() {
            return this.f99925a;
        }

        public i b(int i10) {
            long[] k10 = g.k();
            long[] k11 = g.k();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f99925a; i12++) {
                long j10 = (long) (((i12 ^ i10) - 1) >> 31);
                for (int i13 = 0; i13 < 3; i13++) {
                    long j11 = k10[i13];
                    long[] jArr = this.f99926b;
                    k10[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    k11[i13] = k11[i13] ^ (jArr[(i11 + 3) + i13] & j10);
                }
                i11 += 6;
            }
            return d(k10, k11);
        }

        public i c(int i10) {
            long[] k10 = g.k();
            long[] k11 = g.k();
            int i11 = i10 * 3 * 2;
            for (int i12 = 0; i12 < 3; i12++) {
                long[] jArr = this.f99926b;
                k10[i12] = jArr[i11 + i12];
                k11[i12] = jArr[i11 + 3 + i12];
            }
            return d(k10, k11);
        }
    }

    public c1() {
        super(131, 2, 3, 8);
        this.f100210b = n(new BigInteger(1, h.d("07A11B09A76B562144418FF3FF8C2570B8")));
        this.f100211c = n(new BigInteger(1, h.d("0217C05610884B63B9C6C7291678F9D341")));
        this.f100212d = new BigInteger(1, h.d("0400000000000000023123953A9464B54D"));
        this.f100213e = BigInteger.valueOf(2);
        this.f100214f = 6;
    }

    public boolean H(int i10) {
        return i10 == 6;
    }

    public boolean N() {
        return false;
    }

    public int Q() {
        return 2;
    }

    public int R() {
        return 3;
    }

    public int S() {
        return 8;
    }

    public int T() {
        return 131;
    }

    public boolean U() {
        return false;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new c1();
    }

    public org.bouncycastle.math.ec.g f(i[] iVarArr, int i10, int i11) {
        long[] jArr = new long[(i11 * 3 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            g.h(((b1) iVar.n()).f99916g, 0, jArr, i12);
            int i14 = i12 + 3;
            g.h(((b1) iVar.o()).f99916g, 0, jArr, i14);
            i12 = i14 + 3;
        }
        return new a(i11, jArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new d1(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new d1(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new b1(bigInteger);
    }

    public int v() {
        return 131;
    }

    public i w() {
        return this.f99924r;
    }
}
