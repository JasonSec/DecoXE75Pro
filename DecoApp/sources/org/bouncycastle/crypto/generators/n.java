package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.params.y;
import org.bouncycastle.crypto.params.z;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.util.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;
import org.bouncycastle.util.encoders.h;

public class n {

    /* renamed from: i  reason: collision with root package name */
    private static final BigInteger f50431i = BigInteger.valueOf(0);

    /* renamed from: j  reason: collision with root package name */
    private static final BigInteger f50432j = BigInteger.valueOf(1);

    /* renamed from: k  reason: collision with root package name */
    private static final BigInteger f50433k = BigInteger.valueOf(2);

    /* renamed from: a  reason: collision with root package name */
    private s f50434a;

    /* renamed from: b  reason: collision with root package name */
    private int f50435b;

    /* renamed from: c  reason: collision with root package name */
    private int f50436c;

    /* renamed from: d  reason: collision with root package name */
    private int f50437d;

    /* renamed from: e  reason: collision with root package name */
    private int f50438e;

    /* renamed from: f  reason: collision with root package name */
    private SecureRandom f50439f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f50440g;

    /* renamed from: h  reason: collision with root package name */
    private int f50441h;

    public n() {
        this(f.c());
    }

    public n(s sVar) {
        this.f50434a = sVar;
    }

    private static BigInteger a(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger modPow;
        BigInteger divide = bigInteger.subtract(f50432j).divide(bigInteger2);
        BigInteger subtract = bigInteger.subtract(f50433k);
        do {
            modPow = b.g(f50433k, subtract, secureRandom).modPow(divide, bigInteger);
        } while (modPow.bitLength() <= 1);
        return modPow;
    }

    private static BigInteger b(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        return a(bigInteger, bigInteger2, secureRandom);
    }

    private static BigInteger c(s sVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr, int i10) {
        BigInteger divide = bigInteger.subtract(f50432j).divide(bigInteger2);
        byte[] d10 = h.d("6767656E");
        int length = bArr.length + d10.length + 1 + 2;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(d10, 0, bArr2, bArr.length, d10.length);
        bArr2[length - 3] = (byte) i10;
        byte[] bArr3 = new byte[sVar.e()];
        for (int i11 = 1; i11 < 65536; i11++) {
            j(bArr2);
            i(sVar, bArr2, bArr3, 0);
            BigInteger modPow = new BigInteger(1, bArr3).modPow(divide, bigInteger);
            if (modPow.compareTo(f50433k) >= 0) {
                return modPow;
            }
        }
        return null;
    }

    private z e() {
        int i10 = 20;
        byte[] bArr = new byte[20];
        byte[] bArr2 = new byte[20];
        byte[] bArr3 = new byte[20];
        byte[] bArr4 = new byte[20];
        int i11 = this.f50435b;
        int i12 = (i11 - 1) / 160;
        int i13 = i11 / 8;
        byte[] bArr5 = new byte[i13];
        if (this.f50434a instanceof c0) {
            while (true) {
                this.f50439f.nextBytes(bArr);
                i(this.f50434a, bArr, bArr2, 0);
                System.arraycopy(bArr, 0, bArr3, 0, i10);
                j(bArr3);
                i(this.f50434a, bArr3, bArr3, 0);
                for (int i14 = 0; i14 != i10; i14++) {
                    bArr4[i14] = (byte) (bArr2[i14] ^ bArr3[i14]);
                }
                bArr4[0] = (byte) (bArr4[0] | Byte.MIN_VALUE);
                bArr4[19] = (byte) (bArr4[19] | 1);
                BigInteger bigInteger = new BigInteger(1, bArr4);
                if (m(bigInteger)) {
                    byte[] p10 = a.p(bArr);
                    j(p10);
                    int i15 = 0;
                    while (i15 < 4096) {
                        for (int i16 = 1; i16 <= i12; i16++) {
                            j(p10);
                            i(this.f50434a, p10, bArr5, i13 - (i16 * 20));
                        }
                        int i17 = i13 - (i12 * 20);
                        j(p10);
                        i(this.f50434a, p10, bArr2, 0);
                        System.arraycopy(bArr2, 20 - i17, bArr5, 0, i17);
                        bArr5[0] = (byte) (bArr5[0] | Byte.MIN_VALUE);
                        BigInteger bigInteger2 = new BigInteger(1, bArr5);
                        BigInteger subtract = bigInteger2.subtract(bigInteger2.mod(bigInteger.shiftLeft(1)).subtract(f50432j));
                        if (subtract.bitLength() == this.f50435b && m(subtract)) {
                            return new z(subtract, bigInteger, a(subtract, bigInteger, this.f50439f), new org.bouncycastle.crypto.params.c0(bArr, i15));
                        }
                        i15++;
                        i10 = 20;
                    }
                    continue;
                }
            }
        } else {
            throw new IllegalStateException("can only use SHA-1 for generating FIPS 186-2 parameters");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x00ab, code lost:
        r1 = c(r1, r8, r9, r3, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.bouncycastle.crypto.params.z f() {
        /*
            r16 = this;
            r0 = r16
            org.bouncycastle.crypto.s r1 = r0.f50434a
            int r2 = r1.e()
            int r2 = r2 * 8
            int r3 = r0.f50436c
            int r3 = r3 / 8
            byte[] r3 = new byte[r3]
            int r4 = r0.f50435b
            int r5 = r4 + -1
            int r5 = r5 / r2
            int r6 = r4 + -1
            int r6 = r6 % r2
            int r4 = r4 / 8
            byte[] r2 = new byte[r4]
            int r6 = r1.e()
            byte[] r7 = new byte[r6]
        L_0x0022:
            java.security.SecureRandom r8 = r0.f50439f
            r8.nextBytes(r3)
            r8 = 0
            i(r1, r3, r7, r8)
            java.math.BigInteger r9 = new java.math.BigInteger
            r10 = 1
            r9.<init>(r10, r7)
            java.math.BigInteger r11 = f50432j
            int r12 = r0.f50436c
            int r12 = r12 - r10
            java.math.BigInteger r11 = r11.shiftLeft(r12)
            java.math.BigInteger r9 = r9.mod(r11)
            java.math.BigInteger r9 = r9.setBit(r8)
            int r11 = r0.f50436c
            int r11 = r11 - r10
            java.math.BigInteger r9 = r9.setBit(r11)
            boolean r11 = r0.m(r9)
            if (r11 != 0) goto L_0x0050
            goto L_0x0022
        L_0x0050:
            byte[] r11 = org.bouncycastle.util.a.p(r3)
            int r12 = r0.f50435b
            int r12 = r12 * 4
            r13 = r8
        L_0x0059:
            if (r13 >= r12) goto L_0x0022
            r14 = r10
        L_0x005c:
            if (r14 > r5) goto L_0x006b
            j(r11)
            int r15 = r14 * r6
            int r15 = r4 - r15
            i(r1, r11, r2, r15)
            int r14 = r14 + 1
            goto L_0x005c
        L_0x006b:
            int r14 = r5 * r6
            int r14 = r4 - r14
            j(r11)
            i(r1, r11, r7, r8)
            int r15 = r6 - r14
            java.lang.System.arraycopy(r7, r15, r2, r8, r14)
            byte r14 = r2[r8]
            r14 = r14 | -128(0xffffffffffffff80, float:NaN)
            byte r14 = (byte) r14
            r2[r8] = r14
            java.math.BigInteger r14 = new java.math.BigInteger
            r14.<init>(r10, r2)
            java.math.BigInteger r15 = r9.shiftLeft(r10)
            java.math.BigInteger r15 = r14.mod(r15)
            java.math.BigInteger r8 = f50432j
            java.math.BigInteger r8 = r15.subtract(r8)
            java.math.BigInteger r8 = r14.subtract(r8)
            int r14 = r8.bitLength()
            int r15 = r0.f50435b
            if (r14 == r15) goto L_0x00a1
            goto L_0x00cf
        L_0x00a1:
            boolean r14 = r0.m(r8)
            if (r14 == 0) goto L_0x00cf
            int r2 = r0.f50441h
            if (r2 < 0) goto L_0x00be
            java.math.BigInteger r1 = c(r1, r8, r9, r3, r2)
            if (r1 == 0) goto L_0x00be
            org.bouncycastle.crypto.params.z r2 = new org.bouncycastle.crypto.params.z
            org.bouncycastle.crypto.params.c0 r4 = new org.bouncycastle.crypto.params.c0
            int r5 = r0.f50441h
            r4.<init>(r3, r13, r5)
            r2.<init>(r8, r9, r1, r4)
            return r2
        L_0x00be:
            java.security.SecureRandom r1 = r0.f50439f
            java.math.BigInteger r1 = b(r8, r9, r1)
            org.bouncycastle.crypto.params.z r2 = new org.bouncycastle.crypto.params.z
            org.bouncycastle.crypto.params.c0 r4 = new org.bouncycastle.crypto.params.c0
            r4.<init>(r3, r13)
            r2.<init>(r8, r9, r1, r4)
            return r2
        L_0x00cf:
            int r13 = r13 + 1
            r8 = 0
            goto L_0x0059
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.generators.n.f():org.bouncycastle.crypto.params.z");
    }

    private static int g(int i10) {
        return i10 > 1024 ? 256 : 160;
    }

    private static int h(int i10) {
        if (i10 <= 1024) {
            return 40;
        }
        return (((i10 - 1) / 1024) * 8) + 48;
    }

    private static void i(s sVar, byte[] bArr, byte[] bArr2, int i10) {
        sVar.update(bArr, 0, bArr.length);
        sVar.doFinal(bArr2, i10);
    }

    private static void j(byte[] bArr) {
        int length = bArr.length - 1;
        while (length >= 0) {
            byte b10 = (byte) ((bArr[length] + 1) & 255);
            bArr[length] = b10;
            if (b10 == 0) {
                length--;
            } else {
                return;
            }
        }
    }

    private boolean m(BigInteger bigInteger) {
        return bigInteger.isProbablePrime(this.f50437d);
    }

    public z d() {
        return this.f50440g ? f() : e();
    }

    public void k(int i10, int i11, SecureRandom secureRandom) {
        this.f50435b = i10;
        this.f50436c = g(i10);
        this.f50437d = i11;
        this.f50438e = Math.max(h(this.f50435b), (i11 + 1) / 2);
        this.f50439f = secureRandom;
        this.f50440g = false;
        this.f50441h = -1;
    }

    public void l(y yVar) {
        int b10 = yVar.b();
        int c10 = yVar.c();
        if (b10 < 1024 || b10 > 3072 || b10 % 1024 != 0) {
            throw new IllegalArgumentException("L values must be between 1024 and 3072 and a multiple of 1024");
        } else if (b10 == 1024 && c10 != 160) {
            throw new IllegalArgumentException("N must be 160 for L = 1024");
        } else if (b10 == 2048 && c10 != 224 && c10 != 256) {
            throw new IllegalArgumentException("N must be 224 or 256 for L = 2048");
        } else if (b10 == 3072 && c10 != 256) {
            throw new IllegalArgumentException("N must be 256 for L = 3072");
        } else if (this.f50434a.e() * 8 >= c10) {
            this.f50435b = b10;
            this.f50436c = c10;
            this.f50437d = yVar.a();
            this.f50438e = Math.max(h(b10), (this.f50437d + 1) / 2);
            this.f50439f = yVar.d();
            this.f50440g = true;
            this.f50441h = yVar.e();
        } else {
            throw new IllegalStateException("Digest output size too small for value of N");
        }
    }
}
