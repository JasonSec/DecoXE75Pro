package org.bouncycastle.crypto.signers;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.c2;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.a;

public class u implements e0 {

    /* renamed from: t  reason: collision with root package name */
    public static final byte f67656t = -68;

    /* renamed from: g  reason: collision with root package name */
    private s f67657g;

    /* renamed from: h  reason: collision with root package name */
    private s f67658h;

    /* renamed from: i  reason: collision with root package name */
    private b f67659i;

    /* renamed from: j  reason: collision with root package name */
    private SecureRandom f67660j;

    /* renamed from: k  reason: collision with root package name */
    private int f67661k;

    /* renamed from: l  reason: collision with root package name */
    private int f67662l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f67663m;

    /* renamed from: n  reason: collision with root package name */
    private int f67664n;

    /* renamed from: o  reason: collision with root package name */
    private int f67665o;

    /* renamed from: p  reason: collision with root package name */
    private byte[] f67666p;

    /* renamed from: q  reason: collision with root package name */
    private byte[] f67667q;

    /* renamed from: r  reason: collision with root package name */
    private byte[] f67668r;

    /* renamed from: s  reason: collision with root package name */
    private byte f67669s;

    public u(b bVar, s sVar, int i10) {
        this(bVar, sVar, i10, (byte) f67656t);
    }

    public u(b bVar, s sVar, int i10, byte b10) {
        this(bVar, sVar, sVar, i10, b10);
    }

    public u(b bVar, s sVar, s sVar2, int i10) {
        this(bVar, sVar, sVar2, i10, (byte) f67656t);
    }

    public u(b bVar, s sVar, s sVar2, int i10, byte b10) {
        this.f67659i = bVar;
        this.f67657g = sVar;
        this.f67658h = sVar2;
        this.f67661k = sVar.e();
        this.f67662l = sVar2.e();
        this.f67663m = false;
        this.f67664n = i10;
        this.f67666p = new byte[i10];
        this.f67667q = new byte[(i10 + 8 + this.f67661k)];
        this.f67669s = b10;
    }

    public u(b bVar, s sVar, s sVar2, byte[] bArr) {
        this(bVar, sVar, sVar2, bArr, (byte) f67656t);
    }

    public u(b bVar, s sVar, s sVar2, byte[] bArr, byte b10) {
        this.f67659i = bVar;
        this.f67657g = sVar;
        this.f67658h = sVar2;
        this.f67661k = sVar.e();
        this.f67662l = sVar2.e();
        this.f67663m = true;
        int length = bArr.length;
        this.f67664n = length;
        this.f67666p = bArr;
        this.f67667q = new byte[(length + 8 + this.f67661k)];
        this.f67669s = b10;
    }

    public u(b bVar, s sVar, byte[] bArr) {
        this(bVar, sVar, sVar, bArr, (byte) f67656t);
    }

    private void g(int i10, byte[] bArr) {
        bArr[0] = (byte) (i10 >>> 24);
        bArr[1] = (byte) (i10 >>> 16);
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) (i10 >>> 0);
    }

    private void h(byte[] bArr) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = 0;
        }
    }

    private byte[] i(byte[] bArr, int i10, int i11, int i12) {
        s sVar = this.f67658h;
        if (!(sVar instanceof m0)) {
            return j(bArr, i10, i11, i12);
        }
        byte[] bArr2 = new byte[i12];
        sVar.update(bArr, i10, i11);
        ((m0) this.f67658h).g(bArr2, 0, i12);
        return bArr2;
    }

    private byte[] j(byte[] bArr, int i10, int i11, int i12) {
        int i13;
        byte[] bArr2 = new byte[i12];
        byte[] bArr3 = new byte[this.f67662l];
        byte[] bArr4 = new byte[4];
        this.f67658h.reset();
        int i14 = 0;
        while (true) {
            i13 = this.f67662l;
            if (i14 >= i12 / i13) {
                break;
            }
            g(i14, bArr4);
            this.f67658h.update(bArr, i10, i11);
            this.f67658h.update(bArr4, 0, 4);
            this.f67658h.doFinal(bArr3, 0);
            int i15 = this.f67662l;
            System.arraycopy(bArr3, 0, bArr2, i14 * i15, i15);
            i14++;
        }
        if (i13 * i14 < i12) {
            g(i14, bArr4);
            this.f67658h.update(bArr, i10, i11);
            this.f67658h.update(bArr4, 0, 4);
            this.f67658h.doFinal(bArr3, 0);
            int i16 = this.f67662l;
            System.arraycopy(bArr3, 0, bArr2, i14 * i16, i12 - (i14 * i16));
        }
        return bArr2;
    }

    public void a(boolean z10, k kVar) {
        k kVar2;
        e2 e2Var;
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            kVar2 = w1Var.a();
            this.f67660j = w1Var.b();
        } else {
            if (z10) {
                this.f67660j = n.f();
            }
            kVar2 = kVar;
        }
        if (kVar2 instanceof c2) {
            e2Var = ((c2) kVar2).b();
            this.f67659i.a(z10, kVar);
        } else {
            e2Var = (e2) kVar2;
            this.f67659i.a(z10, kVar2);
        }
        int bitLength = e2Var.g().bitLength() - 1;
        this.f67665o = bitLength;
        if (bitLength >= (this.f67661k * 8) + (this.f67664n * 8) + 9) {
            this.f67668r = new byte[((bitLength + 7) / 8)];
            reset();
            return;
        }
        throw new IllegalArgumentException("key too small for specified hash and salt lengths");
    }

    public boolean b(byte[] bArr) {
        s sVar = this.f67657g;
        byte[] bArr2 = this.f67667q;
        sVar.doFinal(bArr2, (bArr2.length - this.f67661k) - this.f67664n);
        try {
            byte[] d10 = this.f67659i.d(bArr, 0, bArr.length);
            byte[] bArr3 = this.f67668r;
            a.e0(bArr3, 0, bArr3.length - d10.length, (byte) 0);
            byte[] bArr4 = this.f67668r;
            System.arraycopy(d10, 0, bArr4, bArr4.length - d10.length, d10.length);
            byte[] bArr5 = this.f67668r;
            int length = 255 >>> ((bArr5.length * 8) - this.f67665o);
            byte b10 = bArr5[0];
            if ((b10 & 255) == (b10 & length) && bArr5[bArr5.length - 1] == this.f67669s) {
                int length2 = bArr5.length;
                int i10 = this.f67661k;
                byte[] i11 = i(bArr5, (length2 - i10) - 1, i10, (bArr5.length - i10) - 1);
                for (int i12 = 0; i12 != i11.length; i12++) {
                    byte[] bArr6 = this.f67668r;
                    bArr6[i12] = (byte) (bArr6[i12] ^ i11[i12]);
                }
                byte[] bArr7 = this.f67668r;
                bArr7[0] = (byte) (length & bArr7[0]);
                int i13 = 0;
                while (true) {
                    byte[] bArr8 = this.f67668r;
                    int length3 = bArr8.length;
                    int i14 = this.f67661k;
                    int i15 = this.f67664n;
                    if (i13 != ((length3 - i14) - i15) - 2) {
                        if (bArr8[i13] != 0) {
                            h(bArr8);
                            return false;
                        }
                        i13++;
                    } else if (bArr8[((bArr8.length - i14) - i15) - 2] != 1) {
                        h(bArr8);
                        return false;
                    } else {
                        if (this.f67663m) {
                            byte[] bArr9 = this.f67666p;
                            byte[] bArr10 = this.f67667q;
                            System.arraycopy(bArr9, 0, bArr10, bArr10.length - i15, i15);
                        } else {
                            byte[] bArr11 = this.f67667q;
                            System.arraycopy(bArr8, ((bArr8.length - i15) - i14) - 1, bArr11, bArr11.length - i15, i15);
                        }
                        s sVar2 = this.f67657g;
                        byte[] bArr12 = this.f67667q;
                        sVar2.update(bArr12, 0, bArr12.length);
                        s sVar3 = this.f67657g;
                        byte[] bArr13 = this.f67667q;
                        sVar3.doFinal(bArr13, bArr13.length - this.f67661k);
                        int length4 = this.f67668r.length;
                        int i16 = this.f67661k;
                        int i17 = (length4 - i16) - 1;
                        int length5 = this.f67667q.length - i16;
                        while (true) {
                            byte[] bArr14 = this.f67667q;
                            if (length5 == bArr14.length) {
                                h(bArr14);
                                h(this.f67668r);
                                return true;
                            } else if ((this.f67668r[i17] ^ bArr14[length5]) != 0) {
                                h(bArr14);
                                h(this.f67668r);
                                return false;
                            } else {
                                i17++;
                                length5++;
                            }
                        }
                    }
                }
            } else {
                h(bArr5);
                return false;
            }
        } catch (Exception unused) {
        }
    }

    public byte[] c() throws CryptoException, DataLengthException {
        s sVar = this.f67657g;
        byte[] bArr = this.f67667q;
        sVar.doFinal(bArr, (bArr.length - this.f67661k) - this.f67664n);
        if (this.f67664n != 0) {
            if (!this.f67663m) {
                this.f67660j.nextBytes(this.f67666p);
            }
            byte[] bArr2 = this.f67666p;
            byte[] bArr3 = this.f67667q;
            int length = bArr3.length;
            int i10 = this.f67664n;
            System.arraycopy(bArr2, 0, bArr3, length - i10, i10);
        }
        int i11 = this.f67661k;
        byte[] bArr4 = new byte[i11];
        s sVar2 = this.f67657g;
        byte[] bArr5 = this.f67667q;
        sVar2.update(bArr5, 0, bArr5.length);
        this.f67657g.doFinal(bArr4, 0);
        byte[] bArr6 = this.f67668r;
        int length2 = bArr6.length;
        int i12 = this.f67664n;
        int i13 = this.f67661k;
        bArr6[(((length2 - i12) - 1) - i13) - 1] = 1;
        System.arraycopy(this.f67666p, 0, bArr6, ((bArr6.length - i12) - i13) - 1, i12);
        byte[] i14 = i(bArr4, 0, i11, (this.f67668r.length - this.f67661k) - 1);
        for (int i15 = 0; i15 != i14.length; i15++) {
            byte[] bArr7 = this.f67668r;
            bArr7[i15] = (byte) (bArr7[i15] ^ i14[i15]);
        }
        byte[] bArr8 = this.f67668r;
        int length3 = bArr8.length;
        int i16 = this.f67661k;
        System.arraycopy(bArr4, 0, bArr8, (length3 - i16) - 1, i16);
        byte[] bArr9 = this.f67668r;
        bArr9[0] = (byte) ((255 >>> ((bArr9.length * 8) - this.f67665o)) & bArr9[0]);
        bArr9[bArr9.length - 1] = this.f67669s;
        byte[] d10 = this.f67659i.d(bArr9, 0, bArr9.length);
        h(this.f67668r);
        return d10;
    }

    public void reset() {
        this.f67657g.reset();
    }

    public void update(byte b10) {
        this.f67657g.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f67657g.update(bArr, i10, i11);
    }
}
