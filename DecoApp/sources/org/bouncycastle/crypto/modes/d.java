package org.bouncycastle.crypto.modes;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.macs.c;
import org.bouncycastle.crypto.params.v1;
import pe.h;

public class d implements a {

    /* renamed from: a  reason: collision with root package name */
    private f f50679a;

    /* renamed from: b  reason: collision with root package name */
    private int f50680b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f50681c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50682d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50683e;

    /* renamed from: f  reason: collision with root package name */
    private int f50684f;

    /* renamed from: g  reason: collision with root package name */
    private k f50685g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f50686h;

    /* renamed from: i  reason: collision with root package name */
    private a f50687i = new a();

    /* renamed from: j  reason: collision with root package name */
    private a f50688j = new a();

    private class a extends ByteArrayOutputStream {
        public a() {
        }

        public byte[] a() {
            return this.buf;
        }
    }

    public d(f fVar) {
        this.f50679a = fVar;
        int blockSize = fVar.getBlockSize();
        this.f50680b = blockSize;
        this.f50686h = new byte[blockSize];
        if (blockSize != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
    }

    private int j(byte[] bArr, int i10, int i11, byte[] bArr2) {
        c cVar = new c(this.f50679a, this.f50684f * 8);
        cVar.a(this.f50685g);
        byte[] bArr3 = new byte[16];
        if (m()) {
            bArr3[0] = (byte) (bArr3[0] | h.J);
        }
        int i12 = 2;
        byte c10 = (byte) (bArr3[0] | ((((cVar.c() - 2) / 2) & 7) << 3));
        bArr3[0] = c10;
        byte[] bArr4 = this.f50682d;
        bArr3[0] = (byte) (c10 | (((15 - bArr4.length) - 1) & 7));
        System.arraycopy(bArr4, 0, bArr3, 1, bArr4.length);
        int i13 = i11;
        int i14 = 1;
        while (i13 > 0) {
            bArr3[16 - i14] = (byte) (i13 & 255);
            i13 >>>= 8;
            i14++;
        }
        cVar.update(bArr3, 0, 16);
        if (m()) {
            int k10 = k();
            if (k10 < 65280) {
                cVar.update((byte) (k10 >> 8));
                cVar.update((byte) k10);
            } else {
                cVar.update((byte) -1);
                cVar.update((byte) -2);
                cVar.update((byte) (k10 >> 24));
                cVar.update((byte) (k10 >> 16));
                cVar.update((byte) (k10 >> 8));
                cVar.update((byte) k10);
                i12 = 6;
            }
            byte[] bArr5 = this.f50683e;
            if (bArr5 != null) {
                cVar.update(bArr5, 0, bArr5.length);
            }
            if (this.f50687i.size() > 0) {
                cVar.update(this.f50687i.a(), 0, this.f50687i.size());
            }
            int i15 = (i12 + k10) % 16;
            if (i15 != 0) {
                while (i15 != 16) {
                    cVar.update((byte) 0);
                    i15++;
                }
            }
        }
        cVar.update(bArr, i10, i11);
        return cVar.doFinal(bArr2, 0);
    }

    private int k() {
        int size = this.f50687i.size();
        byte[] bArr = this.f50683e;
        return size + (bArr == null ? 0 : bArr.length);
    }

    private int l(boolean z10, int i10) {
        if (!z10 || (i10 >= 32 && i10 <= 128 && (i10 & 15) == 0)) {
            return i10 >>> 3;
        }
        throw new IllegalArgumentException("tag length in octets must be one of {4,6,8,10,12,14,16}");
    }

    private boolean m() {
        return k() > 0;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        k kVar2;
        this.f50681c = z10;
        if (kVar instanceof org.bouncycastle.crypto.params.a) {
            org.bouncycastle.crypto.params.a aVar = (org.bouncycastle.crypto.params.a) kVar;
            this.f50682d = aVar.d();
            this.f50683e = aVar.a();
            this.f50684f = l(z10, aVar.c());
            kVar2 = aVar.b();
        } else if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f50682d = v1Var.a();
            this.f50683e = null;
            this.f50684f = l(z10, 64);
            kVar2 = v1Var.b();
        } else {
            throw new IllegalArgumentException("invalid parameters passed to CCM: " + kVar.getClass().getName());
        }
        if (kVar2 != null) {
            this.f50685g = kVar2;
        }
        byte[] bArr = this.f50682d;
        if (bArr == null || bArr.length < 7 || bArr.length > 13) {
            throw new IllegalArgumentException("nonce must have length from 7 to 13 octets");
        }
        reset();
    }

    public String b() {
        return this.f50679a.b() + "/CCM";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException, IllegalStateException {
        if (bArr.length >= i10 + i11) {
            this.f50688j.write(bArr, i10, i11);
            return 0;
        }
        throw new DataLengthException("Input buffer too short");
    }

    public int d(int i10) {
        return 0;
    }

    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, InvalidCipherTextException {
        int n10 = n(this.f50688j.a(), 0, this.f50688j.size(), bArr, i10);
        reset();
        return n10;
    }

    public int e(int i10) {
        int size = i10 + this.f50688j.size();
        if (this.f50681c) {
            return size + this.f50684f;
        }
        int i11 = this.f50684f;
        if (size < i11) {
            return 0;
        }
        return size - i11;
    }

    public f f() {
        return this.f50679a;
    }

    public int g(byte b10, byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        this.f50688j.write(b10);
        return 0;
    }

    public byte[] getMac() {
        int i10 = this.f50684f;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f50686h, 0, bArr, 0, i10);
        return bArr;
    }

    public void h(byte b10) {
        this.f50687i.write(b10);
    }

    public void i(byte[] bArr, int i10, int i11) {
        this.f50687i.write(bArr, i10, i11);
    }

    public int n(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IllegalStateException, InvalidCipherTextException, DataLengthException {
        int i13;
        if (this.f50685g != null) {
            byte[] bArr3 = this.f50682d;
            int length = 15 - bArr3.length;
            if (length >= 4 || i11 < (1 << (length * 8))) {
                byte[] bArr4 = new byte[this.f50680b];
                bArr4[0] = (byte) ((length - 1) & 7);
                System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
                c0 c0Var = new c0(this.f50679a);
                c0Var.a(this.f50681c, new v1(this.f50685g, bArr4));
                if (this.f50681c) {
                    int i14 = this.f50684f + i11;
                    if (bArr2.length >= i14 + i12) {
                        j(bArr, i10, i11, this.f50686h);
                        byte[] bArr5 = new byte[this.f50680b];
                        c0Var.d(this.f50686h, 0, bArr5, 0);
                        int i15 = i10;
                        int i16 = i12;
                        while (true) {
                            int i17 = i10 + i11;
                            int i18 = this.f50680b;
                            if (i15 < i17 - i18) {
                                c0Var.d(bArr, i15, bArr2, i16);
                                int i19 = this.f50680b;
                                i16 += i19;
                                i15 += i19;
                            } else {
                                byte[] bArr6 = new byte[i18];
                                int i20 = i17 - i15;
                                System.arraycopy(bArr, i15, bArr6, 0, i20);
                                c0Var.d(bArr6, 0, bArr6, 0);
                                System.arraycopy(bArr6, 0, bArr2, i16, i20);
                                System.arraycopy(bArr5, 0, bArr2, i12 + i11, this.f50684f);
                                return i14;
                            }
                        }
                    } else {
                        throw new OutputLengthException("Output buffer too short.");
                    }
                } else {
                    int i21 = this.f50684f;
                    if (i11 >= i21) {
                        int i22 = i11 - i21;
                        if (bArr2.length >= i22 + i12) {
                            int i23 = i10 + i22;
                            System.arraycopy(bArr, i23, this.f50686h, 0, i21);
                            byte[] bArr7 = this.f50686h;
                            c0Var.d(bArr7, 0, bArr7, 0);
                            int i24 = this.f50684f;
                            while (true) {
                                byte[] bArr8 = this.f50686h;
                                if (i24 == bArr8.length) {
                                    break;
                                }
                                bArr8[i24] = 0;
                                i24++;
                            }
                            int i25 = i10;
                            int i26 = i12;
                            while (true) {
                                i13 = this.f50680b;
                                if (i25 >= i23 - i13) {
                                    break;
                                }
                                c0Var.d(bArr, i25, bArr2, i26);
                                int i27 = this.f50680b;
                                i26 += i27;
                                i25 += i27;
                            }
                            byte[] bArr9 = new byte[i13];
                            int i28 = i22 - (i25 - i10);
                            System.arraycopy(bArr, i25, bArr9, 0, i28);
                            c0Var.d(bArr9, 0, bArr9, 0);
                            System.arraycopy(bArr9, 0, bArr2, i26, i28);
                            byte[] bArr10 = new byte[this.f50680b];
                            j(bArr2, i12, i22, bArr10);
                            if (org.bouncycastle.util.a.I(this.f50686h, bArr10)) {
                                return i22;
                            }
                            throw new InvalidCipherTextException("mac check in CCM failed");
                        }
                        throw new OutputLengthException("Output buffer too short.");
                    }
                    throw new InvalidCipherTextException("data too short");
                }
            } else {
                throw new IllegalStateException("CCM packet too large for choice of q.");
            }
        } else {
            throw new IllegalStateException("CCM cipher unitialized.");
        }
    }

    public byte[] o(byte[] bArr, int i10, int i11) throws IllegalStateException, InvalidCipherTextException {
        int i12;
        if (this.f50681c) {
            i12 = this.f50684f + i11;
        } else {
            int i13 = this.f50684f;
            if (i11 >= i13) {
                i12 = i11 - i13;
            } else {
                throw new InvalidCipherTextException("data too short");
            }
        }
        byte[] bArr2 = new byte[i12];
        n(bArr, i10, i11, bArr2, 0);
        return bArr2;
    }

    public void reset() {
        this.f50679a.reset();
        this.f50687i.reset();
        this.f50688j.reset();
    }
}
