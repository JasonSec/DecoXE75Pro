package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class y0 extends e.b {

    /* renamed from: s  reason: collision with root package name */
    private static final int f100182s = 6;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100183t = {new v0(d.f100195b)};

    /* renamed from: r  reason: collision with root package name */
    protected z0 f100184r = new z0(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100185a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f100186b;

        a(int i10, long[] jArr) {
            this.f100185a = i10;
            this.f100186b = jArr;
        }

        private i d(long[] jArr, long[] jArr2) {
            return y0.this.j(new v0(jArr), new v0(jArr2), y0.f100183t);
        }

        public int a() {
            return this.f100185a;
        }

        public i b(int i10) {
            long[] k10 = vo.e.k();
            long[] k11 = vo.e.k();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100185a; i12++) {
                long j10 = (long) (((i12 ^ i10) - 1) >> 31);
                for (int i13 = 0; i13 < 2; i13++) {
                    long j11 = k10[i13];
                    long[] jArr = this.f100186b;
                    k10[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    k11[i13] = k11[i13] ^ (jArr[(i11 + 2) + i13] & j10);
                }
                i11 += 4;
            }
            return d(k10, k11);
        }

        public i c(int i10) {
            long[] k10 = vo.e.k();
            long[] k11 = vo.e.k();
            int i11 = i10 * 2 * 2;
            for (int i12 = 0; i12 < 2; i12++) {
                long[] jArr = this.f100186b;
                k10[i12] = jArr[i11 + i12];
                k11[i12] = jArr[i11 + 2 + i12];
            }
            return d(k10, k11);
        }
    }

    public y0() {
        super(113, 9, 0, 0);
        this.f100210b = n(new BigInteger(1, h.d("00689918DBEC7E5A0DD6DFC0AA55C7")));
        this.f100211c = n(new BigInteger(1, h.d("0095E9A9EC9B297BD4BF36E059184F")));
        this.f100212d = new BigInteger(1, h.d("010000000000000108789B2496AF93"));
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
        return 9;
    }

    public int R() {
        return 0;
    }

    public int S() {
        return 0;
    }

    public int T() {
        return 113;
    }

    public boolean U() {
        return true;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new y0();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        long[] jArr = new long[(i11 * 2 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            vo.e.h(((v0) iVar.n()).f100152g, 0, jArr, i12);
            int i14 = i12 + 2;
            vo.e.h(((v0) iVar.o()).f100152g, 0, jArr, i14);
            i12 = i14 + 2;
        }
        return new a(i11, jArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new z0(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new z0(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new v0(bigInteger);
    }

    public int v() {
        return 113;
    }

    public i w() {
        return this.f100184r;
    }
}
