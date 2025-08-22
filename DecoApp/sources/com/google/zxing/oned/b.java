package com.google.zxing.oned;

import i.c;

public final class b extends r {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f27221a;

    /* renamed from: b  reason: collision with root package name */
    private static final char[] f27222b = {'T', 'N', '*', 'E'};

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f27223c = {c.f16177b, ':', '+', '.'};

    /* renamed from: d  reason: collision with root package name */
    private static final char f27224d;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f27221a = cArr;
        f27224d = cArr[0];
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean[] d(java.lang.String r11) {
        /*
            r10 = this;
            int r0 = r11.length()
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 >= r1) goto L_0x001e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        L_0x000e:
            char r1 = f27224d
            r0.append(r1)
            r0.append(r11)
            r0.append(r1)
            java.lang.String r11 = r0.toString()
            goto L_0x0071
        L_0x001e:
            char r0 = r11.charAt(r2)
            char r0 = java.lang.Character.toUpperCase(r0)
            int r1 = r11.length()
            int r1 = r1 - r3
            char r1 = r11.charAt(r1)
            char r1 = java.lang.Character.toUpperCase(r1)
            char[] r4 = f27221a
            boolean r5 = com.google.zxing.oned.a.h(r4, r0)
            boolean r4 = com.google.zxing.oned.a.h(r4, r1)
            char[] r6 = f27222b
            boolean r0 = com.google.zxing.oned.a.h(r6, r0)
            boolean r1 = com.google.zxing.oned.a.h(r6, r1)
            java.lang.String r6 = "Invalid start/end guards: "
            if (r5 == 0) goto L_0x0058
            if (r4 == 0) goto L_0x004e
            goto L_0x0071
        L_0x004e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r6.concat(r11)
            r0.<init>(r11)
            throw r0
        L_0x0058:
            if (r0 == 0) goto L_0x0067
            if (r1 == 0) goto L_0x005d
            goto L_0x0071
        L_0x005d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r6.concat(r11)
            r0.<init>(r11)
            throw r0
        L_0x0067:
            if (r4 != 0) goto L_0x0143
            if (r1 != 0) goto L_0x0143
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            goto L_0x000e
        L_0x0071:
            r0 = 20
            r1 = r3
        L_0x0074:
            int r4 = r11.length()
            int r4 = r4 - r3
            if (r1 >= r4) goto L_0x00c7
            char r4 = r11.charAt(r1)
            boolean r4 = java.lang.Character.isDigit(r4)
            if (r4 != 0) goto L_0x00c2
            char r4 = r11.charAt(r1)
            r5 = 45
            if (r4 == r5) goto L_0x00c2
            char r4 = r11.charAt(r1)
            r5 = 36
            if (r4 != r5) goto L_0x0096
            goto L_0x00c2
        L_0x0096:
            char[] r4 = f27223c
            char r5 = r11.charAt(r1)
            boolean r4 = com.google.zxing.oned.a.h(r4, r5)
            if (r4 == 0) goto L_0x00a5
            int r0 = r0 + 10
            goto L_0x00c4
        L_0x00a5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Cannot encode : '"
            r2.<init>(r3)
            char r11 = r11.charAt(r1)
            r2.append(r11)
            r11 = 39
            r2.append(r11)
            java.lang.String r11 = r2.toString()
            r0.<init>(r11)
            throw r0
        L_0x00c2:
            int r0 = r0 + 9
        L_0x00c4:
            int r1 = r1 + 1
            goto L_0x0074
        L_0x00c7:
            int r1 = r11.length()
            int r1 = r1 - r3
            int r0 = r0 + r1
            boolean[] r0 = new boolean[r0]
            r1 = r2
            r4 = r1
        L_0x00d1:
            int r5 = r11.length()
            if (r1 >= r5) goto L_0x0142
            char r5 = r11.charAt(r1)
            char r5 = java.lang.Character.toUpperCase(r5)
            if (r1 == 0) goto L_0x00e8
            int r6 = r11.length()
            int r6 = r6 - r3
            if (r1 != r6) goto L_0x0104
        L_0x00e8:
            r6 = 42
            if (r5 == r6) goto L_0x0102
            r6 = 69
            if (r5 == r6) goto L_0x00ff
            r6 = 78
            if (r5 == r6) goto L_0x00fc
            r6 = 84
            if (r5 == r6) goto L_0x00f9
            goto L_0x0104
        L_0x00f9:
            r5 = 65
            goto L_0x0104
        L_0x00fc:
            r5 = 66
            goto L_0x0104
        L_0x00ff:
            r5 = 68
            goto L_0x0104
        L_0x0102:
            r5 = 67
        L_0x0104:
            r6 = r2
        L_0x0105:
            char[] r7 = com.google.zxing.oned.a.f27213g
            int r8 = r7.length
            if (r6 >= r8) goto L_0x0116
            char r7 = r7[r6]
            if (r5 != r7) goto L_0x0113
            int[] r5 = com.google.zxing.oned.a.f27214h
            r5 = r5[r6]
            goto L_0x0117
        L_0x0113:
            int r6 = r6 + 1
            goto L_0x0105
        L_0x0116:
            r5 = r2
        L_0x0117:
            r6 = r2
            r8 = r6
            r7 = r3
        L_0x011a:
            r9 = 7
            if (r6 >= r9) goto L_0x0134
            r0[r4] = r7
            int r4 = r4 + 1
            int r9 = 6 - r6
            int r9 = r5 >> r9
            r9 = r9 & r3
            if (r9 == 0) goto L_0x012e
            if (r8 != r3) goto L_0x012b
            goto L_0x012e
        L_0x012b:
            int r8 = r8 + 1
            goto L_0x011a
        L_0x012e:
            r7 = r7 ^ 1
            int r6 = r6 + 1
            r8 = r2
            goto L_0x011a
        L_0x0134:
            int r5 = r11.length()
            int r5 = r5 - r3
            if (r1 >= r5) goto L_0x013f
            r0[r4] = r2
            int r4 = r4 + 1
        L_0x013f:
            int r1 = r1 + 1
            goto L_0x00d1
        L_0x0142:
            return r0
        L_0x0143:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r6.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.b.d(java.lang.String):boolean[]");
    }
}
