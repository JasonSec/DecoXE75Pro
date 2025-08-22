package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.security.SecureRandom;
import jcifs.internal.smb1.c;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.util.f;
import org.bouncycastle.util.a;

public class p0 implements l0 {

    /* renamed from: i  reason: collision with root package name */
    private static final byte[] f50116i = {74, -35, c.f91100s1, HttpConstants.COMMA, 121, -24, BinaryMemcacheOpcodes.SASL_AUTH, 5};

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.crypto.modes.c f50117a;

    /* renamed from: b  reason: collision with root package name */
    private k f50118b;

    /* renamed from: c  reason: collision with root package name */
    private v1 f50119c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50120d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f50121e;

    /* renamed from: f  reason: collision with root package name */
    private SecureRandom f50122f;

    /* renamed from: g  reason: collision with root package name */
    s f50123g = f.c();

    /* renamed from: h  reason: collision with root package name */
    byte[] f50124h = new byte[20];

    private byte[] e(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        this.f50123g.update(bArr, 0, bArr.length);
        this.f50123g.doFinal(this.f50124h, 0);
        System.arraycopy(this.f50124h, 0, bArr2, 0, 8);
        return bArr2;
    }

    private boolean f(byte[] bArr, byte[] bArr2) {
        return a.I(e(bArr), bArr2);
    }

    public void a(boolean z10, k kVar) {
        this.f50121e = z10;
        this.f50117a = new org.bouncycastle.crypto.modes.c(new o0());
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f50122f = w1Var.b();
            kVar = w1Var.a();
        } else {
            this.f50122f = n.f();
        }
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f50119c = v1Var;
            this.f50120d = v1Var.a();
            this.f50118b = this.f50119c.b();
            if (this.f50121e) {
                byte[] bArr = this.f50120d;
                if (bArr == null || bArr.length != 8) {
                    throw new IllegalArgumentException("IV is not 8 octets");
                }
                return;
            }
            throw new IllegalArgumentException("You should not supply an IV for unwrapping");
        }
        this.f50118b = kVar;
        if (this.f50121e) {
            byte[] bArr2 = new byte[8];
            this.f50120d = bArr2;
            this.f50122f.nextBytes(bArr2);
            this.f50119c = new v1(this.f50118b, this.f50120d);
        }
    }

    public String b() {
        return "RC2";
    }

    public byte[] c(byte[] bArr, int i10, int i11) {
        if (this.f50121e) {
            int i12 = i11 + 1;
            int i13 = i12 % 8;
            int i14 = i13 != 0 ? (8 - i13) + i12 : i12;
            byte[] bArr2 = new byte[i14];
            bArr2[0] = (byte) i11;
            System.arraycopy(bArr, i10, bArr2, 1, i11);
            int i15 = (i14 - i11) - 1;
            byte[] bArr3 = new byte[i15];
            if (i15 > 0) {
                this.f50122f.nextBytes(bArr3);
                System.arraycopy(bArr3, 0, bArr2, i12, i15);
            }
            byte[] e10 = e(bArr2);
            int length = e10.length + i14;
            byte[] bArr4 = new byte[length];
            System.arraycopy(bArr2, 0, bArr4, 0, i14);
            System.arraycopy(e10, 0, bArr4, i14, e10.length);
            byte[] bArr5 = new byte[length];
            System.arraycopy(bArr4, 0, bArr5, 0, length);
            int blockSize = length / this.f50117a.getBlockSize();
            if (length % this.f50117a.getBlockSize() == 0) {
                this.f50117a.a(true, this.f50119c);
                for (int i16 = 0; i16 < blockSize; i16++) {
                    int blockSize2 = this.f50117a.getBlockSize() * i16;
                    this.f50117a.d(bArr5, blockSize2, bArr5, blockSize2);
                }
                byte[] bArr6 = this.f50120d;
                int length2 = bArr6.length + length;
                byte[] bArr7 = new byte[length2];
                System.arraycopy(bArr6, 0, bArr7, 0, bArr6.length);
                System.arraycopy(bArr5, 0, bArr7, this.f50120d.length, length);
                byte[] bArr8 = new byte[length2];
                int i17 = 0;
                while (i17 < length2) {
                    int i18 = i17 + 1;
                    bArr8[i17] = bArr7[length2 - i18];
                    i17 = i18;
                }
                this.f50117a.a(true, new v1(this.f50118b, f50116i));
                for (int i19 = 0; i19 < blockSize + 1; i19++) {
                    int blockSize3 = this.f50117a.getBlockSize() * i19;
                    this.f50117a.d(bArr8, blockSize3, bArr8, blockSize3);
                }
                return bArr8;
            }
            throw new IllegalStateException("Not multiple of block length");
        }
        throw new IllegalStateException("Not initialized for wrapping");
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (this.f50121e) {
            throw new IllegalStateException("Not set for unwrapping");
        } else if (bArr == null) {
            throw new InvalidCipherTextException("Null pointer as ciphertext");
        } else if (i11 % this.f50117a.getBlockSize() == 0) {
            this.f50117a.a(false, new v1(this.f50118b, f50116i));
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            for (int i12 = 0; i12 < i11 / this.f50117a.getBlockSize(); i12++) {
                int blockSize = this.f50117a.getBlockSize() * i12;
                this.f50117a.d(bArr2, blockSize, bArr2, blockSize);
            }
            byte[] bArr3 = new byte[i11];
            int i13 = 0;
            while (i13 < i11) {
                int i14 = i13 + 1;
                bArr3[i13] = bArr2[i11 - i14];
                i13 = i14;
            }
            byte[] bArr4 = new byte[8];
            this.f50120d = bArr4;
            int i15 = i11 - 8;
            byte[] bArr5 = new byte[i15];
            System.arraycopy(bArr3, 0, bArr4, 0, 8);
            System.arraycopy(bArr3, 8, bArr5, 0, i15);
            v1 v1Var = new v1(this.f50118b, this.f50120d);
            this.f50119c = v1Var;
            this.f50117a.a(false, v1Var);
            byte[] bArr6 = new byte[i15];
            System.arraycopy(bArr5, 0, bArr6, 0, i15);
            for (int i16 = 0; i16 < i15 / this.f50117a.getBlockSize(); i16++) {
                int blockSize2 = this.f50117a.getBlockSize() * i16;
                this.f50117a.d(bArr6, blockSize2, bArr6, blockSize2);
            }
            int i17 = i15 - 8;
            byte[] bArr7 = new byte[i17];
            byte[] bArr8 = new byte[8];
            System.arraycopy(bArr6, 0, bArr7, 0, i17);
            System.arraycopy(bArr6, i17, bArr8, 0, 8);
            if (f(bArr7, bArr8)) {
                byte b10 = bArr7[0];
                if (i17 - ((b10 & 255) + 1) <= 7) {
                    byte[] bArr9 = new byte[b10];
                    System.arraycopy(bArr7, 1, bArr9, 0, b10);
                    return bArr9;
                }
                throw new InvalidCipherTextException("too many pad bytes (" + (i17 - ((bArr7[0] & 255) + 1)) + ")");
            }
            throw new InvalidCipherTextException("Checksum inside ciphertext is corrupted");
        } else {
            throw new InvalidCipherTextException("Ciphertext not multiple of " + this.f50117a.getBlockSize());
        }
    }
}
