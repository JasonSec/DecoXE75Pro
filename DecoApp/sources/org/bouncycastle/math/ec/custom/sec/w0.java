package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class w0 extends e.b {

    /* renamed from: s  reason: collision with root package name */
    private static final int f100161s = 6;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100162t = {new v0(d.f100195b)};

    /* renamed from: r  reason: collision with root package name */
    protected x0 f100163r = new x0(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100164a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f100165b;

        a(int i10, long[] jArr) {
            this.f100164a = i10;
            this.f100165b = jArr;
        }

        private i d(long[] jArr, long[] jArr2) {
            return w0.this.j(new v0(jArr), new v0(jArr2), w0.f100162t);
        }

        public int a() {
            return this.f100164a;
        }

        public i b(int i10) {
            long[] k10 = vo.e.k();
            long[] k11 = vo.e.k();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100164a; i12++) {
                long j10 = (long) (((i12 ^ i10) - 1) >> 31);
                for (int i13 = 0; i13 < 2; i13++) {
                    long j11 = k10[i13];
                    long[] jArr = this.f100165b;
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
                long[] jArr = this.f100165b;
                k10[i12] = jArr[i11 + i12];
                k11[i12] = jArr[i11 + 2 + i12];
            }
            return d(k10, k11);
        }
    }

    public w0() {
        super(113, 9, 0, 0);
        this.f100210b = n(new BigInteger(1, h.d("003088250CA6E7C7FE649CE85820F7")));
        this.f100211c = n(new BigInteger(1, h.d("00E8BEE4D3E2260744188BE0E9C723")));
        this.f100212d = new BigInteger(1, h.d("0100000000000000D9CCEC8A39E56F"));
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
        return new w0();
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
        return new x0(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new x0(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new v0(bigInteger);
    }

    public int v() {
        return 113;
    }

    public i w() {
        return this.f100163r;
    }
}
