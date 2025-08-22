package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.u0;
import org.bouncycastle.crypto.params.w0;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.params.x0;

public class x implements b {

    /* renamed from: e  reason: collision with root package name */
    private static final BigInteger f50246e = BigInteger.valueOf(0);

    /* renamed from: f  reason: collision with root package name */
    private static final BigInteger f50247f = BigInteger.valueOf(1);

    /* renamed from: g  reason: collision with root package name */
    private static final BigInteger f50248g = BigInteger.valueOf(2);

    /* renamed from: a  reason: collision with root package name */
    private u0 f50249a;

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f50250b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f50251c;

    /* renamed from: d  reason: collision with root package name */
    private int f50252d;

    public void a(boolean z10, k kVar) {
        SecureRandom secureRandom;
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f50249a = (u0) w1Var.a();
            secureRandom = w1Var.b();
        } else {
            this.f50249a = (u0) kVar;
            secureRandom = n.f();
        }
        this.f50250b = secureRandom;
        this.f50251c = z10;
        this.f50252d = this.f50249a.f().c().bitLength();
        if (z10) {
            if (!(this.f50249a instanceof x0)) {
                throw new IllegalArgumentException("ElGamalPublicKeyParameters are required for encryption.");
            }
        } else if (!(this.f50249a instanceof w0)) {
            throw new IllegalArgumentException("ElGamalPrivateKeyParameters are required for decryption.");
        }
    }

    public int b() {
        return this.f50251c ? ((this.f50252d + 7) / 8) * 2 : (this.f50252d - 1) / 8;
    }

    public int c() {
        return this.f50251c ? (this.f50252d - 1) / 8 : ((this.f50252d + 7) / 8) * 2;
    }

    public byte[] d(byte[] bArr, int i10, int i11) {
        BigInteger f10;
        if (this.f50249a != null) {
            if (i11 <= (this.f50251c ? ((this.f50252d - 1) + 7) / 8 : c())) {
                BigInteger c10 = this.f50249a.f().c();
                if (this.f50249a instanceof w0) {
                    int i12 = i11 / 2;
                    byte[] bArr2 = new byte[i12];
                    byte[] bArr3 = new byte[i12];
                    System.arraycopy(bArr, i10, bArr2, 0, i12);
                    System.arraycopy(bArr, i10 + i12, bArr3, 0, i12);
                    return org.bouncycastle.util.b.c(new BigInteger(1, bArr2).modPow(c10.subtract(f50247f).subtract(((w0) this.f50249a).g()), c10).multiply(new BigInteger(1, bArr3)).mod(c10));
                }
                if (!(i10 == 0 && i11 == bArr.length)) {
                    byte[] bArr4 = new byte[i11];
                    System.arraycopy(bArr, i10, bArr4, 0, i11);
                    bArr = bArr4;
                }
                BigInteger bigInteger = new BigInteger(1, bArr);
                if (bigInteger.compareTo(c10) < 0) {
                    x0 x0Var = (x0) this.f50249a;
                    int bitLength = c10.bitLength();
                    while (true) {
                        f10 = org.bouncycastle.util.b.f(bitLength, this.f50250b);
                        if (!f10.equals(f50246e) && f10.compareTo(c10.subtract(f50248g)) <= 0) {
                            break;
                        }
                    }
                    BigInteger modPow = this.f50249a.f().a().modPow(f10, c10);
                    BigInteger mod = bigInteger.multiply(x0Var.g().modPow(f10, c10)).mod(c10);
                    byte[] byteArray = modPow.toByteArray();
                    byte[] byteArray2 = mod.toByteArray();
                    int b10 = b();
                    byte[] bArr5 = new byte[b10];
                    int i13 = b10 / 2;
                    if (byteArray.length > i13) {
                        System.arraycopy(byteArray, 1, bArr5, i13 - (byteArray.length - 1), byteArray.length - 1);
                    } else {
                        System.arraycopy(byteArray, 0, bArr5, i13 - byteArray.length, byteArray.length);
                    }
                    if (byteArray2.length > i13) {
                        System.arraycopy(byteArray2, 1, bArr5, b10 - (byteArray2.length - 1), byteArray2.length - 1);
                    } else {
                        System.arraycopy(byteArray2, 0, bArr5, b10 - byteArray2.length, byteArray2.length);
                    }
                    return bArr5;
                }
                throw new DataLengthException("input too large for ElGamal cipher.\n");
            }
            throw new DataLengthException("input too large for ElGamal cipher.\n");
        }
        throw new IllegalStateException("ElGamal engine not initialised");
    }
}
