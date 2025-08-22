package org.apache.commons.net.util;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import jcifs.internal.smb1.c;

public class a {

    /* renamed from: m  reason: collision with root package name */
    private static final int f95430m = 2;

    /* renamed from: n  reason: collision with root package name */
    private static final int f95431n = 8192;

    /* renamed from: o  reason: collision with root package name */
    static final int f95432o = 76;

    /* renamed from: p  reason: collision with root package name */
    private static final byte[] f95433p = {13, 10};

    /* renamed from: q  reason: collision with root package name */
    private static final byte[] f95434q = new byte[0];

    /* renamed from: r  reason: collision with root package name */
    private static final byte[] f95435r = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, jcifs.internal.smb1.trans.a.f91201k2, jcifs.internal.smb1.trans.a.f91202l2, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, jcifs.internal.smb1.trans.a.f91198h2, 105, 106, 107, 108, 109, 110, 111, 112, c.f91092k1, c.f91093l1, c.f91094m1, c.f91095n1, c.f91096o1, 118, 119, 120, 121, 122, 48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57, c.f91086e1, c.f91089h1};

    /* renamed from: s  reason: collision with root package name */
    private static final byte[] f95436s = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, jcifs.internal.smb1.trans.a.f91201k2, jcifs.internal.smb1.trans.a.f91202l2, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, jcifs.internal.smb1.trans.a.f91198h2, 105, 106, 107, 108, 109, 110, 111, 112, c.f91092k1, c.f91093l1, c.f91094m1, c.f91095n1, c.f91096o1, 118, 119, 120, 121, 122, 48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57, c.f91087f1, 95};

    /* renamed from: t  reason: collision with root package name */
    private static final byte f95437t = 61;

    /* renamed from: u  reason: collision with root package name */
    private static final byte[] f95438u = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, c.f91091j1, 53, 54, 55, 56, 57, HttpConstants.COLON, HttpConstants.SEMICOLON, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 16, 17, 18, BinaryMemcacheOpcodes.REPLACEQ, 20, BinaryMemcacheOpcodes.INCREMENTQ, BinaryMemcacheOpcodes.DECREMENTQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, -1, -1, -1, -1, 63, -1, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31, 32, BinaryMemcacheOpcodes.SASL_AUTH, 34, 35, 36, c.f91083b1, 38, 39, 40, 41, c.f91085d1, c.f91086e1, HttpConstants.COMMA, c.f91087f1, c.f91088g1, c.f91089h1, 48, 49, c.f91090i1, 51};

    /* renamed from: v  reason: collision with root package name */
    private static final int f95439v = 63;

    /* renamed from: w  reason: collision with root package name */
    private static final int f95440w = 255;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f95441a;

    /* renamed from: b  reason: collision with root package name */
    private final int f95442b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f95443c;

    /* renamed from: d  reason: collision with root package name */
    private final int f95444d;

    /* renamed from: e  reason: collision with root package name */
    private final int f95445e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f95446f;

    /* renamed from: g  reason: collision with root package name */
    private int f95447g;

    /* renamed from: h  reason: collision with root package name */
    private int f95448h;

    /* renamed from: i  reason: collision with root package name */
    private int f95449i;

    /* renamed from: j  reason: collision with root package name */
    private int f95450j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f95451k;

    /* renamed from: l  reason: collision with root package name */
    private int f95452l;

    public a() {
        this(false);
    }

    public a(int i10) {
        this(i10, f95433p);
    }

    public a(int i10, byte[] bArr) {
        this(i10, bArr, false);
    }

    public a(int i10, byte[] bArr, boolean z10) {
        if (bArr == null) {
            bArr = f95434q;
            i10 = 0;
        }
        this.f95442b = i10 > 0 ? (i10 / 4) * 4 : 0;
        byte[] bArr2 = new byte[bArr.length];
        this.f95443c = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        if (i10 > 0) {
            this.f95445e = bArr.length + 4;
        } else {
            this.f95445e = 4;
        }
        this.f95444d = this.f95445e - 1;
        if (!b(bArr)) {
            this.f95441a = z10 ? f95436s : f95435r;
            return;
        }
        throw new IllegalArgumentException("lineSeperator must not contain base64 characters: [" + F(bArr) + "]");
    }

    public a(boolean z10) {
        this(76, f95433p, z10);
    }

    public static boolean B(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (!C(bArr[i10]) && !E(bArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public static boolean C(byte b10) {
        if (b10 != 61) {
            if (b10 >= 0) {
                byte[] bArr = f95438u;
                if (b10 >= bArr.length || bArr[b10] == -1) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    private static boolean E(byte b10) {
        return b10 == 9 || b10 == 10 || b10 == 13 || b10 == 32;
    }

    private static String F(byte[] bArr) {
        try {
            return new String(bArr, "UTF8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    private void H() {
        this.f95446f = null;
        this.f95447g = 0;
        this.f95448h = 0;
        this.f95449i = 0;
        this.f95450j = 0;
        this.f95451k = false;
    }

    private void I() {
        byte[] bArr = this.f95446f;
        if (bArr == null) {
            this.f95446f = new byte[8192];
            this.f95447g = 0;
            this.f95448h = 0;
            return;
        }
        byte[] bArr2 = new byte[(bArr.length * 2)];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        this.f95446f = bArr2;
    }

    static byte[] K(BigInteger bigInteger) {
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

    private static boolean b(byte[] bArr) {
        for (byte C : bArr) {
            if (C(C)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] f(String str) {
        return new a().d(str);
    }

    public static byte[] g(byte[] bArr) {
        return new a().e(bArr);
    }

    public static BigInteger h(byte[] bArr) {
        return new BigInteger(1, g(bArr));
    }

    public static byte[] k(byte[] bArr) {
        return l(bArr, false);
    }

    public static byte[] l(byte[] bArr, boolean z10) {
        return m(bArr, z10, false);
    }

    public static byte[] m(byte[] bArr, boolean z10, boolean z11) {
        return n(bArr, z10, z11, Integer.MAX_VALUE);
    }

    public static byte[] n(byte[] bArr, boolean z10, boolean z11, int i10) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        long x10 = x(bArr, z10 ? 76 : 0, z10 ? f95433p : f95434q);
        if (x10 <= ((long) i10)) {
            return (z10 ? new a(z11) : new a(0, f95433p, z11)).j(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + x10 + ") than the specified maxium size of " + i10);
    }

    public static byte[] o(byte[] bArr) {
        return l(bArr, true);
    }

    public static String p(byte[] bArr) {
        return F(l(bArr, true));
    }

    public static String q(byte[] bArr, boolean z10) {
        return F(l(bArr, z10));
    }

    public static String r(byte[] bArr) {
        return F(l(bArr, false));
    }

    public static byte[] s(byte[] bArr) {
        return m(bArr, false, true);
    }

    public static String t(byte[] bArr) {
        return F(m(bArr, false, true));
    }

    public static byte[] u(BigInteger bigInteger) {
        if (bigInteger != null) {
            return l(K(bigInteger), false);
        }
        throw new NullPointerException("encodeInteger called with null parameter");
    }

    private byte[] w(String str) {
        try {
            return str.getBytes("UTF8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static long x(byte[] bArr, int i10, byte[] bArr2) {
        int i11 = (i10 / 4) * 4;
        long length = (long) ((bArr.length * 4) / 3);
        long j10 = length % 4;
        if (j10 != 0) {
            length += 4 - j10;
        }
        if (i11 <= 0) {
            return length;
        }
        long j11 = (long) i11;
        boolean z10 = length % j11 == 0;
        long length2 = length + ((length / j11) * ((long) bArr2.length));
        return !z10 ? length2 + ((long) bArr2.length) : length2;
    }

    /* access modifiers changed from: package-private */
    public boolean A() {
        return this.f95446f != null;
    }

    public boolean D() {
        return this.f95441a == f95436s;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001d, code lost:
        if (r4 >= r3.f95447g) goto L_0x001f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int G(byte[] r4, int r5, int r6) {
        /*
            r3 = this;
            byte[] r0 = r3.f95446f
            if (r0 == 0) goto L_0x0022
            int r0 = r3.a()
            int r6 = java.lang.Math.min(r0, r6)
            byte[] r0 = r3.f95446f
            r1 = 0
            if (r0 == r4) goto L_0x001f
            int r2 = r3.f95448h
            java.lang.System.arraycopy(r0, r2, r4, r5, r6)
            int r4 = r3.f95448h
            int r4 = r4 + r6
            r3.f95448h = r4
            int r5 = r3.f95447g
            if (r4 < r5) goto L_0x0021
        L_0x001f:
            r3.f95446f = r1
        L_0x0021:
            return r6
        L_0x0022:
            boolean r4 = r3.f95451k
            if (r4 == 0) goto L_0x0028
            r4 = -1
            goto L_0x0029
        L_0x0028:
            r4 = 0
        L_0x0029:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.util.a.G(byte[], int, int):int");
    }

    /* access modifiers changed from: package-private */
    public void J(byte[] bArr, int i10, int i11) {
        if (bArr != null && bArr.length == i11) {
            this.f95446f = bArr;
            this.f95447g = i10;
            this.f95448h = i10;
        }
    }

    /* access modifiers changed from: package-private */
    public int a() {
        if (this.f95446f != null) {
            return this.f95447g - this.f95448h;
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    public void c(byte[] bArr, int i10, int i11) {
        int i12;
        byte b10;
        if (!this.f95451k) {
            if (i11 < 0) {
                this.f95451k = true;
            }
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    break;
                }
                byte[] bArr2 = this.f95446f;
                if (bArr2 == null || bArr2.length - this.f95447g < this.f95444d) {
                    I();
                }
                int i14 = i10 + 1;
                byte b11 = bArr[i10];
                if (b11 == 61) {
                    this.f95451k = true;
                    break;
                }
                if (b11 >= 0) {
                    byte[] bArr3 = f95438u;
                    if (b11 < bArr3.length && (b10 = bArr3[b11]) >= 0) {
                        int i15 = this.f95450j + 1;
                        this.f95450j = i15;
                        int i16 = i15 % 4;
                        this.f95450j = i16;
                        int i17 = (this.f95452l << 6) + b10;
                        this.f95452l = i17;
                        if (i16 == 0) {
                            byte[] bArr4 = this.f95446f;
                            int i18 = this.f95447g;
                            int i19 = i18 + 1;
                            bArr4[i18] = (byte) ((i17 >> 16) & 255);
                            int i20 = i19 + 1;
                            bArr4[i19] = (byte) ((i17 >> 8) & 255);
                            this.f95447g = i20 + 1;
                            bArr4[i20] = (byte) (i17 & 255);
                        }
                    }
                }
                i13++;
                i10 = i14;
            }
            if (this.f95451k && (i12 = this.f95450j) != 0) {
                int i21 = this.f95452l << 6;
                this.f95452l = i21;
                if (i12 == 2) {
                    int i22 = i21 << 6;
                    this.f95452l = i22;
                    byte[] bArr5 = this.f95446f;
                    int i23 = this.f95447g;
                    this.f95447g = i23 + 1;
                    bArr5[i23] = (byte) ((i22 >> 16) & 255);
                } else if (i12 == 3) {
                    byte[] bArr6 = this.f95446f;
                    int i24 = this.f95447g;
                    int i25 = i24 + 1;
                    bArr6[i24] = (byte) ((i21 >> 16) & 255);
                    this.f95447g = i25 + 1;
                    bArr6[i25] = (byte) ((i21 >> 8) & 255);
                }
            }
        }
    }

    public byte[] d(String str) {
        return e(w(str));
    }

    public byte[] e(byte[] bArr) {
        H();
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        int length = (int) ((long) ((bArr.length * 3) / 4));
        J(new byte[length], 0, length);
        c(bArr, 0, bArr.length);
        c(bArr, 0, -1);
        int i10 = this.f95447g;
        byte[] bArr2 = new byte[i10];
        G(bArr2, 0, i10);
        return bArr2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v15, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v16, resolved type: byte} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i(byte[] r10, int r11, int r12) {
        /*
            r9 = this;
            boolean r0 = r9.f95451k
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            r0 = 0
            r1 = 1
            if (r12 >= 0) goto L_0x009d
            r9.f95451k = r1
            byte[] r10 = r9.f95446f
            if (r10 == 0) goto L_0x0017
            int r10 = r10.length
            int r11 = r9.f95447g
            int r10 = r10 - r11
            int r11 = r9.f95445e
            if (r10 >= r11) goto L_0x001a
        L_0x0017:
            r9.I()
        L_0x001a:
            int r10 = r9.f95450j
            r11 = 61
            if (r10 == r1) goto L_0x0057
            r12 = 2
            if (r10 == r12) goto L_0x0024
            goto L_0x0083
        L_0x0024:
            byte[] r10 = r9.f95446f
            int r1 = r9.f95447g
            int r2 = r1 + 1
            byte[] r3 = r9.f95441a
            int r4 = r9.f95452l
            int r5 = r4 >> 10
            r5 = r5 & 63
            byte r5 = r3[r5]
            r10[r1] = r5
            int r1 = r2 + 1
            int r5 = r4 >> 4
            r5 = r5 & 63
            byte r5 = r3[r5]
            r10[r2] = r5
            int r2 = r1 + 1
            r9.f95447g = r2
            int r12 = r4 << 2
            r12 = r12 & 63
            byte r12 = r3[r12]
            r10[r1] = r12
            byte[] r12 = f95435r
            if (r3 != r12) goto L_0x0083
            int r12 = r2 + 1
            r9.f95447g = r12
            r10[r2] = r11
            goto L_0x0083
        L_0x0057:
            byte[] r10 = r9.f95446f
            int r12 = r9.f95447g
            int r1 = r12 + 1
            byte[] r2 = r9.f95441a
            int r3 = r9.f95452l
            int r4 = r3 >> 2
            r4 = r4 & 63
            byte r4 = r2[r4]
            r10[r12] = r4
            int r12 = r1 + 1
            r9.f95447g = r12
            int r3 = r3 << 4
            r3 = r3 & 63
            byte r3 = r2[r3]
            r10[r1] = r3
            byte[] r1 = f95435r
            if (r2 != r1) goto L_0x0083
            int r1 = r12 + 1
            r10[r12] = r11
            int r12 = r1 + 1
            r9.f95447g = r12
            r10[r1] = r11
        L_0x0083:
            int r10 = r9.f95442b
            if (r10 <= 0) goto L_0x0117
            int r10 = r9.f95447g
            if (r10 <= 0) goto L_0x0117
            byte[] r11 = r9.f95443c
            byte[] r12 = r9.f95446f
            int r1 = r11.length
            java.lang.System.arraycopy(r11, r0, r12, r10, r1)
            int r10 = r9.f95447g
            byte[] r11 = r9.f95443c
            int r11 = r11.length
            int r10 = r10 + r11
            r9.f95447g = r10
            goto L_0x0117
        L_0x009d:
            r2 = r0
        L_0x009e:
            if (r2 >= r12) goto L_0x0117
            byte[] r3 = r9.f95446f
            if (r3 == 0) goto L_0x00ac
            int r3 = r3.length
            int r4 = r9.f95447g
            int r3 = r3 - r4
            int r4 = r9.f95445e
            if (r3 >= r4) goto L_0x00af
        L_0x00ac:
            r9.I()
        L_0x00af:
            int r3 = r9.f95450j
            int r3 = r3 + r1
            r9.f95450j = r3
            int r3 = r3 % 3
            r9.f95450j = r3
            int r4 = r11 + 1
            byte r11 = r10[r11]
            if (r11 >= 0) goto L_0x00c0
            int r11 = r11 + 256
        L_0x00c0:
            int r5 = r9.f95452l
            int r5 = r5 << 8
            int r5 = r5 + r11
            r9.f95452l = r5
            if (r3 != 0) goto L_0x0113
            byte[] r11 = r9.f95446f
            int r3 = r9.f95447g
            int r6 = r3 + 1
            byte[] r7 = r9.f95441a
            int r8 = r5 >> 18
            r8 = r8 & 63
            byte r8 = r7[r8]
            r11[r3] = r8
            int r3 = r6 + 1
            int r8 = r5 >> 12
            r8 = r8 & 63
            byte r8 = r7[r8]
            r11[r6] = r8
            int r6 = r3 + 1
            int r8 = r5 >> 6
            r8 = r8 & 63
            byte r8 = r7[r8]
            r11[r3] = r8
            int r3 = r6 + 1
            r9.f95447g = r3
            r5 = r5 & 63
            byte r5 = r7[r5]
            r11[r6] = r5
            int r5 = r9.f95449i
            int r5 = r5 + 4
            r9.f95449i = r5
            int r6 = r9.f95442b
            if (r6 <= 0) goto L_0x0113
            if (r6 > r5) goto L_0x0113
            byte[] r5 = r9.f95443c
            int r6 = r5.length
            java.lang.System.arraycopy(r5, r0, r11, r3, r6)
            int r11 = r9.f95447g
            byte[] r3 = r9.f95443c
            int r3 = r3.length
            int r11 = r11 + r3
            r9.f95447g = r11
            r9.f95449i = r0
        L_0x0113:
            int r2 = r2 + 1
            r11 = r4
            goto L_0x009e
        L_0x0117:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.util.a.i(byte[], int, int):void");
    }

    public byte[] j(byte[] bArr) {
        int i10;
        H();
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        int x10 = (int) x(bArr, this.f95442b, this.f95443c);
        byte[] bArr2 = new byte[x10];
        J(bArr2, 0, x10);
        i(bArr, 0, bArr.length);
        i(bArr, 0, -1);
        if (this.f95446f != bArr2) {
            G(bArr2, 0, x10);
        }
        if (!D() || (i10 = this.f95447g) >= x10) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr2, 0, bArr3, 0, i10);
        return bArr3;
    }

    public String v(byte[] bArr) {
        return F(j(bArr));
    }

    /* access modifiers changed from: package-private */
    public int y() {
        return this.f95442b;
    }

    /* access modifiers changed from: package-private */
    public byte[] z() {
        return (byte[]) this.f95443c.clone();
    }
}
