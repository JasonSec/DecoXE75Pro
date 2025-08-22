package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class q1 extends e.b {

    /* renamed from: s  reason: collision with root package name */
    private static final int f100100s = 6;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100101t = {new p1(d.f100195b)};

    /* renamed from: r  reason: collision with root package name */
    protected r1 f100102r = new r1(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100103a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f100104b;

        a(int i10, long[] jArr) {
            this.f100103a = i10;
            this.f100104b = jArr;
        }

        private i d(long[] jArr, long[] jArr2) {
            return q1.this.j(new p1(jArr), new p1(jArr2), q1.f100101t);
        }

        public int a() {
            return this.f100103a;
        }

        public i b(int i10) {
            long[] m10 = vo.i.m();
            long[] m11 = vo.i.m();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100103a; i12++) {
                long j10 = (long) (((i12 ^ i10) - 1) >> 31);
                for (int i13 = 0; i13 < 4; i13++) {
                    long j11 = m10[i13];
                    long[] jArr = this.f100104b;
                    m10[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    m11[i13] = m11[i13] ^ (jArr[(i11 + 4) + i13] & j10);
                }
                i11 += 8;
            }
            return d(m10, m11);
        }

        public i c(int i10) {
            long[] m10 = vo.i.m();
            long[] m11 = vo.i.m();
            int i11 = i10 * 4 * 2;
            for (int i12 = 0; i12 < 4; i12++) {
                long[] jArr = this.f100104b;
                m10[i12] = jArr[i11 + i12];
                m11[i12] = jArr[i11 + 4 + i12];
            }
            return d(m10, m11);
        }
    }

    public q1() {
        super(193, 15, 0, 0);
        this.f100210b = n(new BigInteger(1, h.d("0017858FEB7A98975169E171F77B4087DE098AC8A911DF7B01")));
        this.f100211c = n(new BigInteger(1, h.d("00FDFB49BFE6C3A89FACADAA7A1E5BBC7CC1C2E5D831478814")));
        this.f100212d = new BigInteger(1, h.d("01000000000000000000000000C7F34A778F443ACC920EBA49"));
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
        return 15;
    }

    public int R() {
        return 0;
    }

    public int S() {
        return 0;
    }

    public int T() {
        return 193;
    }

    public boolean U() {
        return true;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new q1();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        long[] jArr = new long[(i11 * 4 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            vo.i.j(((p1) iVar.n()).f100090g, 0, jArr, i12);
            int i14 = i12 + 4;
            vo.i.j(((p1) iVar.o()).f100090g, 0, jArr, i14);
            i12 = i14 + 4;
        }
        return new a(i11, jArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new r1(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new r1(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new p1(bigInteger);
    }

    public int v() {
        return 193;
    }

    public i w() {
        return this.f100102r;
    }
}
