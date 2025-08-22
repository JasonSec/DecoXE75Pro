package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.f2;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.util.a;

class z0 {

    /* renamed from: a  reason: collision with root package name */
    private e2 f50293a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f50294b;

    z0() {
    }

    public BigInteger a(byte[] bArr, int i10, int i11) {
        if (i11 > c() + 1) {
            throw new DataLengthException("input too large for RSA cipher.");
        } else if (i11 != c() + 1 || this.f50294b) {
            if (!(i10 == 0 && i11 == bArr.length)) {
                byte[] bArr2 = new byte[i11];
                System.arraycopy(bArr, i10, bArr2, 0, i11);
                bArr = bArr2;
            }
            BigInteger bigInteger = new BigInteger(1, bArr);
            if (bigInteger.compareTo(this.f50293a.g()) < 0) {
                return bigInteger;
            }
            throw new DataLengthException("input too large for RSA cipher.");
        } else {
            throw new DataLengthException("input too large for RSA cipher.");
        }
    }

    public byte[] b(BigInteger bigInteger) {
        byte[] bArr;
        byte[] byteArray = bigInteger.toByteArray();
        if (!this.f50294b) {
            if (byteArray[0] == 0) {
                int length = byteArray.length - 1;
                bArr = new byte[length];
                System.arraycopy(byteArray, 1, bArr, 0, length);
            } else {
                int length2 = byteArray.length;
                bArr = new byte[length2];
                System.arraycopy(byteArray, 0, bArr, 0, length2);
            }
            a.d0(byteArray, (byte) 0);
            return bArr;
        } else if (byteArray[0] == 0 && byteArray.length > d()) {
            int length3 = byteArray.length - 1;
            byte[] bArr2 = new byte[length3];
            System.arraycopy(byteArray, 1, bArr2, 0, length3);
            return bArr2;
        } else if (byteArray.length >= d()) {
            return byteArray;
        } else {
            int d10 = d();
            byte[] bArr3 = new byte[d10];
            System.arraycopy(byteArray, 0, bArr3, d10 - byteArray.length, byteArray.length);
            return bArr3;
        }
    }

    public int c() {
        int bitLength = (this.f50293a.g().bitLength() + 7) / 8;
        return this.f50294b ? bitLength - 1 : bitLength;
    }

    public int d() {
        int bitLength = (this.f50293a.g().bitLength() + 7) / 8;
        return this.f50294b ? bitLength : bitLength - 1;
    }

    public void e(boolean z10, k kVar) {
        if (kVar instanceof w1) {
            kVar = ((w1) kVar).a();
        }
        this.f50293a = (e2) kVar;
        this.f50294b = z10;
    }

    public BigInteger f(BigInteger bigInteger) {
        e2 e2Var = this.f50293a;
        if (!(e2Var instanceof f2)) {
            return bigInteger.modPow(e2Var.f(), this.f50293a.g());
        }
        f2 f2Var = (f2) e2Var;
        BigInteger k10 = f2Var.k();
        BigInteger m10 = f2Var.m();
        BigInteger i10 = f2Var.i();
        BigInteger j10 = f2Var.j();
        BigInteger n10 = f2Var.n();
        BigInteger modPow = bigInteger.remainder(k10).modPow(i10, k10);
        BigInteger modPow2 = bigInteger.remainder(m10).modPow(j10, m10);
        return modPow.subtract(modPow2).multiply(n10).mod(k10).multiply(m10).add(modPow2);
    }
}
