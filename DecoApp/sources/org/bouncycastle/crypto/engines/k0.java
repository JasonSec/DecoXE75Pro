package org.bouncycastle.crypto.engines;

import java.io.PrintStream;
import java.math.BigInteger;
import java.util.Vector;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.s1;
import org.bouncycastle.crypto.params.t1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.util.a;

public class k0 implements b {

    /* renamed from: e  reason: collision with root package name */
    private static BigInteger f49933e = BigInteger.valueOf(0);

    /* renamed from: f  reason: collision with root package name */
    private static BigInteger f49934f = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private boolean f49935a;

    /* renamed from: b  reason: collision with root package name */
    private s1 f49936b;

    /* renamed from: c  reason: collision with root package name */
    private Vector[] f49937c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f49938d = false;

    private static BigInteger f(Vector vector, Vector vector2) {
        BigInteger bigInteger = f49933e;
        BigInteger bigInteger2 = f49934f;
        for (int i10 = 0; i10 < vector2.size(); i10++) {
            bigInteger2 = bigInteger2.multiply((BigInteger) vector2.elementAt(i10));
        }
        for (int i11 = 0; i11 < vector2.size(); i11++) {
            BigInteger bigInteger3 = (BigInteger) vector2.elementAt(i11);
            BigInteger divide = bigInteger2.divide(bigInteger3);
            bigInteger = bigInteger.add(divide.multiply(divide.modInverse(bigInteger3)).multiply((BigInteger) vector.elementAt(i11)));
        }
        return bigInteger.mod(bigInteger2);
    }

    public void a(boolean z10, k kVar) {
        this.f49935a = z10;
        if (kVar instanceof w1) {
            kVar = ((w1) kVar).a();
        }
        this.f49936b = (s1) kVar;
        if (!this.f49935a) {
            if (this.f49938d) {
                System.out.println("Constructing lookup Array");
            }
            t1 t1Var = (t1) this.f49936b;
            Vector j10 = t1Var.j();
            this.f49937c = new Vector[j10.size()];
            for (int i10 = 0; i10 < j10.size(); i10++) {
                BigInteger bigInteger = (BigInteger) j10.elementAt(i10);
                int intValue = bigInteger.intValue();
                this.f49937c[i10] = new Vector();
                this.f49937c[i10].addElement(f49934f);
                if (this.f49938d) {
                    PrintStream printStream = System.out;
                    printStream.println("Constructing lookup ArrayList for " + intValue);
                }
                BigInteger bigInteger2 = f49933e;
                for (int i11 = 1; i11 < intValue; i11++) {
                    bigInteger2 = bigInteger2.add(t1Var.i());
                    this.f49937c[i10].addElement(t1Var.f().modPow(bigInteger2.divide(bigInteger), t1Var.h()));
                }
            }
        }
    }

    public int b() {
        return this.f49935a ? this.f49936b.h().toByteArray().length : ((this.f49936b.g() + 7) / 8) - 1;
    }

    public int c() {
        return this.f49935a ? ((this.f49936b.g() + 7) / 8) - 1 : this.f49936b.h().toByteArray().length;
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (this.f49936b == null) {
            throw new IllegalStateException("NaccacheStern engine not initialised");
        } else if (i11 > c() + 1) {
            throw new DataLengthException("input too large for Naccache-Stern cipher.\n");
        } else if (this.f49935a || i11 >= c()) {
            if (!(i10 == 0 && i11 == bArr.length)) {
                byte[] bArr2 = new byte[i11];
                System.arraycopy(bArr, i10, bArr2, 0, i11);
                bArr = bArr2;
            }
            BigInteger bigInteger = new BigInteger(1, bArr);
            if (this.f49938d) {
                System.out.println("input as BigInteger: " + bigInteger);
            }
            if (this.f49935a) {
                return g(bigInteger);
            }
            Vector vector = new Vector();
            t1 t1Var = (t1) this.f49936b;
            Vector j10 = t1Var.j();
            for (int i12 = 0; i12 < j10.size(); i12++) {
                BigInteger modPow = bigInteger.modPow(t1Var.i().divide((BigInteger) j10.elementAt(i12)), t1Var.h());
                Vector vector2 = this.f49937c[i12];
                if (vector2.size() != ((BigInteger) j10.elementAt(i12)).intValue()) {
                    if (this.f49938d) {
                        System.out.println("Prime is " + j10.elementAt(i12) + ", lookup table has size " + vector2.size());
                    }
                    throw new InvalidCipherTextException("Error in lookup Array for " + ((BigInteger) j10.elementAt(i12)).intValue() + ": Size mismatch. Expected ArrayList with length " + ((BigInteger) j10.elementAt(i12)).intValue() + " but found ArrayList of length " + this.f49937c[i12].size());
                }
                int indexOf = vector2.indexOf(modPow);
                if (indexOf == -1) {
                    if (this.f49938d) {
                        System.out.println("Actual prime is " + j10.elementAt(i12));
                        System.out.println("Decrypted value is " + modPow);
                        System.out.println("LookupList for " + j10.elementAt(i12) + " with size " + this.f49937c[i12].size() + " is: ");
                        for (int i13 = 0; i13 < this.f49937c[i12].size(); i13++) {
                            System.out.println(this.f49937c[i12].elementAt(i13));
                        }
                    }
                    throw new InvalidCipherTextException("Lookup failed");
                }
                vector.addElement(BigInteger.valueOf((long) indexOf));
            }
            return f(vector, j10).toByteArray();
        } else {
            throw new InvalidCipherTextException("BlockLength does not match modulus for Naccache-Stern cipher.\n");
        }
    }

    public byte[] e(byte[] bArr, byte[] bArr2) throws InvalidCipherTextException {
        if (this.f49935a) {
            if (bArr.length > b() || bArr2.length > b()) {
                throw new InvalidCipherTextException("BlockLength too large for simple addition.\n");
            }
        } else if (bArr.length > c() || bArr2.length > c()) {
            throw new InvalidCipherTextException("BlockLength too large for simple addition.\n");
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        BigInteger bigInteger2 = new BigInteger(1, bArr2);
        BigInteger mod = bigInteger.multiply(bigInteger2).mod(this.f49936b.h());
        if (this.f49938d) {
            PrintStream printStream = System.out;
            printStream.println("c(m1) as BigInteger:....... " + bigInteger);
            PrintStream printStream2 = System.out;
            printStream2.println("c(m2) as BigInteger:....... " + bigInteger2);
            PrintStream printStream3 = System.out;
            printStream3.println("c(m1)*c(m2)%n = c(m1+m2)%n: " + mod);
        }
        byte[] byteArray = this.f49936b.h().toByteArray();
        a.d0(byteArray, (byte) 0);
        System.arraycopy(mod.toByteArray(), 0, byteArray, byteArray.length - mod.toByteArray().length, mod.toByteArray().length);
        return byteArray;
    }

    public byte[] g(BigInteger bigInteger) {
        byte[] byteArray = this.f49936b.h().toByteArray();
        a.d0(byteArray, (byte) 0);
        byte[] byteArray2 = this.f49936b.f().modPow(bigInteger, this.f49936b.h()).toByteArray();
        System.arraycopy(byteArray2, 0, byteArray, byteArray.length - byteArray2.length, byteArray2.length);
        if (this.f49938d) {
            PrintStream printStream = System.out;
            printStream.println("Encrypted value is:  " + new BigInteger(byteArray));
        }
        return byteArray;
    }

    public byte[] h(byte[] bArr) throws InvalidCipherTextException {
        byte[] bArr2;
        if (this.f49938d) {
            System.out.println();
        }
        if (bArr.length > c()) {
            int c10 = c();
            int b10 = b();
            if (this.f49938d) {
                System.out.println("Input blocksize is:  " + c10 + " bytes");
                System.out.println("Output blocksize is: " + b10 + " bytes");
                System.out.println("Data has length:.... " + bArr.length + " bytes");
            }
            byte[] bArr3 = new byte[(((bArr.length / c10) + 1) * b10)];
            int i10 = 0;
            int i11 = 0;
            while (i10 < bArr.length) {
                int i12 = i10 + c10;
                if (i12 < bArr.length) {
                    int i13 = i12;
                    bArr2 = d(bArr, i10, c10);
                    i10 = i13;
                } else {
                    bArr2 = d(bArr, i10, bArr.length - i10);
                    i10 += bArr.length - i10;
                }
                if (this.f49938d) {
                    System.out.println("new datapos is " + i10);
                }
                if (bArr2 != null) {
                    System.arraycopy(bArr2, 0, bArr3, i11, bArr2.length);
                    i11 += bArr2.length;
                } else {
                    if (this.f49938d) {
                        System.out.println("cipher returned null");
                    }
                    throw new InvalidCipherTextException("cipher returned null");
                }
            }
            byte[] bArr4 = new byte[i11];
            System.arraycopy(bArr3, 0, bArr4, 0, i11);
            if (this.f49938d) {
                System.out.println("returning " + i11 + " bytes");
            }
            return bArr4;
        }
        if (this.f49938d) {
            System.out.println("data size is less then input block size, processing directly");
        }
        return d(bArr, 0, bArr.length);
    }

    public void i(boolean z10) {
        this.f49938d = z10;
    }
}
