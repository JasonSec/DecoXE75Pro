package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;
import vo.l;

public class o2 extends e.b {

    /* renamed from: s  reason: collision with root package name */
    private static final int f100078s = 6;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100079t = {new l2(d.f100195b)};

    /* renamed from: r  reason: collision with root package name */
    protected p2 f100080r = new p2(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100081a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f100082b;

        a(int i10, long[] jArr) {
            this.f100081a = i10;
            this.f100082b = jArr;
        }

        private i d(long[] jArr, long[] jArr2) {
            return o2.this.j(new l2(jArr), new l2(jArr2), o2.f100079t);
        }

        public int a() {
            return this.f100081a;
        }

        public i b(int i10) {
            long[] c10 = l.c();
            long[] c11 = l.c();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100081a; i12++) {
                long j10 = (long) (((i12 ^ i10) - 1) >> 31);
                for (int i13 = 0; i13 < 7; i13++) {
                    long j11 = c10[i13];
                    long[] jArr = this.f100082b;
                    c10[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    c11[i13] = c11[i13] ^ (jArr[(i11 + 7) + i13] & j10);
                }
                i11 += 14;
            }
            return d(c10, c11);
        }

        public i c(int i10) {
            long[] c10 = l.c();
            long[] c11 = l.c();
            int i11 = i10 * 7 * 2;
            for (int i12 = 0; i12 < 7; i12++) {
                long[] jArr = this.f100082b;
                c10[i12] = jArr[i11 + i12];
                c11[i12] = jArr[i11 + 7 + i12];
            }
            return d(c10, c11);
        }
    }

    public o2() {
        super(409, 87, 0, 0);
        this.f100210b = n(BigInteger.valueOf(1));
        this.f100211c = n(new BigInteger(1, h.d("0021A5C2C8EE9FEB5C4B9A753B7B476B7FD6422EF1F3DD674761FA99D6AC27C8A9A197B272822F6CD57A55AA4F50AE317B13545F")));
        this.f100212d = new BigInteger(1, h.d("010000000000000000000000000000000000000000000000000001E2AAD6A612F33307BE5FA47C3C9E052F838164CD37D9A21173"));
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
        return 87;
    }

    public int R() {
        return 0;
    }

    public int S() {
        return 0;
    }

    public int T() {
        return 409;
    }

    public boolean U() {
        return true;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new o2();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        long[] jArr = new long[(i11 * 7 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            l.a(((l2) iVar.n()).f100039g, 0, jArr, i12);
            int i14 = i12 + 7;
            l.a(((l2) iVar.o()).f100039g, 0, jArr, i14);
            i12 = i14 + 7;
        }
        return new a(i11, jArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new p2(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new p2(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new l2(bigInteger);
    }

    public int v() {
        return 409;
    }

    public i w() {
        return this.f100080r;
    }
}
