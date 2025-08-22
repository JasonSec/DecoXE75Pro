package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import jcifs.smb.e1;
import org.bouncycastle.math.ec.c0;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class w1 extends e.b {

    /* renamed from: s  reason: collision with root package name */
    private static final int f100167s = 6;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100168t = {new v1(d.f100195b)};

    /* renamed from: r  reason: collision with root package name */
    protected x1 f100169r = new x1(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100170a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f100171b;

        a(int i10, long[] jArr) {
            this.f100170a = i10;
            this.f100171b = jArr;
        }

        private i d(long[] jArr, long[] jArr2) {
            return w1.this.j(new v1(jArr), new v1(jArr2), w1.f100168t);
        }

        public int a() {
            return this.f100170a;
        }

        public i b(int i10) {
            long[] m10 = vo.i.m();
            long[] m11 = vo.i.m();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100170a; i12++) {
                long j10 = (long) (((i12 ^ i10) - 1) >> 31);
                for (int i13 = 0; i13 < 4; i13++) {
                    long j11 = m10[i13];
                    long[] jArr = this.f100171b;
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
                long[] jArr = this.f100171b;
                m10[i12] = jArr[i11 + i12];
                m11[i12] = jArr[i11 + 4 + i12];
            }
            return d(m10, m11);
        }
    }

    public w1() {
        super(e1.Z2, 74, 0, 0);
        this.f100210b = n(BigInteger.valueOf(0));
        this.f100211c = n(BigInteger.valueOf(1));
        this.f100212d = new BigInteger(1, h.d("8000000000000000000000000000069D5BB915BCD46EFB1AD5F173ABDF"));
        this.f100213e = BigInteger.valueOf(4);
        this.f100214f = 6;
    }

    public boolean H(int i10) {
        return i10 == 6;
    }

    public boolean N() {
        return true;
    }

    public int Q() {
        return 74;
    }

    public int R() {
        return 0;
    }

    public int S() {
        return 0;
    }

    public int T() {
        return e1.Z2;
    }

    public boolean U() {
        return true;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new w1();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        long[] jArr = new long[(i11 * 4 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            vo.i.j(((v1) iVar.n()).f100153g, 0, jArr, i12);
            int i14 = i12 + 4;
            vo.i.j(((v1) iVar.o()).f100153g, 0, jArr, i14);
            i12 = i14 + 4;
        }
        return new a(i11, jArr);
    }

    /* access modifiers changed from: protected */
    public org.bouncycastle.math.ec.h g() {
        return new c0();
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new x1(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new x1(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new v1(bigInteger);
    }

    public int v() {
        return e1.Z2;
    }

    public i w() {
        return this.f100169r;
    }
}
