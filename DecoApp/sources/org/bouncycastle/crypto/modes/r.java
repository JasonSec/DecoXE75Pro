package org.bouncycastle.crypto.modes;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;

public class r implements a {

    /* renamed from: o  reason: collision with root package name */
    private static final int f50842o = 4;

    /* renamed from: p  reason: collision with root package name */
    private static final int f50843p = 8;

    /* renamed from: q  reason: collision with root package name */
    private static final int f50844q = 512;

    /* renamed from: r  reason: collision with root package name */
    private static final int f50845r = 64;

    /* renamed from: a  reason: collision with root package name */
    private f f50846a;

    /* renamed from: b  reason: collision with root package name */
    private int f50847b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f50848c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50849d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50850e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50851f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50852g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f50853h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f50854i;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f50855j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f50856k;

    /* renamed from: l  reason: collision with root package name */
    private a f50857l;

    /* renamed from: m  reason: collision with root package name */
    private a f50858m;

    /* renamed from: n  reason: collision with root package name */
    private int f50859n;

    private class a extends ByteArrayOutputStream {
        public a() {
        }

        public byte[] a() {
            return this.buf;
        }
    }

    public r(f fVar) {
        this(fVar, 4);
    }

    public r(f fVar, int i10) {
        this.f50857l = new a();
        this.f50858m = new a();
        this.f50859n = 4;
        this.f50846a = fVar;
        this.f50847b = fVar.getBlockSize();
        this.f50852g = new byte[fVar.getBlockSize()];
        this.f50849d = new byte[fVar.getBlockSize()];
        this.f50850e = new byte[fVar.getBlockSize()];
        this.f50851f = new byte[fVar.getBlockSize()];
        this.f50853h = new byte[fVar.getBlockSize()];
        this.f50854i = new byte[fVar.getBlockSize()];
        this.f50855j = new byte[fVar.getBlockSize()];
        this.f50856k = new byte[fVar.getBlockSize()];
        p(i10);
    }

    private void j(byte[] bArr, int i10, int i11) {
        while (i11 > 0) {
            for (int i12 = 0; i12 < this.f50846a.getBlockSize(); i12++) {
                byte[] bArr2 = this.f50851f;
                bArr2[i12] = (byte) (bArr2[i12] ^ bArr[i10 + i12]);
            }
            f fVar = this.f50846a;
            byte[] bArr3 = this.f50851f;
            fVar.d(bArr3, 0, bArr3, 0);
            i11 -= this.f50846a.getBlockSize();
            i10 += this.f50846a.getBlockSize();
        }
    }

    private void k(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = 0;
        while (true) {
            byte[] bArr3 = this.f50856k;
            if (i13 >= bArr3.length) {
                break;
            }
            byte[] bArr4 = this.f50855j;
            bArr4[i13] = (byte) (bArr4[i13] + bArr3[i13]);
            i13++;
        }
        this.f50846a.d(this.f50855j, 0, this.f50854i, 0);
        for (int i14 = 0; i14 < this.f50846a.getBlockSize(); i14++) {
            bArr2[i12 + i14] = (byte) (this.f50854i[i14] ^ bArr[i10 + i14]);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0047 A[LOOP:0: B:21:0x0040->B:23:0x0047, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private byte l(boolean r4, int r5) {
        /*
            r3 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            java.lang.String r1 = "0"
            if (r4 == 0) goto L_0x000f
            java.lang.String r4 = "1"
            r0.append(r4)
            goto L_0x0012
        L_0x000f:
            r0.append(r1)
        L_0x0012:
            r4 = 8
            if (r5 == r4) goto L_0x0033
            r4 = 16
            if (r5 == r4) goto L_0x0030
            r4 = 32
            if (r5 == r4) goto L_0x002d
            r4 = 48
            if (r5 == r4) goto L_0x002a
            r4 = 64
            if (r5 == r4) goto L_0x0027
            goto L_0x0038
        L_0x0027:
            java.lang.String r4 = "110"
            goto L_0x0035
        L_0x002a:
            java.lang.String r4 = "101"
            goto L_0x0035
        L_0x002d:
            java.lang.String r4 = "100"
            goto L_0x0035
        L_0x0030:
            java.lang.String r4 = "011"
            goto L_0x0035
        L_0x0033:
            java.lang.String r4 = "010"
        L_0x0035:
            r0.append(r4)
        L_0x0038:
            int r4 = r3.f50859n
            int r4 = r4 + -1
            java.lang.String r4 = java.lang.Integer.toBinaryString(r4)
        L_0x0040:
            int r5 = r4.length()
            r2 = 4
            if (r5 >= r2) goto L_0x0056
            java.lang.StringBuffer r5 = new java.lang.StringBuffer
            r5.<init>(r4)
            r4 = 0
            java.lang.StringBuffer r4 = r5.insert(r4, r1)
            java.lang.String r4 = r4.toString()
            goto L_0x0040
        L_0x0056:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5 = 2
            int r4 = java.lang.Integer.parseInt(r4, r5)
            byte r4 = (byte) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.modes.r.l(boolean, int):byte");
    }

    private void m(int i10, byte[] bArr, int i11) {
        bArr[i11 + 3] = (byte) (i10 >> 24);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11] = (byte) i10;
    }

    private void n(byte[] bArr, int i10, int i11, int i12) {
        if (i11 - i10 < this.f50846a.getBlockSize()) {
            throw new IllegalArgumentException("authText buffer too short");
        } else if (i11 % this.f50846a.getBlockSize() == 0) {
            byte[] bArr2 = this.f50852g;
            System.arraycopy(bArr2, 0, this.f50853h, 0, (bArr2.length - this.f50859n) - 1);
            m(i12, this.f50854i, 0);
            System.arraycopy(this.f50854i, 0, this.f50853h, (this.f50852g.length - this.f50859n) - 1, 4);
            byte[] bArr3 = this.f50853h;
            bArr3[bArr3.length - 1] = l(true, this.f50847b);
            this.f50846a.d(this.f50853h, 0, this.f50851f, 0);
            m(i11, this.f50854i, 0);
            if (i11 <= this.f50846a.getBlockSize() - this.f50859n) {
                for (int i13 = 0; i13 < i11; i13++) {
                    byte[] bArr4 = this.f50854i;
                    int i14 = this.f50859n + i13;
                    bArr4[i14] = (byte) (bArr4[i14] ^ bArr[i10 + i13]);
                }
                for (int i15 = 0; i15 < this.f50846a.getBlockSize(); i15++) {
                    byte[] bArr5 = this.f50851f;
                    bArr5[i15] = (byte) (bArr5[i15] ^ this.f50854i[i15]);
                }
                f fVar = this.f50846a;
                byte[] bArr6 = this.f50851f;
                fVar.d(bArr6, 0, bArr6, 0);
                return;
            }
            for (int i16 = 0; i16 < this.f50846a.getBlockSize(); i16++) {
                byte[] bArr7 = this.f50851f;
                bArr7[i16] = (byte) (bArr7[i16] ^ this.f50854i[i16]);
            }
            f fVar2 = this.f50846a;
            byte[] bArr8 = this.f50851f;
            fVar2.d(bArr8, 0, bArr8, 0);
            while (i11 != 0) {
                for (int i17 = 0; i17 < this.f50846a.getBlockSize(); i17++) {
                    byte[] bArr9 = this.f50851f;
                    bArr9[i17] = (byte) (bArr9[i17] ^ bArr[i17 + i10]);
                }
                f fVar3 = this.f50846a;
                byte[] bArr10 = this.f50851f;
                fVar3.d(bArr10, 0, bArr10, 0);
                i10 += this.f50846a.getBlockSize();
                i11 -= this.f50846a.getBlockSize();
            }
        } else {
            throw new IllegalArgumentException("padding not supported");
        }
    }

    private void p(int i10) {
        if (i10 == 4 || i10 == 6 || i10 == 8) {
            this.f50859n = i10;
            return;
        }
        throw new IllegalArgumentException("Nb = 4 is recommended by DSTU7624 but can be changed to only 6 or 8 in this implementation");
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        k kVar2;
        if (kVar instanceof org.bouncycastle.crypto.params.a) {
            org.bouncycastle.crypto.params.a aVar = (org.bouncycastle.crypto.params.a) kVar;
            if (aVar.c() > 512 || aVar.c() < 64 || aVar.c() % 8 != 0) {
                throw new IllegalArgumentException("Invalid mac size specified");
            }
            this.f50852g = aVar.d();
            this.f50847b = aVar.c() / 8;
            this.f50849d = aVar.a();
            kVar2 = aVar.b();
        } else if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f50852g = v1Var.a();
            this.f50847b = this.f50846a.getBlockSize();
            this.f50849d = null;
            kVar2 = v1Var.b();
        } else {
            throw new IllegalArgumentException("Invalid parameters specified");
        }
        this.f50850e = new byte[this.f50847b];
        this.f50848c = z10;
        this.f50846a.a(true, kVar2);
        this.f50856k[0] = 1;
        byte[] bArr = this.f50849d;
        if (bArr != null) {
            i(bArr, 0, bArr.length);
        }
    }

    public String b() {
        return this.f50846a.b() + "/KCCM";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException, IllegalStateException {
        if (bArr.length >= i10 + i11) {
            this.f50858m.write(bArr, i10, i11);
            return 0;
        }
        throw new DataLengthException("input buffer too short");
    }

    public int d(int i10) {
        return i10;
    }

    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, InvalidCipherTextException {
        int o10 = o(this.f50858m.a(), 0, this.f50858m.size(), bArr, i10);
        reset();
        return o10;
    }

    public int e(int i10) {
        return i10 + this.f50847b;
    }

    public f f() {
        return this.f50846a;
    }

    public int g(byte b10, byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        this.f50858m.write(b10);
        return 0;
    }

    public byte[] getMac() {
        return org.bouncycastle.util.a.p(this.f50850e);
    }

    public void h(byte b10) {
        this.f50857l.write(b10);
    }

    public void i(byte[] bArr, int i10, int i11) {
        this.f50857l.write(bArr, i10, i11);
    }

    public int o(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IllegalStateException, InvalidCipherTextException {
        int i13;
        if (bArr.length - i10 < i11) {
            throw new DataLengthException("input buffer too short");
        } else if (bArr2.length - i12 >= i11) {
            if (this.f50857l.size() > 0) {
                if (this.f50848c) {
                    n(this.f50857l.a(), 0, this.f50857l.size(), this.f50858m.size());
                } else {
                    n(this.f50857l.a(), 0, this.f50857l.size(), this.f50858m.size() - this.f50847b);
                }
            }
            if (this.f50848c) {
                if (i11 % this.f50846a.getBlockSize() == 0) {
                    j(bArr, i10, i11);
                    this.f50846a.d(this.f50852g, 0, this.f50855j, 0);
                    int i14 = i11;
                    while (i14 > 0) {
                        k(bArr, i10, i11, bArr2, i12);
                        i14 -= this.f50846a.getBlockSize();
                        i10 += this.f50846a.getBlockSize();
                        i12 += this.f50846a.getBlockSize();
                    }
                    int i15 = 0;
                    while (true) {
                        byte[] bArr3 = this.f50856k;
                        if (i15 >= bArr3.length) {
                            break;
                        }
                        byte[] bArr4 = this.f50855j;
                        bArr4[i15] = (byte) (bArr4[i15] + bArr3[i15]);
                        i15++;
                    }
                    this.f50846a.d(this.f50855j, 0, this.f50854i, 0);
                    int i16 = 0;
                    while (true) {
                        int i17 = this.f50847b;
                        if (i16 < i17) {
                            bArr2[i12 + i16] = (byte) (this.f50854i[i16] ^ this.f50851f[i16]);
                            i16++;
                        } else {
                            System.arraycopy(this.f50851f, 0, this.f50850e, 0, i17);
                            reset();
                            return i11 + this.f50847b;
                        }
                    }
                } else {
                    throw new DataLengthException("partial blocks not supported");
                }
            } else if ((i11 - this.f50847b) % this.f50846a.getBlockSize() == 0) {
                this.f50846a.d(this.f50852g, 0, this.f50855j, 0);
                int blockSize = i11 / this.f50846a.getBlockSize();
                for (int i18 = 0; i18 < blockSize; i18++) {
                    k(bArr, i10, i11, bArr2, i12);
                    i10 += this.f50846a.getBlockSize();
                    i12 += this.f50846a.getBlockSize();
                }
                if (i11 > i10) {
                    int i19 = 0;
                    while (true) {
                        byte[] bArr5 = this.f50856k;
                        if (i19 >= bArr5.length) {
                            break;
                        }
                        byte[] bArr6 = this.f50855j;
                        bArr6[i19] = (byte) (bArr6[i19] + bArr5[i19]);
                        i19++;
                    }
                    this.f50846a.d(this.f50855j, 0, this.f50854i, 0);
                    int i20 = 0;
                    while (true) {
                        i13 = this.f50847b;
                        if (i20 >= i13) {
                            break;
                        }
                        bArr2[i12 + i20] = (byte) (this.f50854i[i20] ^ bArr[i10 + i20]);
                        i20++;
                    }
                    i12 += i13;
                }
                int i21 = 0;
                while (true) {
                    byte[] bArr7 = this.f50856k;
                    if (i21 >= bArr7.length) {
                        break;
                    }
                    byte[] bArr8 = this.f50855j;
                    bArr8[i21] = (byte) (bArr8[i21] + bArr7[i21]);
                    i21++;
                }
                this.f50846a.d(this.f50855j, 0, this.f50854i, 0);
                int i22 = this.f50847b;
                System.arraycopy(bArr2, i12 - i22, this.f50854i, 0, i22);
                j(bArr2, 0, i12 - this.f50847b);
                System.arraycopy(this.f50851f, 0, this.f50850e, 0, this.f50847b);
                int i23 = this.f50847b;
                byte[] bArr9 = new byte[i23];
                System.arraycopy(this.f50854i, 0, bArr9, 0, i23);
                if (org.bouncycastle.util.a.I(this.f50850e, bArr9)) {
                    reset();
                    return i11 - this.f50847b;
                }
                throw new InvalidCipherTextException("mac check failed");
            } else {
                throw new DataLengthException("partial blocks not supported");
            }
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public void reset() {
        org.bouncycastle.util.a.d0(this.f50853h, (byte) 0);
        org.bouncycastle.util.a.d0(this.f50854i, (byte) 0);
        org.bouncycastle.util.a.d0(this.f50856k, (byte) 0);
        org.bouncycastle.util.a.d0(this.f50851f, (byte) 0);
        this.f50856k[0] = 1;
        this.f50858m.reset();
        this.f50857l.reset();
        byte[] bArr = this.f50849d;
        if (bArr != null) {
            i(bArr, 0, bArr.length);
        }
    }
}
