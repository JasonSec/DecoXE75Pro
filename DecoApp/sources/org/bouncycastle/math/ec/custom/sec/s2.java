package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.c0;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;
import vo.n;

public class s2 extends e.b {

    /* renamed from: s  reason: collision with root package name */
    private static final int f100126s = 6;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100127t = {new r2(d.f100195b)};

    /* renamed from: r  reason: collision with root package name */
    protected t2 f100128r = new t2(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100129a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f100130b;

        a(int i10, long[] jArr) {
            this.f100129a = i10;
            this.f100130b = jArr;
        }

        private i d(long[] jArr, long[] jArr2) {
            return s2.this.j(new r2(jArr), new r2(jArr2), s2.f100127t);
        }

        public int a() {
            return this.f100129a;
        }

        public i b(int i10) {
            long[] c10 = n.c();
            long[] c11 = n.c();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100129a; i12++) {
                long j10 = (long) (((i12 ^ i10) - 1) >> 31);
                for (int i13 = 0; i13 < 9; i13++) {
                    long j11 = c10[i13];
                    long[] jArr = this.f100130b;
                    c10[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    c11[i13] = c11[i13] ^ (jArr[(i11 + 9) + i13] & j10);
                }
                i11 += 18;
            }
            return d(c10, c11);
        }

        public i c(int i10) {
            long[] c10 = n.c();
            long[] c11 = n.c();
            int i11 = i10 * 9 * 2;
            for (int i12 = 0; i12 < 9; i12++) {
                long[] jArr = this.f100130b;
                c10[i12] = jArr[i11 + i12];
                c11[i12] = jArr[i11 + 9 + i12];
            }
            return d(c10, c11);
        }
    }

    public s2() {
        super(571, 2, 5, 10);
        this.f100210b = n(BigInteger.valueOf(0));
        this.f100211c = n(BigInteger.valueOf(1));
        this.f100212d = new BigInteger(1, h.d("020000000000000000000000000000000000000000000000000000000000000000000000131850E1F19A63E4B391A8DB917F4138B630D84BE5D639381E91DEB45CFE778F637C1001"));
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
        return 2;
    }

    public int R() {
        return 5;
    }

    public int S() {
        return 10;
    }

    public int T() {
        return 571;
    }

    public boolean U() {
        return false;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new s2();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        long[] jArr = new long[(i11 * 9 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            n.a(((r2) iVar.n()).f100110g, 0, jArr, i12);
            int i14 = i12 + 9;
            n.a(((r2) iVar.o()).f100110g, 0, jArr, i14);
            i12 = i14 + 9;
        }
        return new a(i11, jArr);
    }

    /* access modifiers changed from: protected */
    public org.bouncycastle.math.ec.h g() {
        return new c0();
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new t2(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new t2(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new r2(bigInteger);
    }

    public int v() {
        return 571;
    }

    public i w() {
        return this.f100128r;
    }
}
