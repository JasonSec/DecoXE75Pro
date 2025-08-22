package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.c0;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class c2 extends e.b {

    /* renamed from: s  reason: collision with root package name */
    private static final int f99928s = 6;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f99929t = {new b2(d.f100195b)};

    /* renamed from: r  reason: collision with root package name */
    protected d2 f99930r = new d2(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f99931a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f99932b;

        a(int i10, long[] jArr) {
            this.f99931a = i10;
            this.f99932b = jArr;
        }

        private i d(long[] jArr, long[] jArr2) {
            return c2.this.j(new b2(jArr), new b2(jArr2), c2.f99929t);
        }

        public int a() {
            return this.f99931a;
        }

        public i b(int i10) {
            long[] m10 = vo.i.m();
            long[] m11 = vo.i.m();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f99931a; i12++) {
                long j10 = (long) (((i12 ^ i10) - 1) >> 31);
                for (int i13 = 0; i13 < 4; i13++) {
                    long j11 = m10[i13];
                    long[] jArr = this.f99932b;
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
                long[] jArr = this.f99932b;
                m10[i12] = jArr[i11 + i12];
                m11[i12] = jArr[i11 + 4 + i12];
            }
            return d(m10, m11);
        }
    }

    public c2() {
        super(org.apache.commons.net.telnet.f.f95301r, 158, 0, 0);
        this.f100210b = n(BigInteger.valueOf(0));
        this.f100211c = n(BigInteger.valueOf(1));
        this.f100212d = new BigInteger(1, h.d("2000000000000000000000000000005A79FEC67CB6E91F1C1DA800E478A5"));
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
        return 158;
    }

    public int R() {
        return 0;
    }

    public int S() {
        return 0;
    }

    public int T() {
        return org.apache.commons.net.telnet.f.f95301r;
    }

    public boolean U() {
        return true;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new c2();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        long[] jArr = new long[(i11 * 4 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            vo.i.j(((b2) iVar.n()).f99917g, 0, jArr, i12);
            int i14 = i12 + 4;
            vo.i.j(((b2) iVar.o()).f99917g, 0, jArr, i14);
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
        return new d2(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new d2(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new b2(bigInteger);
    }

    public int v() {
        return org.apache.commons.net.telnet.f.f95301r;
    }

    public i w() {
        return this.f99930r;
    }
}
