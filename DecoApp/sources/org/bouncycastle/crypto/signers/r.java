package org.bouncycastle.crypto.signers;

import java.security.SecureRandom;
import kotlin.jvm.internal.n;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.f0;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.a;

public class r implements f0 {
    public static final int A = 13260;
    public static final int B = 13516;
    public static final int C = 13772;
    public static final int D = 14028;
    public static final int E = 14284;

    /* renamed from: x  reason: collision with root package name */
    public static final int f67605x = 188;

    /* renamed from: y  reason: collision with root package name */
    public static final int f67606y = 12748;

    /* renamed from: z  reason: collision with root package name */
    public static final int f67607z = 13004;

    /* renamed from: g  reason: collision with root package name */
    private s f67608g;

    /* renamed from: h  reason: collision with root package name */
    private b f67609h;

    /* renamed from: i  reason: collision with root package name */
    private SecureRandom f67610i;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f67611j;

    /* renamed from: k  reason: collision with root package name */
    private int f67612k;

    /* renamed from: l  reason: collision with root package name */
    private int f67613l;

    /* renamed from: m  reason: collision with root package name */
    private int f67614m;

    /* renamed from: n  reason: collision with root package name */
    private byte[] f67615n;

    /* renamed from: o  reason: collision with root package name */
    private byte[] f67616o;

    /* renamed from: p  reason: collision with root package name */
    private int f67617p;

    /* renamed from: q  reason: collision with root package name */
    private int f67618q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f67619r;

    /* renamed from: s  reason: collision with root package name */
    private byte[] f67620s;

    /* renamed from: t  reason: collision with root package name */
    private byte[] f67621t;

    /* renamed from: u  reason: collision with root package name */
    private byte[] f67622u;

    /* renamed from: v  reason: collision with root package name */
    private int f67623v;

    /* renamed from: w  reason: collision with root package name */
    private int f67624w;

    public r(b bVar, s sVar, int i10) {
        this(bVar, sVar, i10, false);
    }

    public r(b bVar, s sVar, int i10, boolean z10) {
        int intValue;
        this.f67609h = bVar;
        this.f67608g = sVar;
        this.f67612k = sVar.e();
        this.f67618q = i10;
        if (z10) {
            intValue = 188;
        } else {
            Integer a10 = t.a(sVar);
            if (a10 != null) {
                intValue = a10.intValue();
            } else {
                throw new IllegalArgumentException("no valid trailer for digest: " + sVar.b());
            }
        }
        this.f67613l = intValue;
    }

    private void g(int i10, byte[] bArr) {
        bArr[0] = (byte) (i10 >>> 24);
        bArr[1] = (byte) (i10 >>> 16);
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) (i10 >>> 0);
    }

    private void h(long j10, byte[] bArr) {
        bArr[0] = (byte) ((int) (j10 >>> 56));
        bArr[1] = (byte) ((int) (j10 >>> 48));
        bArr[2] = (byte) ((int) (j10 >>> 40));
        bArr[3] = (byte) ((int) (j10 >>> 32));
        bArr[4] = (byte) ((int) (j10 >>> 24));
        bArr[5] = (byte) ((int) (j10 >>> 16));
        bArr[6] = (byte) ((int) (j10 >>> 8));
        bArr[7] = (byte) ((int) (j10 >>> 0));
    }

    private void i(byte[] bArr) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = 0;
        }
    }

    private boolean j(byte[] bArr, byte[] bArr2) {
        boolean z10 = this.f67617p == bArr2.length;
        for (int i10 = 0; i10 != bArr2.length; i10++) {
            if (bArr[i10] != bArr2[i10]) {
                z10 = false;
            }
        }
        return z10;
    }

    private byte[] k(byte[] bArr, int i10, int i11, int i12) {
        int i13;
        byte[] bArr2 = new byte[i12];
        byte[] bArr3 = new byte[this.f67612k];
        byte[] bArr4 = new byte[4];
        this.f67608g.reset();
        int i14 = 0;
        while (true) {
            i13 = this.f67612k;
            if (i14 >= i12 / i13) {
                break;
            }
            g(i14, bArr4);
            this.f67608g.update(bArr, i10, i11);
            this.f67608g.update(bArr4, 0, 4);
            this.f67608g.doFinal(bArr3, 0);
            int i15 = this.f67612k;
            System.arraycopy(bArr3, 0, bArr2, i14 * i15, i15);
            i14++;
        }
        if (i13 * i14 < i12) {
            g(i14, bArr4);
            this.f67608g.update(bArr, i10, i11);
            this.f67608g.update(bArr4, 0, 4);
            this.f67608g.doFinal(bArr3, 0);
            int i16 = this.f67612k;
            System.arraycopy(bArr3, 0, bArr2, i14 * i16, i12 - (i14 * i16));
        }
        return bArr2;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [org.bouncycastle.crypto.k] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0072  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(boolean r4, org.bouncycastle.crypto.k r5) {
        /*
            r3 = this;
            int r0 = r3.f67618q
            boolean r1 = r5 instanceof org.bouncycastle.crypto.params.w1
            if (r1 == 0) goto L_0x0017
            org.bouncycastle.crypto.params.w1 r5 = (org.bouncycastle.crypto.params.w1) r5
            org.bouncycastle.crypto.k r1 = r5.a()
            org.bouncycastle.crypto.params.e2 r1 = (org.bouncycastle.crypto.params.e2) r1
            if (r4 == 0) goto L_0x0043
            java.security.SecureRandom r5 = r5.b()
        L_0x0014:
            r3.f67610i = r5
            goto L_0x0043
        L_0x0017:
            boolean r1 = r5 instanceof org.bouncycastle.crypto.params.y1
            if (r1 == 0) goto L_0x0039
            org.bouncycastle.crypto.params.y1 r5 = (org.bouncycastle.crypto.params.y1) r5
            org.bouncycastle.crypto.k r0 = r5.a()
            r1 = r0
            org.bouncycastle.crypto.params.e2 r1 = (org.bouncycastle.crypto.params.e2) r1
            byte[] r5 = r5.b()
            r3.f67611j = r5
            int r0 = r5.length
            int r5 = r5.length
            int r2 = r3.f67618q
            if (r5 != r2) goto L_0x0031
            goto L_0x0043
        L_0x0031:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Fixed salt is of wrong length"
            r4.<init>(r5)
            throw r4
        L_0x0039:
            r1 = r5
            org.bouncycastle.crypto.params.e2 r1 = (org.bouncycastle.crypto.params.e2) r1
            if (r4 == 0) goto L_0x0043
            java.security.SecureRandom r5 = org.bouncycastle.crypto.n.f()
            goto L_0x0014
        L_0x0043:
            org.bouncycastle.crypto.b r5 = r3.f67609h
            r5.a(r4, r1)
            java.math.BigInteger r4 = r1.g()
            int r4 = r4.bitLength()
            r3.f67614m = r4
            int r4 = r4 + 7
            int r4 = r4 / 8
            byte[] r4 = new byte[r4]
            r3.f67615n = r4
            int r5 = r3.f67613l
            r1 = 188(0xbc, float:2.63E-43)
            int r4 = r4.length
            if (r5 != r1) goto L_0x0072
            org.bouncycastle.crypto.s r5 = r3.f67608g
            int r5 = r5.e()
            int r4 = r4 - r5
            int r4 = r4 - r0
            int r4 = r4 + -1
            int r4 = r4 + -1
            byte[] r4 = new byte[r4]
            r3.f67616o = r4
            goto L_0x0082
        L_0x0072:
            org.bouncycastle.crypto.s r5 = r3.f67608g
            int r5 = r5.e()
            int r4 = r4 - r5
            int r4 = r4 - r0
            int r4 = r4 + -1
            int r4 = r4 + -2
            byte[] r4 = new byte[r4]
            r3.f67616o = r4
        L_0x0082:
            r3.reset()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.r.a(boolean, org.bouncycastle.crypto.k):void");
    }

    public boolean b(byte[] bArr) {
        int i10 = this.f67612k;
        byte[] bArr2 = new byte[i10];
        this.f67608g.doFinal(bArr2, 0);
        byte[] bArr3 = this.f67621t;
        if (bArr3 == null) {
            try {
                d(bArr);
            } catch (Exception unused) {
                return false;
            }
        } else if (!a.g(bArr3, bArr)) {
            throw new IllegalStateException("updateWithRecoveredMessage called on different signature");
        }
        byte[] bArr4 = this.f67622u;
        int i11 = this.f67623v;
        int i12 = this.f67624w;
        this.f67621t = null;
        this.f67622u = null;
        byte[] bArr5 = new byte[8];
        h((long) (this.f67620s.length * 8), bArr5);
        this.f67608g.update(bArr5, 0, 8);
        byte[] bArr6 = this.f67620s;
        if (bArr6.length != 0) {
            this.f67608g.update(bArr6, 0, bArr6.length);
        }
        this.f67608g.update(bArr2, 0, i10);
        byte[] bArr7 = this.f67611j;
        if (bArr7 != null) {
            this.f67608g.update(bArr7, 0, bArr7.length);
        } else {
            this.f67608g.update(bArr4, i11 + this.f67620s.length, this.f67618q);
        }
        int e10 = this.f67608g.e();
        byte[] bArr8 = new byte[e10];
        this.f67608g.doFinal(bArr8, 0);
        int length = (bArr4.length - i12) - e10;
        boolean z10 = true;
        for (int i13 = 0; i13 != e10; i13++) {
            if (bArr8[i13] != bArr4[length + i13]) {
                z10 = false;
            }
        }
        i(bArr4);
        i(bArr8);
        if (!z10) {
            this.f67619r = false;
            this.f67617p = 0;
            i(this.f67620s);
            return false;
        } else if (this.f67617p == 0 || j(this.f67616o, this.f67620s)) {
            this.f67617p = 0;
            i(this.f67616o);
            return true;
        } else {
            this.f67617p = 0;
            i(this.f67616o);
            return false;
        }
    }

    public byte[] c() throws CryptoException {
        int e10 = this.f67608g.e();
        byte[] bArr = new byte[e10];
        this.f67608g.doFinal(bArr, 0);
        byte[] bArr2 = new byte[8];
        h((long) (this.f67617p * 8), bArr2);
        this.f67608g.update(bArr2, 0, 8);
        this.f67608g.update(this.f67616o, 0, this.f67617p);
        this.f67608g.update(bArr, 0, e10);
        byte[] bArr3 = this.f67611j;
        if (bArr3 == null) {
            bArr3 = new byte[this.f67618q];
            this.f67610i.nextBytes(bArr3);
        }
        this.f67608g.update(bArr3, 0, bArr3.length);
        int e11 = this.f67608g.e();
        byte[] bArr4 = new byte[e11];
        this.f67608g.doFinal(bArr4, 0);
        boolean z10 = true;
        int i10 = this.f67613l == 188 ? 1 : 2;
        byte[] bArr5 = this.f67615n;
        int length = bArr5.length;
        int i11 = this.f67617p;
        int length2 = ((((length - i11) - bArr3.length) - this.f67612k) - i10) - 1;
        bArr5[length2] = 1;
        int i12 = length2 + 1;
        System.arraycopy(this.f67616o, 0, bArr5, i12, i11);
        System.arraycopy(bArr3, 0, this.f67615n, i12 + this.f67617p, bArr3.length);
        byte[] k10 = k(bArr4, 0, e11, (this.f67615n.length - this.f67612k) - i10);
        for (int i13 = 0; i13 != k10.length; i13++) {
            byte[] bArr6 = this.f67615n;
            bArr6[i13] = (byte) (bArr6[i13] ^ k10[i13]);
        }
        byte[] bArr7 = this.f67615n;
        int length3 = bArr7.length;
        int i14 = this.f67612k;
        System.arraycopy(bArr4, 0, bArr7, (length3 - i14) - i10, i14);
        int i15 = this.f67613l;
        if (i15 == 188) {
            byte[] bArr8 = this.f67615n;
            bArr8[bArr8.length - 1] = u.f67656t;
        } else {
            byte[] bArr9 = this.f67615n;
            bArr9[bArr9.length - 2] = (byte) (i15 >>> 8);
            bArr9[bArr9.length - 1] = (byte) i15;
        }
        byte[] bArr10 = this.f67615n;
        bArr10[0] = (byte) (bArr10[0] & n.f92537c);
        byte[] d10 = this.f67609h.d(bArr10, 0, bArr10.length);
        int i16 = this.f67617p;
        byte[] bArr11 = new byte[i16];
        this.f67620s = bArr11;
        byte[] bArr12 = this.f67616o;
        if (i16 > bArr12.length) {
            z10 = false;
        }
        this.f67619r = z10;
        System.arraycopy(bArr12, 0, bArr11, 0, bArr11.length);
        i(this.f67616o);
        i(this.f67615n);
        this.f67617p = 0;
        return d10;
    }

    public void d(byte[] bArr) throws InvalidCipherTextException {
        int i10;
        byte[] d10 = this.f67609h.d(bArr, 0, bArr.length);
        int length = d10.length;
        int i11 = this.f67614m;
        if (length < (i11 + 7) / 8) {
            int i12 = (i11 + 7) / 8;
            byte[] bArr2 = new byte[i12];
            System.arraycopy(d10, 0, bArr2, i12 - d10.length, d10.length);
            i(d10);
            d10 = bArr2;
        }
        boolean z10 = true;
        if (((d10[d10.length - 1] & 255) ^ u.f67656t) == 0) {
            i10 = 1;
        } else {
            i10 = 2;
            byte b10 = ((d10[d10.length - 2] & 255) << 8) | (d10[d10.length - 1] & 255);
            Integer a10 = t.a(this.f67608g);
            if (a10 != null) {
                int intValue = a10.intValue();
                if (!(b10 == intValue || (intValue == 15052 && b10 == 16588))) {
                    throw new IllegalStateException("signer initialised with wrong digest for trailer " + b10);
                }
            } else {
                throw new IllegalArgumentException("unrecognised hash in signature");
            }
        }
        this.f67608g.doFinal(new byte[this.f67612k], 0);
        int length2 = d10.length;
        int i13 = this.f67612k;
        byte[] k10 = k(d10, (length2 - i13) - i10, i13, (d10.length - i13) - i10);
        for (int i14 = 0; i14 != k10.length; i14++) {
            d10[i14] = (byte) (d10[i14] ^ k10[i14]);
        }
        d10[0] = (byte) (d10[0] & n.f92537c);
        int i15 = 0;
        while (i15 != d10.length && d10[i15] != 1) {
            i15++;
        }
        int i16 = i15 + 1;
        if (i16 >= d10.length) {
            i(d10);
        }
        if (i16 <= 1) {
            z10 = false;
        }
        this.f67619r = z10;
        byte[] bArr3 = new byte[((k10.length - i16) - this.f67618q)];
        this.f67620s = bArr3;
        System.arraycopy(d10, i16, bArr3, 0, bArr3.length);
        byte[] bArr4 = this.f67620s;
        System.arraycopy(bArr4, 0, this.f67616o, 0, bArr4.length);
        this.f67621t = bArr;
        this.f67622u = d10;
        this.f67623v = i16;
        this.f67624w = i10;
    }

    public boolean e() {
        return this.f67619r;
    }

    public byte[] f() {
        return this.f67620s;
    }

    public void reset() {
        this.f67608g.reset();
        this.f67617p = 0;
        byte[] bArr = this.f67616o;
        if (bArr != null) {
            i(bArr);
        }
        byte[] bArr2 = this.f67620s;
        if (bArr2 != null) {
            i(bArr2);
            this.f67620s = null;
        }
        this.f67619r = false;
        if (this.f67621t != null) {
            this.f67621t = null;
            i(this.f67622u);
            this.f67622u = null;
        }
    }

    public void update(byte b10) {
        if (this.f67621t == null) {
            int i10 = this.f67617p;
            byte[] bArr = this.f67616o;
            if (i10 < bArr.length) {
                this.f67617p = i10 + 1;
                bArr[i10] = b10;
                return;
            }
        }
        this.f67608g.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        if (this.f67621t == null) {
            while (i11 > 0 && this.f67617p < this.f67616o.length) {
                update(bArr[i10]);
                i10++;
                i11--;
            }
        }
        if (i11 > 0) {
            this.f67608g.update(bArr, i10, i11);
        }
    }
}
