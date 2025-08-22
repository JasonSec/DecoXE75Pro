package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.security.SecureRandom;
import jcifs.internal.smb1.c;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.util.f;
import org.bouncycastle.util.a;

public class u implements l0 {

    /* renamed from: h  reason: collision with root package name */
    private static final byte[] f50192h = {74, -35, c.f91100s1, HttpConstants.COMMA, 121, -24, BinaryMemcacheOpcodes.SASL_AUTH, 5};

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.crypto.modes.c f50193a;

    /* renamed from: b  reason: collision with root package name */
    private n1 f50194b;

    /* renamed from: c  reason: collision with root package name */
    private v1 f50195c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50196d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f50197e;

    /* renamed from: f  reason: collision with root package name */
    s f50198f = f.c();

    /* renamed from: g  reason: collision with root package name */
    byte[] f50199g = new byte[20];

    private byte[] e(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        this.f50198f.update(bArr, 0, bArr.length);
        this.f50198f.doFinal(this.f50199g, 0);
        System.arraycopy(this.f50199g, 0, bArr2, 0, 8);
        return bArr2;
    }

    private boolean f(byte[] bArr, byte[] bArr2) {
        return a.I(e(bArr), bArr2);
    }

    private static byte[] g(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int i10 = 0;
        while (i10 < bArr.length) {
            int i11 = i10 + 1;
            bArr2[i10] = bArr[bArr.length - i11];
            i10 = i11;
        }
        return bArr2;
    }

    public void a(boolean z10, k kVar) {
        SecureRandom secureRandom;
        this.f50197e = z10;
        this.f50193a = new org.bouncycastle.crypto.modes.c(new t());
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            k a10 = w1Var.a();
            SecureRandom b10 = w1Var.b();
            kVar = a10;
            secureRandom = b10;
        } else {
            secureRandom = n.f();
        }
        if (kVar instanceof n1) {
            this.f50194b = (n1) kVar;
            if (this.f50197e) {
                byte[] bArr = new byte[8];
                this.f50196d = bArr;
                secureRandom.nextBytes(bArr);
                this.f50195c = new v1(this.f50194b, this.f50196d);
            }
        } else if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f50195c = v1Var;
            this.f50196d = v1Var.a();
            this.f50194b = (n1) this.f50195c.b();
            if (this.f50197e) {
                byte[] bArr2 = this.f50196d;
                if (bArr2 == null || bArr2.length != 8) {
                    throw new IllegalArgumentException("IV is not 8 octets");
                }
                return;
            }
            throw new IllegalArgumentException("You should not supply an IV for unwrapping");
        }
    }

    public String b() {
        return "DESede";
    }

    public byte[] c(byte[] bArr, int i10, int i11) {
        if (this.f50197e) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            byte[] e10 = e(bArr2);
            int length = e10.length + i11;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr2, 0, bArr3, 0, i11);
            System.arraycopy(e10, 0, bArr3, i11, e10.length);
            int blockSize = this.f50193a.getBlockSize();
            if (length % blockSize == 0) {
                this.f50193a.a(true, this.f50195c);
                byte[] bArr4 = new byte[length];
                for (int i12 = 0; i12 != length; i12 += blockSize) {
                    this.f50193a.d(bArr3, i12, bArr4, i12);
                }
                byte[] bArr5 = this.f50196d;
                byte[] bArr6 = new byte[(bArr5.length + length)];
                System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
                System.arraycopy(bArr4, 0, bArr6, this.f50196d.length, length);
                byte[] g10 = g(bArr6);
                this.f50193a.a(true, new v1(this.f50194b, f50192h));
                for (int i13 = 0; i13 != g10.length; i13 += blockSize) {
                    this.f50193a.d(g10, i13, g10, i13);
                }
                return g10;
            }
            throw new IllegalStateException("Not multiple of block length");
        }
        throw new IllegalStateException("Not initialized for wrapping");
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (this.f50197e) {
            throw new IllegalStateException("Not set for unwrapping");
        } else if (bArr != null) {
            int blockSize = this.f50193a.getBlockSize();
            if (i11 % blockSize == 0) {
                this.f50193a.a(false, new v1(this.f50194b, f50192h));
                byte[] bArr2 = new byte[i11];
                for (int i12 = 0; i12 != i11; i12 += blockSize) {
                    this.f50193a.d(bArr, i10 + i12, bArr2, i12);
                }
                byte[] g10 = g(bArr2);
                byte[] bArr3 = new byte[8];
                this.f50196d = bArr3;
                int length = g10.length - 8;
                byte[] bArr4 = new byte[length];
                System.arraycopy(g10, 0, bArr3, 0, 8);
                System.arraycopy(g10, 8, bArr4, 0, g10.length - 8);
                v1 v1Var = new v1(this.f50194b, this.f50196d);
                this.f50195c = v1Var;
                this.f50193a.a(false, v1Var);
                byte[] bArr5 = new byte[length];
                for (int i13 = 0; i13 != length; i13 += blockSize) {
                    this.f50193a.d(bArr4, i13, bArr5, i13);
                }
                int i14 = length - 8;
                byte[] bArr6 = new byte[i14];
                byte[] bArr7 = new byte[8];
                System.arraycopy(bArr5, 0, bArr6, 0, i14);
                System.arraycopy(bArr5, i14, bArr7, 0, 8);
                if (f(bArr6, bArr7)) {
                    return bArr6;
                }
                throw new InvalidCipherTextException("Checksum inside ciphertext is corrupted");
            }
            throw new InvalidCipherTextException("Ciphertext not multiple of " + blockSize);
        } else {
            throw new InvalidCipherTextException("Null pointer as ciphertext");
        }
    }
}
