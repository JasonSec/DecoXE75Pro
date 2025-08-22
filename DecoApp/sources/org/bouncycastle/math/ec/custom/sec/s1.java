package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class s1 extends e.b {

    /* renamed from: s  reason: collision with root package name */
    private static final int f100120s = 6;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100121t = {new p1(d.f100195b)};

    /* renamed from: r  reason: collision with root package name */
    protected t1 f100122r = new t1(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100123a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f100124b;

        a(int i10, long[] jArr) {
            this.f100123a = i10;
            this.f100124b = jArr;
        }

        private i d(long[] jArr, long[] jArr2) {
            return s1.this.j(new p1(jArr), new p1(jArr2), s1.f100121t);
        }

        public int a() {
            return this.f100123a;
        }

        public i b(int i10) {
            long[] m10 = vo.i.m();
            long[] m11 = vo.i.m();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100123a; i12++) {
                long j10 = (long) (((i12 ^ i10) - 1) >> 31);
                for (int i13 = 0; i13 < 4; i13++) {
                    long j11 = m10[i13];
                    long[] jArr = this.f100124b;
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
                long j10 = m10[i12];
                long[] jArr = this.f100124b;
                m10[i12] = j10 ^ jArr[i11 + i12];
                m11[i12] = m11[i12] ^ jArr[(i11 + 4) + i12];
            }
            return d(m10, m11);
        }
    }

    public s1() {
        super(193, 15, 0, 0);
        this.f100210b = n(new BigInteger(1, h.d("0163F35A5137C2CE3EA6ED8667190B0BC43ECD69977702709B")));
        this.f100211c = n(new BigInteger(1, h.d("00C9BB9E8927D4D64C377E2AB2856A5B16E3EFB7F61D4316AE")));
        this.f100212d = new BigInteger(1, h.d("010000000000000000000000015AAB561B005413CCD4EE99D5"));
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
        return new s1();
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
        return new t1(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new t1(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new p1(bigInteger);
    }

    public int v() {
        return 193;
    }

    public i w() {
        return this.f100122r;
    }
}
