package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.g;
import org.bouncycastle.crypto.params.i;
import org.bouncycastle.crypto.params.j;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.b;

public class CramerShoupCoreEngine {

    /* renamed from: e  reason: collision with root package name */
    private static final BigInteger f49663e = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private g f49664a;

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f49665b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f49666c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f49667d = null;

    public static class CramerShoupCiphertextException extends Exception {
        private static final long serialVersionUID = -6360977166495345076L;

        public CramerShoupCiphertextException(String str) {
            super(str);
        }
    }

    private BigInteger e(BigInteger bigInteger, SecureRandom secureRandom) {
        BigInteger bigInteger2 = f49663e;
        return b.g(bigInteger2, bigInteger.subtract(bigInteger2), secureRandom);
    }

    private boolean k(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger.compareTo(bigInteger2) < 0;
    }

    public BigInteger a(byte[] bArr, int i10, int i11) {
        if (i11 > f() + 1) {
            throw new DataLengthException("input too large for Cramer Shoup cipher.");
        } else if (i11 != f() + 1 || !this.f49666c) {
            if (!(i10 == 0 && i11 == bArr.length)) {
                byte[] bArr2 = new byte[i11];
                System.arraycopy(bArr, i10, bArr2, 0, i11);
                bArr = bArr2;
            }
            BigInteger bigInteger = new BigInteger(1, bArr);
            if (bigInteger.compareTo(this.f49664a.f().d()) < 0) {
                return bigInteger;
            }
            throw new DataLengthException("input too large for Cramer Shoup cipher.");
        } else {
            throw new DataLengthException("input too large for Cramer Shoup cipher.");
        }
    }

    public byte[] b(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (!this.f49666c) {
            if (byteArray[0] == 0 && byteArray.length > g()) {
                int length = byteArray.length - 1;
                byte[] bArr = new byte[length];
                System.arraycopy(byteArray, 1, bArr, 0, length);
                return bArr;
            } else if (byteArray.length < g()) {
                int g10 = g();
                byte[] bArr2 = new byte[g10];
                System.arraycopy(byteArray, 0, bArr2, g10 - byteArray.length, byteArray.length);
                return bArr2;
            }
        } else if (byteArray[0] == 0) {
            int length2 = byteArray.length - 1;
            byte[] bArr3 = new byte[length2];
            System.arraycopy(byteArray, 1, bArr3, 0, length2);
            return bArr3;
        }
        return byteArray;
    }

    public BigInteger c(q qVar) throws CramerShoupCiphertextException {
        if (this.f49664a.e() && !this.f49666c) {
            g gVar = this.f49664a;
            if (gVar instanceof i) {
                i iVar = (i) gVar;
                BigInteger d10 = iVar.f().d();
                s c10 = iVar.f().c();
                byte[] byteArray = qVar.b().toByteArray();
                c10.update(byteArray, 0, byteArray.length);
                byte[] byteArray2 = qVar.c().toByteArray();
                c10.update(byteArray2, 0, byteArray2.length);
                byte[] byteArray3 = qVar.a().toByteArray();
                c10.update(byteArray3, 0, byteArray3.length);
                byte[] bArr = this.f49667d;
                if (bArr != null) {
                    c10.update(bArr, 0, bArr.length);
                }
                byte[] bArr2 = new byte[c10.e()];
                c10.doFinal(bArr2, 0);
                BigInteger bigInteger = new BigInteger(1, bArr2);
                if (qVar.f50128d.equals(qVar.f50125a.modPow(iVar.h().add(iVar.j().multiply(bigInteger)), d10).multiply(qVar.f50126b.modPow(iVar.i().add(iVar.k().multiply(bigInteger)), d10)).mod(d10))) {
                    return qVar.f50127c.multiply(qVar.f50125a.modPow(iVar.l(), d10).modInverse(d10)).mod(d10);
                }
                throw new CramerShoupCiphertextException("Sorry, that ciphertext is not correct");
            }
        }
        return null;
    }

    public q d(BigInteger bigInteger) {
        if (this.f49664a.e() || !this.f49666c) {
            return null;
        }
        g gVar = this.f49664a;
        if (!(gVar instanceof j)) {
            return null;
        }
        j jVar = (j) gVar;
        BigInteger d10 = jVar.f().d();
        BigInteger a10 = jVar.f().a();
        BigInteger b10 = jVar.f().b();
        BigInteger i10 = jVar.i();
        if (!k(bigInteger, d10)) {
            return null;
        }
        BigInteger e10 = e(d10, this.f49665b);
        BigInteger modPow = a10.modPow(e10, d10);
        BigInteger modPow2 = b10.modPow(e10, d10);
        BigInteger mod = i10.modPow(e10, d10).multiply(bigInteger).mod(d10);
        s c10 = jVar.f().c();
        byte[] byteArray = modPow.toByteArray();
        c10.update(byteArray, 0, byteArray.length);
        byte[] byteArray2 = modPow2.toByteArray();
        c10.update(byteArray2, 0, byteArray2.length);
        byte[] byteArray3 = mod.toByteArray();
        c10.update(byteArray3, 0, byteArray3.length);
        byte[] bArr = this.f49667d;
        if (bArr != null) {
            c10.update(bArr, 0, bArr.length);
        }
        byte[] bArr2 = new byte[c10.e()];
        c10.doFinal(bArr2, 0);
        return new q(modPow, modPow2, mod, jVar.g().modPow(e10, d10).multiply(jVar.h().modPow(e10.multiply(new BigInteger(1, bArr2)), d10)).mod(d10));
    }

    public int f() {
        int bitLength = (this.f49664a.f().d().bitLength() + 7) / 8;
        return this.f49666c ? bitLength - 1 : bitLength;
    }

    public int g() {
        int bitLength = (this.f49664a.f().d().bitLength() + 7) / 8;
        return this.f49666c ? bitLength : bitLength - 1;
    }

    public void h(boolean z10, k kVar) {
        SecureRandom secureRandom;
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f49664a = (g) w1Var.a();
            secureRandom = w1Var.b();
        } else {
            this.f49664a = (g) kVar;
            secureRandom = null;
        }
        this.f49665b = j(z10, secureRandom);
        this.f49666c = z10;
    }

    public void i(boolean z10, k kVar, String str) {
        h(z10, kVar);
        this.f49667d = Strings.m(str);
    }

    /* access modifiers changed from: protected */
    public SecureRandom j(boolean z10, SecureRandom secureRandom) {
        if (z10) {
            return n.g(secureRandom);
        }
        return null;
    }
}
