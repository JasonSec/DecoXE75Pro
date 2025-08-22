package org.bouncycastle.crypto.modes;

import eo.c;
import eo.d;
import eo.e;
import eo.g;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.a;
import org.bouncycastle.util.o;

public class n implements a {

    /* renamed from: y  reason: collision with root package name */
    private static final int f50780y = 16;

    /* renamed from: a  reason: collision with root package name */
    private f f50781a;

    /* renamed from: b  reason: collision with root package name */
    private d f50782b;

    /* renamed from: c  reason: collision with root package name */
    private c f50783c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f50784d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f50785e;

    /* renamed from: f  reason: collision with root package name */
    private int f50786f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50787g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f50788h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f50789i;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f50790j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f50791k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f50792l;

    /* renamed from: m  reason: collision with root package name */
    private byte[] f50793m;

    /* renamed from: n  reason: collision with root package name */
    private byte[] f50794n;

    /* renamed from: o  reason: collision with root package name */
    private byte[] f50795o;

    /* renamed from: p  reason: collision with root package name */
    private byte[] f50796p;

    /* renamed from: q  reason: collision with root package name */
    private byte[] f50797q;

    /* renamed from: r  reason: collision with root package name */
    private int f50798r;

    /* renamed from: s  reason: collision with root package name */
    private int f50799s;

    /* renamed from: t  reason: collision with root package name */
    private long f50800t;

    /* renamed from: u  reason: collision with root package name */
    private byte[] f50801u;

    /* renamed from: v  reason: collision with root package name */
    private int f50802v;

    /* renamed from: w  reason: collision with root package name */
    private long f50803w;

    /* renamed from: x  reason: collision with root package name */
    private long f50804x;

    public n(f fVar) {
        this(fVar, (d) null);
    }

    public n(f fVar, d dVar) {
        if (fVar.getBlockSize() == 16) {
            dVar = dVar == null ? new g() : dVar;
            this.f50781a = fVar;
            this.f50782b = dVar;
            return;
        }
        throw new IllegalArgumentException("cipher required with a block size of 16.");
    }

    private void j() {
        if (this.f50785e) {
            return;
        }
        if (this.f50784d) {
            throw new IllegalStateException("GCM cipher cannot be reused for encryption");
        }
        throw new IllegalStateException("GCM cipher needs to be initialised");
    }

    private void k(byte[] bArr, byte[] bArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11 += 16) {
            n(bArr, bArr2, i11, Math.min(i10 - i11, 16));
        }
    }

    private void l(byte[] bArr, byte[] bArr2) {
        e.L(bArr, bArr2);
        this.f50782b.a(bArr);
    }

    private void m(byte[] bArr, byte[] bArr2, int i10) {
        e.M(bArr, bArr2, i10);
        this.f50782b.a(bArr);
    }

    private void n(byte[] bArr, byte[] bArr2, int i10, int i11) {
        e.N(bArr, bArr2, i10, i11);
        this.f50782b.a(bArr);
    }

    private void o(byte[] bArr) {
        int i10 = this.f50798r;
        if (i10 != 0) {
            this.f50798r = i10 - 1;
            byte[] bArr2 = this.f50797q;
            int i11 = (bArr2[15] & 255) + 1;
            bArr2[15] = (byte) i11;
            int i12 = (i11 >>> 8) + (bArr2[14] & 255);
            bArr2[14] = (byte) i12;
            int i13 = (i12 >>> 8) + (bArr2[13] & 255);
            bArr2[13] = (byte) i13;
            bArr2[12] = (byte) ((i13 >>> 8) + (bArr2[12] & 255));
            this.f50781a.d(bArr2, 0, bArr, 0);
            return;
        }
        throw new IllegalStateException("Attempt to process too many blocks");
    }

    private void p() {
        if (this.f50803w > 0) {
            System.arraycopy(this.f50795o, 0, this.f50796p, 0, 16);
            this.f50804x = this.f50803w;
        }
        int i10 = this.f50802v;
        if (i10 > 0) {
            n(this.f50796p, this.f50801u, 0, i10);
            this.f50804x += (long) this.f50802v;
        }
        if (this.f50804x > 0) {
            System.arraycopy(this.f50796p, 0, this.f50794n, 0, 16);
        }
    }

    private void q(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (bArr2.length - i11 >= 16) {
            if (this.f50800t == 0) {
                p();
            }
            byte[] bArr3 = new byte[16];
            o(bArr3);
            if (this.f50784d) {
                e.M(bArr3, bArr, i10);
                l(this.f50794n, bArr3);
                System.arraycopy(bArr3, 0, bArr2, i11, 16);
            } else {
                m(this.f50794n, bArr, i10);
                e.K(bArr3, 0, bArr, i10, bArr2, i11);
            }
            this.f50800t += 16;
            return;
        }
        throw new OutputLengthException("Output buffer too short");
    }

    private void r(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        byte[] bArr3 = new byte[16];
        o(bArr3);
        if (this.f50784d) {
            e.J(bArr, i10, bArr3, 0, i11);
            n(this.f50794n, bArr, i10, i11);
        } else {
            n(this.f50794n, bArr, i10, i11);
            e.J(bArr, i10, bArr3, 0, i11);
        }
        System.arraycopy(bArr, i10, bArr2, i12, i11);
        this.f50800t += (long) i11;
    }

    private void s(boolean z10) {
        this.f50781a.reset();
        this.f50794n = new byte[16];
        this.f50795o = new byte[16];
        this.f50796p = new byte[16];
        this.f50801u = new byte[16];
        this.f50802v = 0;
        this.f50803w = 0;
        this.f50804x = 0;
        this.f50797q = a.p(this.f50791k);
        this.f50798r = -2;
        this.f50799s = 0;
        this.f50800t = 0;
        byte[] bArr = this.f50792l;
        if (bArr != null) {
            a.d0(bArr, (byte) 0);
        }
        if (z10) {
            this.f50793m = null;
        }
        if (this.f50784d) {
            this.f50785e = false;
            return;
        }
        byte[] bArr2 = this.f50789i;
        if (bArr2 != null) {
            i(bArr2, 0, bArr2.length);
        }
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        n1 n1Var;
        byte[] bArr;
        byte[] bArr2;
        this.f50784d = z10;
        this.f50793m = null;
        this.f50785e = true;
        if (kVar instanceof org.bouncycastle.crypto.params.a) {
            org.bouncycastle.crypto.params.a aVar = (org.bouncycastle.crypto.params.a) kVar;
            bArr = aVar.d();
            this.f50789i = aVar.a();
            int c10 = aVar.c();
            if (c10 < 32 || c10 > 128 || c10 % 8 != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + c10);
            }
            this.f50786f = c10 / 8;
            n1Var = aVar.b();
        } else if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            bArr = v1Var.a();
            this.f50789i = null;
            this.f50786f = 16;
            n1Var = (n1) v1Var.b();
        } else {
            throw new IllegalArgumentException("invalid parameters passed to GCM");
        }
        this.f50792l = new byte[(z10 ? 16 : this.f50786f + 16)];
        if (bArr == null || bArr.length < 1) {
            throw new IllegalArgumentException("IV must be at least 1 byte");
        }
        if (z10 && (bArr2 = this.f50788h) != null && a.g(bArr2, bArr)) {
            if (n1Var != null) {
                byte[] bArr3 = this.f50787g;
                if (bArr3 != null && a.g(bArr3, n1Var.a())) {
                    throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
                }
            } else {
                throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
            }
        }
        this.f50788h = bArr;
        if (n1Var != null) {
            this.f50787g = n1Var.a();
        }
        if (n1Var != null) {
            this.f50781a.a(true, n1Var);
            byte[] bArr4 = new byte[16];
            this.f50790j = bArr4;
            this.f50781a.d(bArr4, 0, bArr4, 0);
            this.f50782b.init(this.f50790j);
            this.f50783c = null;
        } else if (this.f50790j == null) {
            throw new IllegalArgumentException("Key must be specified in initial init");
        }
        byte[] bArr5 = new byte[16];
        this.f50791k = bArr5;
        byte[] bArr6 = this.f50788h;
        if (bArr6.length == 12) {
            System.arraycopy(bArr6, 0, bArr5, 0, bArr6.length);
            this.f50791k[15] = 1;
        } else {
            k(bArr5, bArr6, bArr6.length);
            byte[] bArr7 = new byte[16];
            o.z(((long) this.f50788h.length) * 8, bArr7, 8);
            l(this.f50791k, bArr7);
        }
        this.f50794n = new byte[16];
        this.f50795o = new byte[16];
        this.f50796p = new byte[16];
        this.f50801u = new byte[16];
        this.f50802v = 0;
        this.f50803w = 0;
        this.f50804x = 0;
        this.f50797q = a.p(this.f50791k);
        this.f50798r = -2;
        this.f50799s = 0;
        this.f50800t = 0;
        byte[] bArr8 = this.f50789i;
        if (bArr8 != null) {
            i(bArr8, 0, bArr8.length);
        }
    }

    public String b() {
        return this.f50781a.b() + "/GCM";
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0033 A[LOOP:1: B:12:0x0031->B:13:0x0033, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int c(byte[] r8, int r9, int r10, byte[] r11, int r12) throws org.bouncycastle.crypto.DataLengthException {
        /*
            r7 = this;
            r7.j()
            int r0 = r8.length
            int r0 = r0 - r9
            if (r0 < r10) goto L_0x0074
            boolean r0 = r7.f50784d
            r1 = 16
            r2 = 0
            if (r0 == 0) goto L_0x0049
            int r0 = r7.f50799s
            if (r0 == 0) goto L_0x0030
        L_0x0012:
            if (r10 <= 0) goto L_0x0030
            int r10 = r10 + -1
            byte[] r0 = r7.f50792l
            int r3 = r7.f50799s
            int r4 = r9 + 1
            byte r9 = r8[r9]
            r0[r3] = r9
            int r3 = r3 + 1
            r7.f50799s = r3
            if (r3 != r1) goto L_0x002e
            r7.q(r0, r2, r11, r12)
            r7.f50799s = r2
            r0 = r1
            r9 = r4
            goto L_0x0031
        L_0x002e:
            r9 = r4
            goto L_0x0012
        L_0x0030:
            r0 = r2
        L_0x0031:
            if (r10 < r1) goto L_0x003f
            int r3 = r12 + r0
            r7.q(r8, r9, r11, r3)
            int r9 = r9 + 16
            int r10 = r10 + -16
            int r0 = r0 + 16
            goto L_0x0031
        L_0x003f:
            if (r10 <= 0) goto L_0x0073
            byte[] r11 = r7.f50792l
            java.lang.System.arraycopy(r8, r9, r11, r2, r10)
            r7.f50799s = r10
            goto L_0x0073
        L_0x0049:
            r0 = r2
            r3 = r0
        L_0x004b:
            if (r3 >= r10) goto L_0x0073
            byte[] r4 = r7.f50792l
            int r5 = r7.f50799s
            int r6 = r9 + r3
            byte r6 = r8[r6]
            r4[r5] = r6
            int r5 = r5 + 1
            r7.f50799s = r5
            int r6 = r4.length
            if (r5 != r6) goto L_0x0070
            int r5 = r12 + r0
            r7.q(r4, r2, r11, r5)
            byte[] r4 = r7.f50792l
            int r5 = r7.f50786f
            java.lang.System.arraycopy(r4, r1, r4, r2, r5)
            int r4 = r7.f50786f
            r7.f50799s = r4
            int r0 = r0 + 16
        L_0x0070:
            int r3 = r3 + 1
            goto L_0x004b
        L_0x0073:
            return r0
        L_0x0074:
            org.bouncycastle.crypto.DataLengthException r8 = new org.bouncycastle.crypto.DataLengthException
            java.lang.String r9 = "Input buffer too short"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.modes.n.c(byte[], int, int, byte[], int):int");
    }

    public int d(int i10) {
        int i11 = i10 + this.f50799s;
        if (!this.f50784d) {
            int i12 = this.f50786f;
            if (i11 < i12) {
                return 0;
            }
            i11 -= i12;
        }
        return i11 - (i11 % 16);
    }

    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, InvalidCipherTextException {
        j();
        if (this.f50800t == 0) {
            p();
        }
        int i11 = this.f50799s;
        if (!this.f50784d) {
            int i12 = this.f50786f;
            if (i11 >= i12) {
                i11 -= i12;
                if (bArr.length - i10 < i11) {
                    throw new OutputLengthException("Output buffer too short");
                }
            } else {
                throw new InvalidCipherTextException("data too short");
            }
        } else if (bArr.length - i10 < this.f50786f + i11) {
            throw new OutputLengthException("Output buffer too short");
        }
        if (i11 > 0) {
            r(this.f50792l, 0, i11, bArr, i10);
        }
        long j10 = this.f50803w;
        int i13 = this.f50802v;
        long j11 = j10 + ((long) i13);
        this.f50803w = j11;
        if (j11 > this.f50804x) {
            if (i13 > 0) {
                n(this.f50795o, this.f50801u, 0, i13);
            }
            if (this.f50804x > 0) {
                e.L(this.f50795o, this.f50796p);
            }
            long j12 = ((this.f50800t * 8) + 127) >>> 7;
            byte[] bArr2 = new byte[16];
            if (this.f50783c == null) {
                eo.a aVar = new eo.a();
                this.f50783c = aVar;
                aVar.init(this.f50790j);
            }
            this.f50783c.a(j12, bArr2);
            e.q(this.f50795o, bArr2);
            e.L(this.f50794n, this.f50795o);
        }
        byte[] bArr3 = new byte[16];
        o.z(this.f50803w * 8, bArr3, 0);
        o.z(this.f50800t * 8, bArr3, 8);
        l(this.f50794n, bArr3);
        byte[] bArr4 = new byte[16];
        this.f50781a.d(this.f50791k, 0, bArr4, 0);
        e.L(bArr4, this.f50794n);
        int i14 = this.f50786f;
        byte[] bArr5 = new byte[i14];
        this.f50793m = bArr5;
        System.arraycopy(bArr4, 0, bArr5, 0, i14);
        if (this.f50784d) {
            System.arraycopy(this.f50793m, 0, bArr, i10 + this.f50799s, this.f50786f);
            i11 += this.f50786f;
        } else {
            int i15 = this.f50786f;
            byte[] bArr6 = new byte[i15];
            System.arraycopy(this.f50792l, i11, bArr6, 0, i15);
            if (!a.I(this.f50793m, bArr6)) {
                throw new InvalidCipherTextException("mac check in GCM failed");
            }
        }
        s(false);
        return i11;
    }

    public int e(int i10) {
        int i11 = i10 + this.f50799s;
        if (this.f50784d) {
            return i11 + this.f50786f;
        }
        int i12 = this.f50786f;
        if (i11 < i12) {
            return 0;
        }
        return i11 - i12;
    }

    public f f() {
        return this.f50781a;
    }

    public int g(byte b10, byte[] bArr, int i10) throws DataLengthException {
        j();
        byte[] bArr2 = this.f50792l;
        int i11 = this.f50799s;
        bArr2[i11] = b10;
        int i12 = i11 + 1;
        this.f50799s = i12;
        if (i12 != bArr2.length) {
            return 0;
        }
        q(bArr2, 0, bArr, i10);
        if (this.f50784d) {
            this.f50799s = 0;
        } else {
            byte[] bArr3 = this.f50792l;
            System.arraycopy(bArr3, 16, bArr3, 0, this.f50786f);
            this.f50799s = this.f50786f;
        }
        return 16;
    }

    public byte[] getMac() {
        byte[] bArr = this.f50793m;
        return bArr == null ? new byte[this.f50786f] : a.p(bArr);
    }

    public void h(byte b10) {
        j();
        byte[] bArr = this.f50801u;
        int i10 = this.f50802v;
        bArr[i10] = b10;
        int i11 = i10 + 1;
        this.f50802v = i11;
        if (i11 == 16) {
            l(this.f50795o, bArr);
            this.f50802v = 0;
            this.f50803w += 16;
        }
    }

    public void i(byte[] bArr, int i10, int i11) {
        j();
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr2 = this.f50801u;
            int i13 = this.f50802v;
            bArr2[i13] = bArr[i10 + i12];
            int i14 = i13 + 1;
            this.f50802v = i14;
            if (i14 == 16) {
                l(this.f50795o, bArr2);
                this.f50802v = 0;
                this.f50803w += 16;
            }
        }
    }

    public void reset() {
        s(true);
    }
}
