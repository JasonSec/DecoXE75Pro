package jcifs.util;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f92145a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static void a(int i10, char[] cArr, int i11, int i12) {
        while (i12 > 0) {
            int i13 = (i11 + i12) - 1;
            if (i13 < cArr.length) {
                cArr[i13] = f92145a[i10 & 15];
            }
            if (i10 != 0) {
                i10 >>>= 4;
            }
            i12--;
        }
    }

    public static void b(long j10, char[] cArr, int i10, int i11) {
        while (i11 > 0) {
            cArr[(i10 + i11) - 1] = f92145a[(int) (15 & j10)];
            if (j10 != 0) {
                j10 >>>= 4;
            }
            i11--;
        }
    }

    public static String c(int i10, int i11) {
        char[] cArr = new char[i11];
        a(i10, cArr, 0, i11);
        return new String(cArr);
    }

    public static String d(long j10, int i10) {
        char[] cArr = new char[i10];
        b(j10, cArr, 0, i10);
        return new String(cArr);
    }

    public static String e(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    public static String f(byte[] bArr, int i10, int i11) {
        char[] cArr = new char[(i11 * 2)];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i12 + 1;
            char[] cArr2 = f92145a;
            byte b10 = bArr[i10 + i13];
            cArr[i12] = cArr2[(b10 >> 4) & 15];
            i12 = i14 + 1;
            cArr[i14] = cArr2[b10 & BinaryMemcacheOpcodes.PREPEND];
        }
        return new String(cArr);
    }
}
