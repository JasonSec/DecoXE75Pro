package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.engines.s1;
import org.bouncycastle.crypto.engines.u1;
import org.bouncycastle.crypto.k;

public final class w implements a0 {

    /* renamed from: h  reason: collision with root package name */
    private static final int f50650h = 128;

    /* renamed from: a  reason: collision with root package name */
    private final a f50651a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50652b;

    /* renamed from: c  reason: collision with root package name */
    private final int[] f50653c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f50654d;

    /* renamed from: e  reason: collision with root package name */
    private u1 f50655e;

    /* renamed from: f  reason: collision with root package name */
    private int f50656f;

    /* renamed from: g  reason: collision with root package name */
    private int f50657g;

    private static class a extends u1 {
        public a(int i10) {
            super(i10);
        }

        /* access modifiers changed from: package-private */
        public int y() {
            return super.u();
        }
    }

    public w(int i10) {
        this.f50651a = new a(i10);
        this.f50652b = i10;
        int i11 = i10 / 32;
        this.f50653c = new int[i11];
        this.f50654d = new int[(i11 + 1)];
    }

    private int d(int i10, int i11) {
        int[] iArr = this.f50654d;
        int i12 = this.f50656f;
        int i13 = iArr[(i12 + i10) % iArr.length];
        if (i11 == 0) {
            return i13;
        }
        int i14 = iArr[((i12 + i10) + 1) % iArr.length];
        return (i14 >>> (32 - i11)) | (i13 << i11);
    }

    private void e() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f50653c;
            if (i11 >= iArr.length) {
                break;
            }
            iArr[i11] = this.f50651a.y();
            i11++;
        }
        while (true) {
            int[] iArr2 = this.f50654d;
            if (i10 < iArr2.length - 1) {
                iArr2[i10] = this.f50651a.y();
                i10++;
            } else {
                this.f50656f = iArr2.length - 1;
                this.f50657g = 3;
                return;
            }
        }
    }

    private void f() {
        int i10 = (this.f50657g + 1) % 4;
        this.f50657g = i10;
        if (i10 == 0) {
            this.f50656f = (this.f50656f + 1) % this.f50654d.length;
        }
    }

    private void g() {
        int i10 = (this.f50657g + 1) % 4;
        this.f50657g = i10;
        if (i10 == 0) {
            this.f50654d[this.f50656f] = this.f50651a.y();
            this.f50656f = (this.f50656f + 1) % this.f50654d.length;
        }
    }

    private void h(int i10) {
        int i11 = 0;
        while (true) {
            int[] iArr = this.f50653c;
            if (i11 < iArr.length) {
                iArr[i11] = iArr[i11] ^ d(i11, i10);
                i11++;
            } else {
                return;
            }
        }
    }

    public void a(k kVar) {
        this.f50651a.a(true, kVar);
        this.f50655e = (u1) this.f50651a.copy();
        e();
    }

    public String b() {
        return "Zuc256Mac-" + this.f50652b;
    }

    public int c() {
        return this.f50652b / 8;
    }

    public int doFinal(byte[] bArr, int i10) {
        f();
        h(this.f50657g * 8);
        int i11 = 0;
        while (true) {
            int[] iArr = this.f50653c;
            if (i11 < iArr.length) {
                s1.r(iArr[i11], bArr, (i11 * 4) + i10);
                i11++;
            } else {
                reset();
                return c();
            }
        }
    }

    public void reset() {
        u1 u1Var = this.f50655e;
        if (u1Var != null) {
            this.f50651a.i(u1Var);
        }
        e();
    }

    public void update(byte b10) {
        g();
        int i10 = this.f50657g * 8;
        int i11 = 128;
        int i12 = 0;
        while (i11 > 0) {
            if ((b10 & i11) != 0) {
                h(i10 + i12);
            }
            i11 >>= 1;
            i12++;
        }
    }

    public void update(byte[] bArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            update(bArr[i10 + i12]);
        }
    }
}
