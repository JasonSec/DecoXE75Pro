package org.apache.commons.codec.binary;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.math.BigInteger;
import java.util.Objects;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import org.apache.commons.codec.binary.j;

public class g extends j {
    private static final byte[] A = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, a.f91201k2, a.f91202l2, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, a.f91198h2, 105, 106, 107, 108, 109, 110, 111, 112, c.f91092k1, c.f91093l1, c.f91094m1, c.f91095n1, c.f91096o1, 118, 119, 120, 121, 122, 48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57, c.f91087f1, 95};
    private static final byte[] B = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, c.f91091j1, 53, 54, 55, 56, 57, HttpConstants.COLON, HttpConstants.SEMICOLON, 60, HttpConstants.EQUALS, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 16, 17, 18, BinaryMemcacheOpcodes.REPLACEQ, 20, BinaryMemcacheOpcodes.INCREMENTQ, BinaryMemcacheOpcodes.DECREMENTQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, -1, -1, -1, -1, 63, -1, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31, 32, BinaryMemcacheOpcodes.SASL_AUTH, 34, 35, 36, c.f91083b1, 38, 39, 40, 41, c.f91085d1, c.f91086e1, HttpConstants.COMMA, c.f91087f1, c.f91088g1, c.f91089h1, 48, 49, c.f91090i1, 51};
    private static final int C = 63;
    private static final int D = 15;
    private static final int E = 3;

    /* renamed from: w  reason: collision with root package name */
    private static final int f94398w = 6;

    /* renamed from: x  reason: collision with root package name */
    private static final int f94399x = 3;

    /* renamed from: y  reason: collision with root package name */
    private static final int f94400y = 4;

    /* renamed from: z  reason: collision with root package name */
    private static final byte[] f94401z = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, a.f91201k2, a.f91202l2, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, a.f91198h2, 105, 106, 107, 108, 109, 110, 111, 112, c.f91092k1, c.f91093l1, c.f91094m1, c.f91095n1, c.f91096o1, 118, 119, 120, 121, 122, 48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57, c.f91086e1, c.f91089h1};

    /* renamed from: r  reason: collision with root package name */
    private final byte[] f94402r;

    /* renamed from: s  reason: collision with root package name */
    private final byte[] f94403s;

    /* renamed from: t  reason: collision with root package name */
    private final byte[] f94404t;

    /* renamed from: u  reason: collision with root package name */
    private final int f94405u;

    /* renamed from: v  reason: collision with root package name */
    private final int f94406v;

    public g() {
        this(0);
    }

    public g(int i10) {
        this(i10, j.f94416q);
    }

    public g(int i10, byte[] bArr) {
        this(i10, bArr, false);
    }

    public g(int i10, byte[] bArr, boolean z10) {
        this(i10, bArr, z10, j.f94415p);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public g(int r9, byte[] r10, boolean r11, org.apache.commons.codec.CodecPolicy r12) {
        /*
            r8 = this;
            r1 = 3
            r2 = 4
            r7 = 0
            if (r10 != 0) goto L_0x0007
            r4 = r7
            goto L_0x0009
        L_0x0007:
            int r0 = r10.length
            r4 = r0
        L_0x0009:
            r5 = 61
            r0 = r8
            r3 = r9
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            byte[] r12 = B
            r8.f94403s = r12
            r12 = 0
            r0 = 4
            if (r10 == 0) goto L_0x004f
            boolean r1 = r8.h(r10)
            if (r1 != 0) goto L_0x002f
            if (r9 <= 0) goto L_0x004f
            int r9 = r10.length
            int r9 = r9 + r0
            r8.f94406v = r9
            int r9 = r10.length
            byte[] r9 = new byte[r9]
            r8.f94404t = r9
            int r12 = r10.length
            java.lang.System.arraycopy(r10, r7, r9, r7, r12)
            goto L_0x0053
        L_0x002f:
            java.lang.String r9 = org.apache.commons.codec.binary.p.t(r10)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "lineSeparator must not contain base64 characters: ["
            r11.append(r12)
            r11.append(r9)
            java.lang.String r9 = "]"
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r10.<init>(r9)
            throw r10
        L_0x004f:
            r8.f94406v = r0
            r8.f94404t = r12
        L_0x0053:
            int r9 = r8.f94406v
            int r9 = r9 + -1
            r8.f94405u = r9
            if (r11 == 0) goto L_0x005e
            byte[] r9 = A
            goto L_0x0060
        L_0x005e:
            byte[] r9 = f94401z
        L_0x0060:
            r8.f94402r = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.binary.g.<init>(int, byte[], boolean, org.apache.commons.codec.CodecPolicy):void");
    }

    public g(boolean z10) {
        this(76, j.f94416q, z10);
    }

    public static byte[] C(String str) {
        return new g().k(str);
    }

    public static byte[] D(byte[] bArr) {
        return new g().a(bArr);
    }

    public static BigInteger E(byte[] bArr) {
        return new BigInteger(1, D(bArr));
    }

    public static byte[] F(byte[] bArr) {
        return G(bArr, false);
    }

    public static byte[] G(byte[] bArr, boolean z10) {
        return H(bArr, z10, false);
    }

    public static byte[] H(byte[] bArr, boolean z10, boolean z11) {
        return I(bArr, z10, z11, Integer.MAX_VALUE);
    }

    public static byte[] I(byte[] bArr, boolean z10, boolean z11, int i10) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        g gVar = z10 ? new g(z11) : new g(0, j.f94416q, z11);
        long t10 = gVar.t(bArr);
        if (t10 <= ((long) i10)) {
            return gVar.e(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + t10 + ") than the specified maximum size of " + i10);
    }

    public static byte[] J(byte[] bArr) {
        return G(bArr, true);
    }

    public static String K(byte[] bArr) {
        return p.p(G(bArr, false));
    }

    public static byte[] L(byte[] bArr) {
        return H(bArr, false, true);
    }

    public static String M(byte[] bArr) {
        return p.p(H(bArr, false, true));
    }

    public static byte[] N(BigInteger bigInteger) {
        Objects.requireNonNull(bigInteger, "bigInteger");
        return G(T(bigInteger), false);
    }

    @Deprecated
    public static boolean O(byte[] bArr) {
        return R(bArr);
    }

    public static boolean P(byte b10) {
        if (b10 != 61) {
            if (b10 >= 0) {
                byte[] bArr = B;
                if (b10 >= bArr.length || bArr[b10] == -1) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public static boolean Q(String str) {
        return R(p.k(str));
    }

    public static boolean R(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (!P(bArr[i10]) && !j.z(bArr[i10])) {
                return false;
            }
        }
        return true;
    }

    static byte[] T(BigInteger bigInteger) {
        int bitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i10 = 1;
        if (bigInteger.bitLength() % 8 != 0 && (bigInteger.bitLength() / 8) + 1 == bitLength / 8) {
            return byteArray;
        }
        int length = byteArray.length;
        if (bigInteger.bitLength() % 8 == 0) {
            length--;
        } else {
            i10 = 0;
        }
        int i11 = bitLength / 8;
        int i12 = i11 - length;
        byte[] bArr = new byte[i11];
        System.arraycopy(byteArray, i10, bArr, i12, length);
        return bArr;
    }

    private void U(int i10, j.a aVar) {
        if (y() && (i10 & aVar.f94424a) != 0) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character (before the paddings if any) is a valid base 64 alphabet but not a possible encoding. Expected the discarded bits from the character to be zero.");
        }
    }

    private void V() {
        if (y()) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character (before the paddings if any) is a valid base 64 alphabet but not a possible encoding. Decoding requires at least two trailing 6-bit characters to create bytes.");
        }
    }

    public boolean S() {
        return this.f94402r == A;
    }

    /* access modifiers changed from: package-private */
    public void j(byte[] bArr, int i10, int i11, j.a aVar) {
        byte b10;
        if (!aVar.f94429f) {
            if (i11 < 0) {
                aVar.f94429f = true;
            }
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    break;
                }
                byte[] p10 = p(this.f94405u, aVar);
                int i13 = i10 + 1;
                byte b11 = bArr[i10];
                if (b11 == this.f94418b) {
                    aVar.f94429f = true;
                    break;
                }
                if (b11 >= 0) {
                    byte[] bArr2 = B;
                    if (b11 < bArr2.length && (b10 = bArr2[b11]) >= 0) {
                        int i14 = (aVar.f94431h + 1) % 4;
                        aVar.f94431h = i14;
                        int i15 = (aVar.f94424a << 6) + b10;
                        aVar.f94424a = i15;
                        if (i14 == 0) {
                            int i16 = aVar.f94427d;
                            int i17 = i16 + 1;
                            p10[i16] = (byte) ((i15 >> 16) & 255);
                            int i18 = i17 + 1;
                            p10[i17] = (byte) ((i15 >> 8) & 255);
                            aVar.f94427d = i18 + 1;
                            p10[i18] = (byte) (i15 & 255);
                        }
                    }
                }
                i12++;
                i10 = i13;
            }
            if (aVar.f94429f && aVar.f94431h != 0) {
                byte[] p11 = p(this.f94405u, aVar);
                int i19 = aVar.f94431h;
                if (i19 == 1) {
                    V();
                } else if (i19 == 2) {
                    U(15, aVar);
                    int i20 = aVar.f94424a >> 4;
                    aVar.f94424a = i20;
                    int i21 = aVar.f94427d;
                    aVar.f94427d = i21 + 1;
                    p11[i21] = (byte) (i20 & 255);
                } else if (i19 == 3) {
                    U(3, aVar);
                    int i22 = aVar.f94424a >> 2;
                    aVar.f94424a = i22;
                    int i23 = aVar.f94427d;
                    int i24 = i23 + 1;
                    p11[i23] = (byte) ((i22 >> 8) & 255);
                    aVar.f94427d = i24 + 1;
                    p11[i24] = (byte) (i22 & 255);
                } else {
                    throw new IllegalStateException("Impossible modulus " + aVar.f94431h);
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v20, resolved type: byte} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l(byte[] r10, int r11, int r12, org.apache.commons.codec.binary.j.a r13) {
        /*
            r9 = this;
            boolean r0 = r13.f94429f
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            r0 = 0
            r1 = 1
            if (r12 >= 0) goto L_0x00b7
            r13.f94429f = r1
            int r10 = r13.f94431h
            if (r10 != 0) goto L_0x0014
            int r10 = r9.f94421e
            if (r10 != 0) goto L_0x0014
            return
        L_0x0014:
            int r10 = r9.f94406v
            byte[] r10 = r9.p(r10, r13)
            int r11 = r13.f94427d
            int r12 = r13.f94431h
            if (r12 == 0) goto L_0x0099
            if (r12 == r1) goto L_0x006f
            r1 = 2
            if (r12 != r1) goto L_0x0056
            int r12 = r11 + 1
            byte[] r2 = r9.f94402r
            int r3 = r13.f94424a
            int r4 = r3 >> 10
            r4 = r4 & 63
            byte r4 = r2[r4]
            r10[r11] = r4
            int r4 = r12 + 1
            int r5 = r3 >> 4
            r5 = r5 & 63
            byte r5 = r2[r5]
            r10[r12] = r5
            int r12 = r4 + 1
            r13.f94427d = r12
            int r1 = r3 << 2
            r1 = r1 & 63
            byte r1 = r2[r1]
            r10[r4] = r1
            byte[] r1 = f94401z
            if (r2 != r1) goto L_0x0099
            int r1 = r12 + 1
            r13.f94427d = r1
            byte r1 = r9.f94418b
            r10[r12] = r1
            goto L_0x0099
        L_0x0056:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "Impossible modulus "
            r11.append(r12)
            int r12 = r13.f94431h
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L_0x006f:
            int r12 = r11 + 1
            byte[] r1 = r9.f94402r
            int r2 = r13.f94424a
            int r3 = r2 >> 2
            r3 = r3 & 63
            byte r3 = r1[r3]
            r10[r11] = r3
            int r3 = r12 + 1
            r13.f94427d = r3
            int r2 = r2 << 4
            r2 = r2 & 63
            byte r2 = r1[r2]
            r10[r12] = r2
            byte[] r12 = f94401z
            if (r1 != r12) goto L_0x0099
            int r12 = r3 + 1
            byte r1 = r9.f94418b
            r10[r3] = r1
            int r2 = r12 + 1
            r13.f94427d = r2
            r10[r12] = r1
        L_0x0099:
            int r12 = r13.f94430g
            int r1 = r13.f94427d
            int r11 = r1 - r11
            int r12 = r12 + r11
            r13.f94430g = r12
            int r11 = r9.f94421e
            if (r11 <= 0) goto L_0x0124
            if (r12 <= 0) goto L_0x0124
            byte[] r11 = r9.f94404t
            int r12 = r11.length
            java.lang.System.arraycopy(r11, r0, r10, r1, r12)
            int r10 = r13.f94427d
            byte[] r11 = r9.f94404t
            int r11 = r11.length
            int r10 = r10 + r11
            r13.f94427d = r10
            goto L_0x0124
        L_0x00b7:
            r2 = r0
        L_0x00b8:
            if (r2 >= r12) goto L_0x0124
            int r3 = r9.f94406v
            byte[] r3 = r9.p(r3, r13)
            int r4 = r13.f94431h
            int r4 = r4 + r1
            int r4 = r4 % 3
            r13.f94431h = r4
            int r5 = r11 + 1
            byte r11 = r10[r11]
            if (r11 >= 0) goto L_0x00cf
            int r11 = r11 + 256
        L_0x00cf:
            int r6 = r13.f94424a
            int r6 = r6 << 8
            int r6 = r6 + r11
            r13.f94424a = r6
            if (r4 != 0) goto L_0x0120
            int r11 = r13.f94427d
            int r4 = r11 + 1
            byte[] r7 = r9.f94402r
            int r8 = r6 >> 18
            r8 = r8 & 63
            byte r8 = r7[r8]
            r3[r11] = r8
            int r11 = r4 + 1
            int r8 = r6 >> 12
            r8 = r8 & 63
            byte r8 = r7[r8]
            r3[r4] = r8
            int r4 = r11 + 1
            int r8 = r6 >> 6
            r8 = r8 & 63
            byte r8 = r7[r8]
            r3[r11] = r8
            int r11 = r4 + 1
            r13.f94427d = r11
            r6 = r6 & 63
            byte r6 = r7[r6]
            r3[r4] = r6
            int r4 = r13.f94430g
            int r4 = r4 + 4
            r13.f94430g = r4
            int r6 = r9.f94421e
            if (r6 <= 0) goto L_0x0120
            if (r6 > r4) goto L_0x0120
            byte[] r4 = r9.f94404t
            int r6 = r4.length
            java.lang.System.arraycopy(r4, r0, r3, r11, r6)
            int r11 = r13.f94427d
            byte[] r3 = r9.f94404t
            int r3 = r3.length
            int r11 = r11 + r3
            r13.f94427d = r11
            r13.f94430g = r0
        L_0x0120:
            int r2 = r2 + 1
            r11 = r5
            goto L_0x00b8
        L_0x0124:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.binary.g.l(byte[], int, int, org.apache.commons.codec.binary.j$a):void");
    }

    /* access modifiers changed from: protected */
    public boolean v(byte b10) {
        if (b10 >= 0) {
            byte[] bArr = this.f94403s;
            return b10 < bArr.length && bArr[b10] != -1;
        }
    }
}
