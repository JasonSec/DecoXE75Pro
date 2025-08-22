package org.apache.commons.codec.binary;

import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import um.a;
import um.b;

public class m implements a, b {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f94440a = new char[0];

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f94441b = new byte[0];

    /* renamed from: c  reason: collision with root package name */
    private static final int f94442c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f94443d = 2;

    /* renamed from: e  reason: collision with root package name */
    private static final int f94444e = 4;

    /* renamed from: f  reason: collision with root package name */
    private static final int f94445f = 8;

    /* renamed from: g  reason: collision with root package name */
    private static final int f94446g = 16;

    /* renamed from: h  reason: collision with root package name */
    private static final int f94447h = 32;

    /* renamed from: i  reason: collision with root package name */
    private static final int f94448i = 64;

    /* renamed from: j  reason: collision with root package name */
    private static final int f94449j = 128;

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f94450k = {1, 2, 4, 8, 16, 32, 64, 128};

    public static byte[] f(byte[] bArr) {
        if (h(bArr)) {
            return f94441b;
        }
        int length = bArr.length >> 3;
        byte[] bArr2 = new byte[length];
        int length2 = bArr.length - 1;
        int i10 = 0;
        while (i10 < length) {
            int i11 = 0;
            while (true) {
                int[] iArr = f94450k;
                if (i11 >= iArr.length) {
                    break;
                }
                if (bArr[length2 - i11] == 49) {
                    bArr2[i10] = (byte) (iArr[i11] | bArr2[i10]);
                }
                i11++;
            }
            i10++;
            length2 -= 8;
        }
        return bArr2;
    }

    public static byte[] g(char[] cArr) {
        if (cArr == null || cArr.length == 0) {
            return f94441b;
        }
        int length = cArr.length >> 3;
        byte[] bArr = new byte[length];
        int length2 = cArr.length - 1;
        int i10 = 0;
        while (i10 < length) {
            int i11 = 0;
            while (true) {
                int[] iArr = f94450k;
                if (i11 >= iArr.length) {
                    break;
                }
                if (cArr[length2 - i11] == '1') {
                    bArr[i10] = (byte) (iArr[i11] | bArr[i10]);
                }
                i11++;
            }
            i10++;
            length2 -= 8;
        }
        return bArr;
    }

    private static boolean h(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    public static byte[] i(byte[] bArr) {
        if (h(bArr)) {
            return f94441b;
        }
        int length = bArr.length << 3;
        byte[] bArr2 = new byte[length];
        int i10 = length - 1;
        int i11 = 0;
        while (i11 < bArr.length) {
            int i12 = 0;
            while (true) {
                int[] iArr = f94450k;
                if (i12 >= iArr.length) {
                    break;
                }
                if ((iArr[i12] & bArr[i11]) == 0) {
                    bArr2[i10 - i12] = 48;
                } else {
                    bArr2[i10 - i12] = 49;
                }
                i12++;
            }
            i11++;
            i10 -= 8;
        }
        return bArr2;
    }

    public static char[] j(byte[] bArr) {
        if (h(bArr)) {
            return f94440a;
        }
        int length = bArr.length << 3;
        char[] cArr = new char[length];
        int i10 = length - 1;
        int i11 = 0;
        while (i11 < bArr.length) {
            int i12 = 0;
            while (true) {
                int[] iArr = f94450k;
                if (i12 >= iArr.length) {
                    break;
                }
                if ((iArr[i12] & bArr[i11]) == 0) {
                    cArr[i10 - i12] = '0';
                } else {
                    cArr[i10 - i12] = '1';
                }
                i12++;
            }
            i11++;
            i10 -= 8;
        }
        return cArr;
    }

    public static String k(byte[] bArr) {
        return new String(j(bArr));
    }

    public byte[] a(byte[] bArr) {
        return f(bArr);
    }

    public Object d(Object obj) throws DecoderException {
        if (obj == null) {
            return f94441b;
        }
        if (obj instanceof byte[]) {
            return f((byte[]) obj);
        }
        if (obj instanceof char[]) {
            return g((char[]) obj);
        }
        if (obj instanceof String) {
            return g(((String) obj).toCharArray());
        }
        throw new DecoderException("argument not a byte array");
    }

    public byte[] e(byte[] bArr) {
        return i(bArr);
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof byte[]) {
            return j((byte[]) obj);
        }
        throw new EncoderException("argument not a byte array");
    }

    public byte[] l(String str) {
        return str == null ? f94441b : g(str.toCharArray());
    }
}
