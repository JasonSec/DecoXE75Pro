package org.bouncycastle.crypto.signers;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.f0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.util.a;
import pe.h;

public class s implements f0 {

    /* renamed from: r  reason: collision with root package name */
    public static final int f67625r = 188;

    /* renamed from: s  reason: collision with root package name */
    public static final int f67626s = 12748;

    /* renamed from: t  reason: collision with root package name */
    public static final int f67627t = 13004;

    /* renamed from: u  reason: collision with root package name */
    public static final int f67628u = 13260;

    /* renamed from: v  reason: collision with root package name */
    public static final int f67629v = 13516;

    /* renamed from: w  reason: collision with root package name */
    public static final int f67630w = 13772;

    /* renamed from: x  reason: collision with root package name */
    public static final int f67631x = 14028;

    /* renamed from: y  reason: collision with root package name */
    public static final int f67632y = 14284;

    /* renamed from: g  reason: collision with root package name */
    private org.bouncycastle.crypto.s f67633g;

    /* renamed from: h  reason: collision with root package name */
    private b f67634h;

    /* renamed from: i  reason: collision with root package name */
    private int f67635i;

    /* renamed from: j  reason: collision with root package name */
    private int f67636j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f67637k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f67638l;

    /* renamed from: m  reason: collision with root package name */
    private int f67639m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f67640n;

    /* renamed from: o  reason: collision with root package name */
    private byte[] f67641o;

    /* renamed from: p  reason: collision with root package name */
    private byte[] f67642p;

    /* renamed from: q  reason: collision with root package name */
    private byte[] f67643q;

    public s(b bVar, org.bouncycastle.crypto.s sVar) {
        this(bVar, sVar, false);
    }

    public s(b bVar, org.bouncycastle.crypto.s sVar, boolean z10) {
        int intValue;
        this.f67634h = bVar;
        this.f67633g = sVar;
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
        this.f67635i = intValue;
    }

    private void g(byte[] bArr) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = 0;
        }
    }

    private boolean h(byte[] bArr, byte[] bArr2) {
        int i10 = this.f67639m;
        byte[] bArr3 = this.f67638l;
        boolean z10 = true;
        if (i10 > bArr3.length) {
            if (bArr3.length > bArr2.length) {
                z10 = false;
            }
            for (int i11 = 0; i11 != this.f67638l.length; i11++) {
                if (bArr[i11] != bArr2[i11]) {
                    z10 = false;
                }
            }
        } else {
            if (i10 != bArr2.length) {
                z10 = false;
            }
            for (int i12 = 0; i12 != bArr2.length; i12++) {
                if (bArr[i12] != bArr2[i12]) {
                    z10 = false;
                }
            }
        }
        return z10;
    }

    private boolean i(byte[] bArr) {
        this.f67639m = 0;
        g(this.f67638l);
        g(bArr);
        return false;
    }

    public void a(boolean z10, k kVar) {
        e2 e2Var = (e2) kVar;
        this.f67634h.a(z10, e2Var);
        int bitLength = e2Var.g().bitLength();
        this.f67636j = bitLength;
        byte[] bArr = new byte[((bitLength + 7) / 8)];
        this.f67637k = bArr;
        int i10 = this.f67635i;
        int length = bArr.length;
        if (i10 == 188) {
            this.f67638l = new byte[((length - this.f67633g.e()) - 2)];
        } else {
            this.f67638l = new byte[((length - this.f67633g.e()) - 3)];
        }
        reset();
    }

    public boolean b(byte[] bArr) {
        byte[] bArr2;
        int i10;
        byte[] bArr3 = this.f67642p;
        if (bArr3 == null) {
            try {
                bArr2 = this.f67634h.d(bArr, 0, bArr.length);
            } catch (Exception unused) {
                return false;
            }
        } else if (a.g(bArr3, bArr)) {
            bArr2 = this.f67643q;
            this.f67642p = null;
            this.f67643q = null;
        } else {
            throw new IllegalStateException("updateWithRecoveredMessage called on different signature");
        }
        if (((bArr2[0] & 192) ^ h.J) != 0) {
            return i(bArr2);
        }
        if (((bArr2[bArr2.length - 1] & BinaryMemcacheOpcodes.PREPEND) ^ 12) != 0) {
            return i(bArr2);
        }
        if (((bArr2[bArr2.length - 1] & 255) ^ u.f67656t) == 0) {
            i10 = 1;
        } else {
            i10 = 2;
            byte b10 = ((bArr2[bArr2.length - 2] & 255) << 8) | (bArr2[bArr2.length - 1] & 255);
            Integer a10 = t.a(this.f67633g);
            if (a10 != null) {
                int intValue = a10.intValue();
                if (!(b10 == intValue || (intValue == 15052 && b10 == 16588))) {
                    throw new IllegalStateException("signer initialised with wrong digest for trailer " + b10);
                }
            } else {
                throw new IllegalArgumentException("unrecognised hash in signature");
            }
        }
        int i11 = 0;
        while (i11 != bArr2.length && ((bArr2[i11] & BinaryMemcacheOpcodes.PREPEND) ^ 10) != 0) {
            i11++;
        }
        int i12 = i11 + 1;
        int e10 = this.f67633g.e();
        byte[] bArr4 = new byte[e10];
        int length = (bArr2.length - i10) - e10;
        int i13 = length - i12;
        if (i13 <= 0) {
            return i(bArr2);
        }
        if ((bArr2[0] & 32) == 0) {
            this.f67640n = true;
            if (this.f67639m > i13) {
                return i(bArr2);
            }
            this.f67633g.reset();
            this.f67633g.update(bArr2, i12, i13);
            this.f67633g.doFinal(bArr4, 0);
            boolean z10 = true;
            for (int i14 = 0; i14 != e10; i14++) {
                int i15 = length + i14;
                byte b11 = (byte) (bArr2[i15] ^ bArr4[i14]);
                bArr2[i15] = b11;
                if (b11 != 0) {
                    z10 = false;
                }
            }
            if (!z10) {
                return i(bArr2);
            }
            byte[] bArr5 = new byte[i13];
            this.f67641o = bArr5;
            System.arraycopy(bArr2, i12, bArr5, 0, bArr5.length);
        } else {
            this.f67640n = false;
            this.f67633g.doFinal(bArr4, 0);
            boolean z11 = true;
            for (int i16 = 0; i16 != e10; i16++) {
                int i17 = length + i16;
                byte b12 = (byte) (bArr2[i17] ^ bArr4[i16]);
                bArr2[i17] = b12;
                if (b12 != 0) {
                    z11 = false;
                }
            }
            if (!z11) {
                return i(bArr2);
            }
            byte[] bArr6 = new byte[i13];
            this.f67641o = bArr6;
            System.arraycopy(bArr2, i12, bArr6, 0, bArr6.length);
        }
        if (this.f67639m != 0 && !h(this.f67638l, this.f67641o)) {
            return i(bArr2);
        }
        g(this.f67638l);
        g(bArr2);
        this.f67639m = 0;
        return true;
    }

    public byte[] c() throws CryptoException {
        int i10;
        int i11;
        int i12;
        int i13;
        int e10 = this.f67633g.e();
        boolean z10 = true;
        if (this.f67635i == 188) {
            byte[] bArr = this.f67637k;
            i10 = (bArr.length - e10) - 1;
            this.f67633g.doFinal(bArr, i10);
            byte[] bArr2 = this.f67637k;
            bArr2[bArr2.length - 1] = u.f67656t;
            i11 = 8;
        } else {
            byte[] bArr3 = this.f67637k;
            i10 = (bArr3.length - e10) - 2;
            this.f67633g.doFinal(bArr3, i10);
            byte[] bArr4 = this.f67637k;
            int i14 = this.f67635i;
            bArr4[bArr4.length - 2] = (byte) (i14 >>> 8);
            bArr4[bArr4.length - 1] = (byte) i14;
            i11 = 16;
        }
        int i15 = this.f67639m;
        int i16 = ((((e10 + i15) * 8) + i11) + 4) - this.f67636j;
        if (i16 > 0) {
            int i17 = i15 - ((i16 + 7) / 8);
            i12 = i10 - i17;
            System.arraycopy(this.f67638l, 0, this.f67637k, i12, i17);
            this.f67641o = new byte[i17];
            i13 = 96;
        } else {
            i12 = i10 - i15;
            System.arraycopy(this.f67638l, 0, this.f67637k, i12, i15);
            this.f67641o = new byte[this.f67639m];
            i13 = 64;
        }
        int i18 = i12 - 1;
        if (i18 > 0) {
            for (int i19 = i18; i19 != 0; i19--) {
                this.f67637k[i19] = -69;
            }
            byte[] bArr5 = this.f67637k;
            bArr5[i18] = (byte) (bArr5[i18] ^ 1);
            bArr5[0] = 11;
            bArr5[0] = (byte) (11 | i13);
        } else {
            byte[] bArr6 = this.f67637k;
            bArr6[0] = 10;
            bArr6[0] = (byte) (10 | i13);
        }
        b bVar = this.f67634h;
        byte[] bArr7 = this.f67637k;
        byte[] d10 = bVar.d(bArr7, 0, bArr7.length);
        if ((i13 & 32) != 0) {
            z10 = false;
        }
        this.f67640n = z10;
        byte[] bArr8 = this.f67638l;
        byte[] bArr9 = this.f67641o;
        System.arraycopy(bArr8, 0, bArr9, 0, bArr9.length);
        this.f67639m = 0;
        g(this.f67638l);
        g(this.f67637k);
        return d10;
    }

    public void d(byte[] bArr) throws InvalidCipherTextException {
        int i10;
        byte[] d10 = this.f67634h.d(bArr, 0, bArr.length);
        if (((d10[0] & 192) ^ h.J) != 0) {
            throw new InvalidCipherTextException("malformed signature");
        } else if (((d10[d10.length - 1] & BinaryMemcacheOpcodes.PREPEND) ^ 12) == 0) {
            if (((d10[d10.length - 1] & 255) ^ u.f67656t) == 0) {
                i10 = 1;
            } else {
                i10 = 2;
                byte b10 = ((d10[d10.length - 2] & 255) << 8) | (d10[d10.length - 1] & 255);
                Integer a10 = t.a(this.f67633g);
                if (a10 != null) {
                    int intValue = a10.intValue();
                    if (!(b10 == intValue || (intValue == 15052 && b10 == 16588))) {
                        throw new IllegalStateException("signer initialised with wrong digest for trailer " + b10);
                    }
                } else {
                    throw new IllegalArgumentException("unrecognised hash in signature");
                }
            }
            int i11 = 0;
            while (i11 != d10.length && ((d10[i11] & BinaryMemcacheOpcodes.PREPEND) ^ 10) != 0) {
                i11++;
            }
            int i12 = i11 + 1;
            int length = ((d10.length - i10) - this.f67633g.e()) - i12;
            if (length > 0) {
                if ((d10[0] & 32) == 0) {
                    this.f67640n = true;
                    byte[] bArr2 = new byte[length];
                    this.f67641o = bArr2;
                    System.arraycopy(d10, i12, bArr2, 0, bArr2.length);
                } else {
                    this.f67640n = false;
                    byte[] bArr3 = new byte[length];
                    this.f67641o = bArr3;
                    System.arraycopy(d10, i12, bArr3, 0, bArr3.length);
                }
                this.f67642p = bArr;
                this.f67643q = d10;
                org.bouncycastle.crypto.s sVar = this.f67633g;
                byte[] bArr4 = this.f67641o;
                sVar.update(bArr4, 0, bArr4.length);
                byte[] bArr5 = this.f67641o;
                this.f67639m = bArr5.length;
                System.arraycopy(bArr5, 0, this.f67638l, 0, bArr5.length);
                return;
            }
            throw new InvalidCipherTextException("malformed block");
        } else {
            throw new InvalidCipherTextException("malformed signature");
        }
    }

    public boolean e() {
        return this.f67640n;
    }

    public byte[] f() {
        return this.f67641o;
    }

    public void reset() {
        this.f67633g.reset();
        this.f67639m = 0;
        g(this.f67638l);
        byte[] bArr = this.f67641o;
        if (bArr != null) {
            g(bArr);
        }
        this.f67641o = null;
        this.f67640n = false;
        if (this.f67642p != null) {
            this.f67642p = null;
            g(this.f67643q);
            this.f67643q = null;
        }
    }

    public void update(byte b10) {
        this.f67633g.update(b10);
        int i10 = this.f67639m;
        byte[] bArr = this.f67638l;
        if (i10 < bArr.length) {
            bArr[i10] = b10;
        }
        this.f67639m = i10 + 1;
    }

    public void update(byte[] bArr, int i10, int i11) {
        while (i11 > 0 && this.f67639m < this.f67638l.length) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        this.f67633g.update(bArr, i10, i11);
        this.f67639m += i11;
    }
}
