package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.c0;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;
import vo.g;

public class i1 extends e.b {

    /* renamed from: s  reason: collision with root package name */
    private static final int f99999s = 6;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100000t = {new h1(d.f100195b)};

    /* renamed from: r  reason: collision with root package name */
    protected j1 f100001r = new j1(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100002a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f100003b;

        a(int i10, long[] jArr) {
            this.f100002a = i10;
            this.f100003b = jArr;
        }

        private i d(long[] jArr, long[] jArr2) {
            return i1.this.j(new h1(jArr), new h1(jArr2), i1.f100000t);
        }

        public int a() {
            return this.f100002a;
        }

        public i b(int i10) {
            long[] k10 = g.k();
            long[] k11 = g.k();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100002a; i12++) {
                long j10 = (long) (((i12 ^ i10) - 1) >> 31);
                for (int i13 = 0; i13 < 3; i13++) {
                    long j11 = k10[i13];
                    long[] jArr = this.f100003b;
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
                long[] jArr = this.f100003b;
                k10[i12] = jArr[i11 + i12];
                k11[i12] = jArr[i11 + 3 + i12];
            }
            return d(k10, k11);
        }
    }

    public i1() {
        super(163, 3, 6, 7);
        f n10 = n(BigInteger.valueOf(1));
        this.f100210b = n10;
        this.f100211c = n10;
        this.f100212d = new BigInteger(1, h.d("04000000000000000000020108A2E0CC0D99F8A5EF"));
        this.f100213e = BigInteger.valueOf(2);
        this.f100214f = 6;
    }

    public boolean H(int i10) {
        return i10 == 6;
    }

    public boolean N() {
        return true;
    }

    public int Q() {
        return 3;
    }

    public int R() {
        return 6;
    }

    public int S() {
        return 7;
    }

    public int T() {
        return 163;
    }

    public boolean U() {
        return false;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new i1();
    }

    public org.bouncycastle.math.ec.g f(i[] iVarArr, int i10, int i11) {
        long[] jArr = new long[(i11 * 3 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            g.h(((h1) iVar.n()).f99989g, 0, jArr, i12);
            int i14 = i12 + 3;
            g.h(((h1) iVar.o()).f99989g, 0, jArr, i14);
            i12 = i14 + 3;
        }
        return new a(i11, jArr);
    }

    /* access modifiers changed from: protected */
    public org.bouncycastle.math.ec.h g() {
        return new c0();
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new j1(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new j1(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new h1(bigInteger);
    }

    public int v() {
        return 163;
    }

    public i w() {
        return this.f100001r;
    }
}
