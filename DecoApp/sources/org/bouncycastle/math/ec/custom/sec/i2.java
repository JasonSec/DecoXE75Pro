package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;
import vo.j;

public class i2 extends e.b {

    /* renamed from: s  reason: collision with root package name */
    private static final int f100005s = 6;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final f[] f100006t = {new f2(d.f100195b)};

    /* renamed from: r  reason: collision with root package name */
    protected j2 f100007r = new j2(this, (f) null, (f) null);

    class a extends org.bouncycastle.math.ec.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100008a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f100009b;

        a(int i10, long[] jArr) {
            this.f100008a = i10;
            this.f100009b = jArr;
        }

        private i d(long[] jArr, long[] jArr2) {
            return i2.this.j(new f2(jArr), new f2(jArr2), i2.f100006t);
        }

        public int a() {
            return this.f100008a;
        }

        public i b(int i10) {
            long[] c10 = j.c();
            long[] c11 = j.c();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f100008a; i12++) {
                long j10 = (long) (((i12 ^ i10) - 1) >> 31);
                for (int i13 = 0; i13 < 5; i13++) {
                    long j11 = c10[i13];
                    long[] jArr = this.f100009b;
                    c10[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    c11[i13] = c11[i13] ^ (jArr[(i11 + 5) + i13] & j10);
                }
                i11 += 10;
            }
            return d(c10, c11);
        }

        public i c(int i10) {
            long[] c10 = j.c();
            long[] c11 = j.c();
            int i11 = i10 * 5 * 2;
            for (int i12 = 0; i12 < 5; i12++) {
                long[] jArr = this.f100009b;
                c10[i12] = jArr[i11 + i12];
                c11[i12] = jArr[i11 + 5 + i12];
            }
            return d(c10, c11);
        }
    }

    public i2() {
        super(283, 5, 7, 12);
        this.f100210b = n(BigInteger.valueOf(1));
        this.f100211c = n(new BigInteger(1, h.d("027B680AC8B8596DA5A4AF8A19A0303FCA97FD7645309FA2A581485AF6263E313B79A2F5")));
        this.f100212d = new BigInteger(1, h.d("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEF90399660FC938A90165B042A7CEFADB307"));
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
        return 5;
    }

    public int R() {
        return 7;
    }

    public int S() {
        return 12;
    }

    public int T() {
        return 283;
    }

    public boolean U() {
        return false;
    }

    /* access modifiers changed from: protected */
    public e d() {
        return new i2();
    }

    public g f(i[] iVarArr, int i10, int i11) {
        long[] jArr = new long[(i11 * 5 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            j.a(((f2) iVar.n()).f99963g, 0, jArr, i12);
            int i14 = i12 + 5;
            j.a(((f2) iVar.o()).f99963g, 0, jArr, i14);
            i12 = i14 + 5;
        }
        return new a(i11, jArr);
    }

    /* access modifiers changed from: protected */
    public i i(f fVar, f fVar2) {
        return new j2(this, fVar, fVar2);
    }

    /* access modifiers changed from: protected */
    public i j(f fVar, f fVar2, f[] fVarArr) {
        return new j2(this, fVar, fVar2, fVarArr);
    }

    public f n(BigInteger bigInteger) {
        return new f2(bigInteger);
    }

    public int v() {
        return 283;
    }

    public i w() {
        return this.f100007r;
    }
}
