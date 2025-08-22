package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.x1;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;

public class z implements f {

    /* renamed from: d  reason: collision with root package name */
    protected static final int f50279d = 8;

    /* renamed from: e  reason: collision with root package name */
    private static byte[] f50280e = {4, 10, 9, 2, 13, 8, 0, BinaryMemcacheOpcodes.APPEND, 6, 11, 1, 12, 7, BinaryMemcacheOpcodes.PREPEND, 5, 3, BinaryMemcacheOpcodes.APPEND, 11, 4, 12, 6, 13, BinaryMemcacheOpcodes.PREPEND, 10, 2, 3, 8, 1, 0, 7, 5, 9, 5, 8, 1, 13, 10, 3, 4, 2, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 12, 7, 6, 0, 9, 11, 7, 13, 10, 1, 0, 8, 9, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 4, 6, 12, 11, 2, 5, 3, 6, 12, 7, 1, 5, BinaryMemcacheOpcodes.PREPEND, 13, 8, 4, 10, 9, BinaryMemcacheOpcodes.APPEND, 0, 3, 11, 2, 4, 11, 10, 0, 7, 2, 1, 13, 3, 6, 8, 5, 9, 12, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 13, 11, 4, 1, 3, BinaryMemcacheOpcodes.PREPEND, 5, 9, 0, 10, BinaryMemcacheOpcodes.APPEND, 7, 6, 8, 2, 12, 1, BinaryMemcacheOpcodes.PREPEND, 13, 0, 5, 7, 10, 4, 9, 2, 3, BinaryMemcacheOpcodes.APPEND, 6, 11, 8, 12};

    /* renamed from: f  reason: collision with root package name */
    private static byte[] f50281f = {4, 2, BinaryMemcacheOpcodes.PREPEND, 5, 9, 1, 0, 8, BinaryMemcacheOpcodes.APPEND, 3, 11, 12, 13, 7, 10, 6, 12, 9, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 8, 1, 3, 10, 2, 7, 4, 13, 6, 0, 11, 5, 13, 8, BinaryMemcacheOpcodes.APPEND, 12, 7, 3, 9, 10, 1, 5, 2, 4, 6, BinaryMemcacheOpcodes.PREPEND, 0, 11, BinaryMemcacheOpcodes.APPEND, 9, 11, 2, 5, BinaryMemcacheOpcodes.PREPEND, 7, 1, 0, 13, 12, 6, 10, 4, 3, 8, 3, BinaryMemcacheOpcodes.APPEND, 5, 9, 6, 8, 0, 13, 10, 11, 7, 12, 2, 1, BinaryMemcacheOpcodes.PREPEND, 4, 8, BinaryMemcacheOpcodes.PREPEND, 6, 11, 1, 9, 12, 5, 13, 3, 7, 10, 0, BinaryMemcacheOpcodes.APPEND, 2, 4, 9, 11, 12, 0, 3, 6, 7, 5, 4, 8, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 1, 10, 2, 13, 12, 6, 5, 2, 11, 0, 9, 13, 3, BinaryMemcacheOpcodes.APPEND, 7, 10, BinaryMemcacheOpcodes.PREPEND, 4, 1, 8};

    /* renamed from: g  reason: collision with root package name */
    private static byte[] f50282g = {9, 6, 3, 2, 8, 11, 1, 7, 10, 4, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 12, 0, 13, 5, 3, 7, BinaryMemcacheOpcodes.APPEND, 9, 8, 10, BinaryMemcacheOpcodes.PREPEND, 0, 5, 2, 6, 12, 11, 4, 13, 1, BinaryMemcacheOpcodes.APPEND, 4, 6, 2, 11, 3, 13, 8, 12, BinaryMemcacheOpcodes.PREPEND, 5, 10, 0, 7, 1, 9, BinaryMemcacheOpcodes.APPEND, 7, 10, 12, 13, 1, 3, 9, 0, 2, 11, 4, BinaryMemcacheOpcodes.PREPEND, 8, 5, 6, 11, 5, 1, 9, 8, 13, BinaryMemcacheOpcodes.PREPEND, 0, BinaryMemcacheOpcodes.APPEND, 4, 2, 3, 12, 7, 10, 6, 3, 10, 13, 12, 1, 2, 0, 11, 7, 5, 9, 4, 8, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 6, 1, 13, 2, 9, 7, 10, 6, 0, 8, 12, 4, 5, BinaryMemcacheOpcodes.PREPEND, 3, 11, BinaryMemcacheOpcodes.APPEND, 11, 10, BinaryMemcacheOpcodes.PREPEND, 5, 0, 12, BinaryMemcacheOpcodes.APPEND, 8, 6, 2, 3, 9, 1, 7, 13, 4};

    /* renamed from: h  reason: collision with root package name */
    private static byte[] f50283h = {8, 4, 11, 1, 3, 5, 0, 9, 2, BinaryMemcacheOpcodes.APPEND, 10, 12, 13, 6, 7, BinaryMemcacheOpcodes.PREPEND, 0, 1, 2, 10, 4, 13, 5, 12, 9, 7, 3, BinaryMemcacheOpcodes.PREPEND, 11, 8, 6, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.APPEND, 12, 0, 10, 9, 2, 13, 11, 7, 5, 8, BinaryMemcacheOpcodes.PREPEND, 3, 6, 1, 4, 7, 5, 0, 13, 11, 6, 1, 2, 3, 10, 12, BinaryMemcacheOpcodes.PREPEND, 4, BinaryMemcacheOpcodes.APPEND, 9, 8, 2, 7, 12, BinaryMemcacheOpcodes.PREPEND, 9, 5, 10, 11, 1, 4, 0, 13, 6, 8, BinaryMemcacheOpcodes.APPEND, 3, 8, 3, 2, 6, 4, 13, BinaryMemcacheOpcodes.APPEND, 11, 12, 1, 7, BinaryMemcacheOpcodes.PREPEND, 10, 0, 9, 5, 5, 2, 10, 11, 9, 1, 12, 3, 7, 4, 13, 0, 6, BinaryMemcacheOpcodes.PREPEND, 8, BinaryMemcacheOpcodes.APPEND, 0, 4, 11, BinaryMemcacheOpcodes.APPEND, 8, 3, 7, 1, 10, 2, 9, 6, BinaryMemcacheOpcodes.PREPEND, 13, 5, 12};

    /* renamed from: i  reason: collision with root package name */
    private static byte[] f50284i = {1, 11, 12, 2, 9, 13, 0, BinaryMemcacheOpcodes.PREPEND, 4, 5, 8, BinaryMemcacheOpcodes.APPEND, 10, 7, 6, 3, 0, 1, 7, 13, 11, 4, 5, 2, 8, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 12, 9, 10, 6, 3, 8, 2, 5, 0, 4, 9, BinaryMemcacheOpcodes.PREPEND, 10, 3, 7, 12, 13, 6, BinaryMemcacheOpcodes.APPEND, 1, 11, 3, 6, 0, 1, 5, 13, 10, 8, 11, 2, 9, 7, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 12, 4, 8, 13, 11, 0, 4, 5, 1, 2, 9, 3, 12, BinaryMemcacheOpcodes.APPEND, 6, BinaryMemcacheOpcodes.PREPEND, 10, 7, 12, 9, 11, 1, 8, BinaryMemcacheOpcodes.APPEND, 2, 4, 7, 3, 6, 5, 10, 0, BinaryMemcacheOpcodes.PREPEND, 13, 10, 9, 6, 8, 13, BinaryMemcacheOpcodes.APPEND, 2, 0, BinaryMemcacheOpcodes.PREPEND, 3, 5, 11, 4, 1, 12, 7, 7, 4, 0, 5, 10, 2, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 12, 6, 1, 11, 13, 9, 3, 8};

    /* renamed from: j  reason: collision with root package name */
    private static byte[] f50285j = {BinaryMemcacheOpcodes.PREPEND, 12, 2, 10, 6, 4, 5, 0, 7, 9, BinaryMemcacheOpcodes.APPEND, 13, 1, 11, 8, 3, 11, 6, 3, 4, 12, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 2, 7, 13, 8, 0, 5, 10, 9, 1, 1, 12, 11, 0, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 6, 5, 10, 13, 4, 8, 9, 3, 7, 2, 1, 5, BinaryMemcacheOpcodes.APPEND, 12, 10, 7, 0, 13, 6, 2, 11, 4, 9, 3, BinaryMemcacheOpcodes.PREPEND, 8, 0, 12, 8, 9, 13, 2, 10, 11, 7, 3, 6, 5, 4, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 1, 8, 0, BinaryMemcacheOpcodes.PREPEND, 3, 2, 5, BinaryMemcacheOpcodes.APPEND, 11, 1, 10, 4, 7, 12, 9, 13, 6, 3, 0, 6, BinaryMemcacheOpcodes.PREPEND, 1, BinaryMemcacheOpcodes.APPEND, 9, 2, 13, 8, 12, 4, 11, 10, 5, 7, 1, 10, 6, 8, BinaryMemcacheOpcodes.PREPEND, 11, 0, 4, 12, 3, 5, 9, 7, 13, 2, BinaryMemcacheOpcodes.APPEND};

    /* renamed from: k  reason: collision with root package name */
    private static byte[] f50286k = {12, 4, 6, 2, 10, 5, 11, 9, BinaryMemcacheOpcodes.APPEND, 8, 13, 7, 0, 3, BinaryMemcacheOpcodes.PREPEND, 1, 6, 8, 2, 3, 9, 10, 5, 12, 1, BinaryMemcacheOpcodes.APPEND, 4, 7, 11, 13, 0, BinaryMemcacheOpcodes.PREPEND, 11, 3, 5, 8, 2, BinaryMemcacheOpcodes.PREPEND, 10, 13, BinaryMemcacheOpcodes.APPEND, 1, 7, 4, 12, 9, 6, 0, 12, 8, 2, 1, 13, 4, BinaryMemcacheOpcodes.PREPEND, 6, 7, 0, 10, 5, 3, BinaryMemcacheOpcodes.APPEND, 9, 11, 7, BinaryMemcacheOpcodes.PREPEND, 5, 10, 8, 1, 6, 13, 0, 9, 3, BinaryMemcacheOpcodes.APPEND, 11, 4, 2, 12, 5, 13, BinaryMemcacheOpcodes.PREPEND, 6, 9, 2, 12, 10, 11, 7, 8, 1, 4, 3, BinaryMemcacheOpcodes.APPEND, 0, 8, BinaryMemcacheOpcodes.APPEND, 2, 5, 6, 9, 1, 12, BinaryMemcacheOpcodes.PREPEND, 4, 11, 0, 13, 10, 3, 7, 1, 7, BinaryMemcacheOpcodes.APPEND, 13, 0, 5, 8, 3, 4, BinaryMemcacheOpcodes.PREPEND, 10, 6, 9, 12, 11, 2};

    /* renamed from: l  reason: collision with root package name */
    private static byte[] f50287l = {4, 10, 9, 2, 13, 8, 0, BinaryMemcacheOpcodes.APPEND, 6, 11, 1, 12, 7, BinaryMemcacheOpcodes.PREPEND, 5, 3, BinaryMemcacheOpcodes.APPEND, 11, 4, 12, 6, 13, BinaryMemcacheOpcodes.PREPEND, 10, 2, 3, 8, 1, 0, 7, 5, 9, 5, 8, 1, 13, 10, 3, 4, 2, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 12, 7, 6, 0, 9, 11, 7, 13, 10, 1, 0, 8, 9, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 4, 6, 12, 11, 2, 5, 3, 6, 12, 7, 1, 5, BinaryMemcacheOpcodes.PREPEND, 13, 8, 4, 10, 9, BinaryMemcacheOpcodes.APPEND, 0, 3, 11, 2, 4, 11, 10, 0, 7, 2, 1, 13, 3, 6, 8, 5, 9, 12, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 13, 11, 4, 1, 3, BinaryMemcacheOpcodes.PREPEND, 5, 9, 0, 10, BinaryMemcacheOpcodes.APPEND, 7, 6, 8, 2, 12, 1, BinaryMemcacheOpcodes.PREPEND, 13, 0, 5, 7, 10, 4, 9, 2, 3, BinaryMemcacheOpcodes.APPEND, 6, 11, 8, 12};

    /* renamed from: m  reason: collision with root package name */
    private static byte[] f50288m = {10, 4, 5, 6, 8, 1, 3, 7, 13, 12, BinaryMemcacheOpcodes.APPEND, 0, 9, 2, 11, BinaryMemcacheOpcodes.PREPEND, 5, BinaryMemcacheOpcodes.PREPEND, 4, 0, 2, 13, 11, 9, 1, 7, 6, 3, 12, BinaryMemcacheOpcodes.APPEND, 10, 8, 7, BinaryMemcacheOpcodes.PREPEND, 12, BinaryMemcacheOpcodes.APPEND, 9, 4, 1, 0, 3, 11, 5, 2, 6, 10, 8, 13, 4, 10, 7, 12, 0, BinaryMemcacheOpcodes.PREPEND, 2, 8, BinaryMemcacheOpcodes.APPEND, 1, 6, 5, 13, 11, 9, 3, 7, 6, 4, 11, 9, 12, 2, 10, 1, 8, 0, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 13, 3, 5, 7, 6, 2, 4, 13, 9, BinaryMemcacheOpcodes.PREPEND, 0, 10, 1, 5, 11, 8, BinaryMemcacheOpcodes.APPEND, 12, 3, 13, BinaryMemcacheOpcodes.APPEND, 4, 1, 7, 0, 5, 10, 3, 12, 8, BinaryMemcacheOpcodes.PREPEND, 6, 2, 9, 11, 1, 3, 10, 9, 5, 11, 4, BinaryMemcacheOpcodes.PREPEND, 8, 6, 7, BinaryMemcacheOpcodes.APPEND, 13, 0, 2, 12};

    /* renamed from: n  reason: collision with root package name */
    private static Hashtable f50289n = new Hashtable();

    /* renamed from: a  reason: collision with root package name */
    private int[] f50290a = null;

    /* renamed from: b  reason: collision with root package name */
    private boolean f50291b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50292c = f50280e;

    static {
        f("Default", f50280e);
        f("E-TEST", f50281f);
        f("E-A", f50282g);
        f("E-B", f50283h);
        f("E-C", f50284i);
        f("E-D", f50285j);
        f("Param-Z", f50286k);
        f("D-TEST", f50287l);
        f("D-A", f50288m);
    }

    private void c(int[] iArr, byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12;
        int i13;
        int g10 = g(bArr, i10);
        int g11 = g(bArr, i10 + 4);
        int i14 = 7;
        if (this.f50291b) {
            for (int i15 = 0; i15 < 3; i15++) {
                int i16 = 0;
                while (i16 < 8) {
                    i16++;
                    int i17 = g10;
                    g10 = g11 ^ e(g10, iArr[i16]);
                    g11 = i17;
                }
            }
            i12 = g11;
            i13 = g10;
            while (i14 > 0) {
                i14--;
                int e10 = i12 ^ e(i13, iArr[i14]);
                i12 = i13;
                i13 = e10;
            }
        } else {
            int i18 = 0;
            while (i18 < 8) {
                i18++;
                int i19 = g10;
                g10 = g11 ^ e(g10, iArr[i18]);
                g11 = i19;
            }
            i12 = g11;
            i13 = g10;
            int i20 = 0;
            while (i20 < 3) {
                int i21 = 7;
                while (i21 >= 0 && (i20 != 2 || i21 != 0)) {
                    i21--;
                    int e11 = i12 ^ e(i13, iArr[i21]);
                    i12 = i13;
                    i13 = e11;
                }
                i20++;
            }
        }
        k(i13, bArr2, i11);
        k(e(i13, iArr[0]) ^ i12, bArr2, i11 + 4);
    }

    private int e(int i10, int i11) {
        int i12 = i11 + i10;
        byte[] bArr = this.f50292c;
        int i13 = (bArr[((i12 >> 0) & 15) + 0] << 0) + (bArr[((i12 >> 4) & 15) + 16] << 4) + (bArr[((i12 >> 8) & 15) + 32] << 8) + (bArr[((i12 >> 12) & 15) + 48] << 12) + (bArr[((i12 >> 16) & 15) + 64] << 16) + (bArr[((i12 >> 20) & 15) + 80] << 20) + (bArr[((i12 >> 24) & 15) + 96] << BinaryMemcacheOpcodes.FLUSHQ) + (bArr[((i12 >> 28) & 15) + 112] << BinaryMemcacheOpcodes.TOUCH);
        return (i13 << 11) | (i13 >>> 21);
    }

    private static void f(String str, byte[] bArr) {
        f50289n.put(Strings.o(str), bArr);
    }

    private int g(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] << BinaryMemcacheOpcodes.FLUSHQ) & -16777216) + ((bArr[i10 + 2] << 16) & 16711680) + ((bArr[i10 + 1] << 8) & 65280) + (bArr[i10] & 255);
    }

    private int[] h(boolean z10, byte[] bArr) {
        this.f50291b = z10;
        if (bArr.length == 32) {
            int[] iArr = new int[8];
            for (int i10 = 0; i10 != 8; i10++) {
                iArr[i10] = g(bArr, i10 * 4);
            }
            return iArr;
        }
        throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
    }

    public static byte[] i(String str) {
        byte[] bArr = (byte[]) f50289n.get(Strings.o(str));
        if (bArr != null) {
            return a.p(bArr);
        }
        throw new IllegalArgumentException("Unknown S-Box - possible types: \"Default\", \"E-Test\", \"E-A\", \"E-B\", \"E-C\", \"E-D\", \"Param-Z\", \"D-Test\", \"D-A\".");
    }

    public static String j(byte[] bArr) {
        Enumeration keys = f50289n.keys();
        while (keys.hasMoreElements()) {
            String str = (String) keys.nextElement();
            if (a.g((byte[]) f50289n.get(str), bArr)) {
                return str;
            }
        }
        throw new IllegalArgumentException("SBOX provided did not map to a known one");
    }

    private void k(int i10, byte[] bArr, int i11) {
        bArr[i11 + 3] = (byte) (i10 >>> 24);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11] = (byte) i10;
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof x1) {
            x1 x1Var = (x1) kVar;
            byte[] b10 = x1Var.b();
            if (b10.length == f50280e.length) {
                this.f50292c = a.p(b10);
                if (x1Var.a() != null) {
                    this.f50290a = h(z10, ((n1) x1Var.a()).a());
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("invalid S-box passed to GOST28147 init");
        } else if (kVar instanceof n1) {
            this.f50290a = h(z10, ((n1) kVar).a());
        } else if (kVar != null) {
            throw new IllegalArgumentException("invalid parameter passed to GOST28147 init - " + kVar.getClass().getName());
        }
    }

    public String b() {
        return "GOST28147";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = this.f50290a;
        if (iArr == null) {
            throw new IllegalStateException("GOST28147 engine not initialised");
        } else if (i10 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 8 <= bArr2.length) {
            c(iArr, bArr, i10, bArr2, i11);
            return 8;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public int getBlockSize() {
        return 8;
    }

    public void reset() {
    }
}
