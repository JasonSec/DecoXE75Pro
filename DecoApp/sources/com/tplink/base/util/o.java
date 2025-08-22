package com.tplink.base.util;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

public class o {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f45349a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b  reason: collision with root package name */
    private static final char[] f45350b = new char[256];

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f45351c = new char[256];

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f45352d = new byte[103];

    static {
        for (int i10 = 0; i10 < 256; i10++) {
            char[] cArr = f45350b;
            char[] cArr2 = f45349a;
            cArr[i10] = cArr2[(i10 >> 4) & 15];
            f45351c[i10] = cArr2[i10 & 15];
        }
        for (int i11 = 0; i11 <= 70; i11++) {
            f45352d[i11] = -1;
        }
        for (byte b10 = 0; b10 < 10; b10 = (byte) (b10 + 1)) {
            f45352d[b10 + 48] = b10;
        }
        for (byte b11 = 0; b11 < 6; b11 = (byte) (b11 + 1)) {
            byte[] bArr = f45352d;
            byte b12 = (byte) (b11 + 10);
            bArr[b11 + 65] = b12;
            bArr[b11 + 97] = b12;
        }
    }

    public static String a(int i10) {
        if (i10 > 255 || i10 < 0) {
            throw new IllegalArgumentException("The int converting to hex should be in range 0~255");
        }
        return String.valueOf(f45350b[i10]) + String.valueOf(f45351c[i10]);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001c, code lost:
        r2 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] b(java.lang.String r11) {
        /*
            int r0 = r11.length()
            r1 = r0 & 1
            if (r1 != 0) goto L_0x0057
            int r1 = r0 >> 1
            byte[] r1 = new byte[r1]
            r2 = 0
            r3 = r2
            r4 = r3
        L_0x000f:
            if (r3 >= r0) goto L_0x003d
            int r5 = r3 + 1
            char r3 = r11.charAt(r3)
            r6 = 102(0x66, float:1.43E-43)
            r7 = 1
            if (r3 <= r6) goto L_0x001e
        L_0x001c:
            r2 = r7
            goto L_0x003d
        L_0x001e:
            byte[] r8 = f45352d
            byte r3 = r8[r3]
            r9 = -1
            if (r3 != r9) goto L_0x0026
            goto L_0x001c
        L_0x0026:
            int r10 = r5 + 1
            char r5 = r11.charAt(r5)
            if (r5 <= r6) goto L_0x002f
            goto L_0x001c
        L_0x002f:
            byte r5 = r8[r5]
            if (r5 != r9) goto L_0x0034
            goto L_0x001c
        L_0x0034:
            int r3 = r3 << 4
            r3 = r3 | r5
            byte r3 = (byte) r3
            r1[r4] = r3
            int r4 = r4 + r7
            r3 = r10
            goto L_0x000f
        L_0x003d:
            if (r2 != 0) goto L_0x0040
            return r1
        L_0x0040:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Invalid hexadecimal digit: "
            r1.append(r2)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            r0.<init>(r11)
            throw r0
        L_0x0057:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Odd number of characters."
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.o.b(java.lang.String):byte[]");
    }

    public static String c(byte[] bArr, boolean z10) {
        byte b10;
        char[] cArr = new char[(bArr.length * 2)];
        int i10 = 0;
        int i11 = 0;
        while (i10 < bArr.length && ((b10 = bArr[i10] & 255) != 0 || !z10)) {
            int i12 = i11 + 1;
            cArr[i11] = f45350b[b10];
            i11 = i12 + 1;
            cArr[i12] = f45351c[b10];
            i10++;
        }
        return new String(cArr, 0, i11);
    }

    public static byte[] d(String str) {
        return b(str.replaceAll(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, ""));
    }
}
