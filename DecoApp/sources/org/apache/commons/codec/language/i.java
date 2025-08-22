package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;

public class i implements um.i {

    /* renamed from: b  reason: collision with root package name */
    private static final String f94671b = "AEIOU";

    /* renamed from: c  reason: collision with root package name */
    private static final String f94672c = "EIY";

    /* renamed from: d  reason: collision with root package name */
    private static final String f94673d = "CSPTG";

    /* renamed from: a  reason: collision with root package name */
    private int f94674a = 4;

    private boolean b(int i10, int i11) {
        return i11 + 1 == i10;
    }

    private boolean f(StringBuilder sb2, int i10, char c10) {
        return i10 >= 0 && i10 < sb2.length() - 1 && sb2.charAt(i10 + 1) == c10;
    }

    private boolean g(StringBuilder sb2, int i10, char c10) {
        return i10 > 0 && i10 < sb2.length() && sb2.charAt(i10 - 1) == c10;
    }

    private boolean h(StringBuilder sb2, int i10) {
        return f94671b.indexOf(sb2.charAt(i10)) >= 0;
    }

    private boolean j(StringBuilder sb2, int i10, String str) {
        if (i10 < 0 || (str.length() + i10) - 1 >= sb2.length()) {
            return false;
        }
        return sb2.substring(i10, str.length() + i10).equals(str);
    }

    public int a() {
        return this.f94674a;
    }

    public String c(String str) {
        return i(str);
    }

    public boolean d(String str, String str2) {
        return i(str).equals(i(str2));
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return i((String) obj);
        }
        throw new EncoderException("Parameter supplied to Metaphone encode is not of type java.lang.String");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x020a, code lost:
        if (f(r2, r5, 'H') != false) goto L_0x010d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x021e, code lost:
        if (h(r2, 2) != false) goto L_0x010d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x022e, code lost:
        if (b(r1, r5) != false) goto L_0x0235;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0231, code lost:
        if (r5 == 0) goto L_0x019f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0235, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006c, code lost:
        if (r1[1] == 'N') goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0073, code lost:
        if (r1[1] == 'E') goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00ac, code lost:
        r4.append('S');
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00bd, code lost:
        if (h(r2, r5 + 1) != false) goto L_0x019f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c1, code lost:
        r4.append('F');
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0106, code lost:
        if (j(r2, r5, "SIA") == false) goto L_0x00ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0108, code lost:
        r4.append('X');
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0116, code lost:
        if (f(r2, r5, 'H') != false) goto L_0x00c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x011f, code lost:
        if (g(r2, r5, 'C') != false) goto L_0x0235;
     */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0241  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x007e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0088 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x009c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String i(java.lang.String r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            if (r1 == 0) goto L_0x024f
            int r2 = r17.length()
            if (r2 != 0) goto L_0x000e
            goto L_0x024f
        L_0x000e:
            r3 = 1
            if (r2 != r3) goto L_0x0018
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r1 = r1.toUpperCase(r2)
            return r1
        L_0x0018:
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r1 = r1.toUpperCase(r2)
            char[] r1 = r1.toCharArray()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r4 = 40
            r2.<init>(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r5 = 10
            r4.<init>(r5)
            r5 = 0
            char r6 = r1[r5]
            r7 = 65
            r8 = 71
            r9 = 88
            r10 = 72
            r11 = 83
            r12 = 75
            if (r6 == r7) goto L_0x006f
            if (r6 == r8) goto L_0x0068
            if (r6 == r12) goto L_0x0068
            r7 = 80
            if (r6 == r7) goto L_0x0068
            r7 = 87
            if (r6 == r7) goto L_0x0056
            if (r6 == r9) goto L_0x0050
            goto L_0x0052
        L_0x0050:
            r1[r5] = r11
        L_0x0052:
            r2.append(r1)
            goto L_0x007a
        L_0x0056:
            char r6 = r1[r3]
            r13 = 82
            if (r6 != r13) goto L_0x005d
            goto L_0x0075
        L_0x005d:
            if (r6 != r10) goto L_0x0052
            int r6 = r1.length
            int r6 = r6 - r3
            r2.append(r1, r3, r6)
            r2.setCharAt(r5, r7)
            goto L_0x007a
        L_0x0068:
            char r6 = r1[r3]
            r7 = 78
            if (r6 != r7) goto L_0x0052
            goto L_0x0075
        L_0x006f:
            char r6 = r1[r3]
            r7 = 69
            if (r6 != r7) goto L_0x0052
        L_0x0075:
            int r6 = r1.length
            int r6 = r6 - r3
            r2.append(r1, r3, r6)
        L_0x007a:
            int r1 = r2.length()
        L_0x007e:
            int r6 = r4.length()
            int r7 = r16.a()
            if (r6 >= r7) goto L_0x024a
            if (r5 >= r1) goto L_0x024a
            char r6 = r2.charAt(r5)
            r7 = 67
            if (r6 == r7) goto L_0x009c
            boolean r13 = r0.g(r2, r5, r6)
            if (r13 == 0) goto L_0x009c
            int r5 = r5 + 1
            goto L_0x0237
        L_0x009c:
            r13 = 74
            r14 = 84
            r15 = 70
            java.lang.String r3 = "EIY"
            switch(r6) {
                case 65: goto L_0x0231;
                case 66: goto L_0x0222;
                case 67: goto L_0x01c9;
                case 68: goto L_0x01a4;
                case 69: goto L_0x0231;
                case 70: goto L_0x019f;
                case 71: goto L_0x014a;
                case 72: goto L_0x0123;
                case 73: goto L_0x0231;
                case 74: goto L_0x019f;
                case 75: goto L_0x0119;
                case 76: goto L_0x019f;
                case 77: goto L_0x019f;
                case 78: goto L_0x019f;
                case 79: goto L_0x0231;
                case 80: goto L_0x0112;
                case 81: goto L_0x010d;
                case 82: goto L_0x019f;
                case 83: goto L_0x00f0;
                case 84: goto L_0x00c6;
                case 85: goto L_0x0231;
                case 86: goto L_0x00c1;
                case 87: goto L_0x00b1;
                case 88: goto L_0x00a9;
                case 89: goto L_0x00b1;
                case 90: goto L_0x00ac;
                default: goto L_0x00a7;
            }
        L_0x00a7:
            goto L_0x0235
        L_0x00a9:
            r4.append(r12)
        L_0x00ac:
            r4.append(r11)
            goto L_0x0235
        L_0x00b1:
            boolean r3 = r0.b(r1, r5)
            if (r3 != 0) goto L_0x0235
            int r3 = r5 + 1
            boolean r3 = r0.h(r2, r3)
            if (r3 == 0) goto L_0x0235
            goto L_0x019f
        L_0x00c1:
            r4.append(r15)
            goto L_0x0235
        L_0x00c6:
            java.lang.String r3 = "TIA"
            boolean r3 = r0.j(r2, r5, r3)
            if (r3 != 0) goto L_0x0108
            java.lang.String r3 = "TIO"
            boolean r3 = r0.j(r2, r5, r3)
            if (r3 == 0) goto L_0x00d7
            goto L_0x0108
        L_0x00d7:
            java.lang.String r3 = "TCH"
            boolean r3 = r0.j(r2, r5, r3)
            if (r3 == 0) goto L_0x00e1
            goto L_0x0235
        L_0x00e1:
            java.lang.String r3 = "TH"
            boolean r3 = r0.j(r2, r5, r3)
            if (r3 == 0) goto L_0x01c4
            r3 = 48
            r4.append(r3)
            goto L_0x0235
        L_0x00f0:
            java.lang.String r3 = "SH"
            boolean r3 = r0.j(r2, r5, r3)
            if (r3 != 0) goto L_0x0108
            java.lang.String r3 = "SIO"
            boolean r3 = r0.j(r2, r5, r3)
            if (r3 != 0) goto L_0x0108
            java.lang.String r3 = "SIA"
            boolean r3 = r0.j(r2, r5, r3)
            if (r3 == 0) goto L_0x00ac
        L_0x0108:
            r4.append(r9)
            goto L_0x0235
        L_0x010d:
            r4.append(r12)
            goto L_0x0235
        L_0x0112:
            boolean r3 = r0.f(r2, r5, r10)
            if (r3 == 0) goto L_0x019f
            goto L_0x00c1
        L_0x0119:
            if (r5 <= 0) goto L_0x019f
            boolean r3 = r0.g(r2, r5, r7)
            if (r3 != 0) goto L_0x0235
            goto L_0x019f
        L_0x0123:
            boolean r3 = r0.b(r1, r5)
            if (r3 == 0) goto L_0x012b
            goto L_0x0235
        L_0x012b:
            if (r5 <= 0) goto L_0x013d
            int r3 = r5 + -1
            char r3 = r2.charAt(r3)
            java.lang.String r6 = "CSPTG"
            int r3 = r6.indexOf(r3)
            if (r3 < 0) goto L_0x013d
            goto L_0x0235
        L_0x013d:
            int r3 = r5 + 1
            boolean r3 = r0.h(r2, r3)
            if (r3 == 0) goto L_0x0235
            r4.append(r10)
            goto L_0x0235
        L_0x014a:
            int r6 = r5 + 1
            boolean r7 = r0.b(r1, r6)
            if (r7 == 0) goto L_0x015a
            boolean r7 = r0.f(r2, r5, r10)
            if (r7 == 0) goto L_0x015a
            goto L_0x0235
        L_0x015a:
            boolean r7 = r0.b(r1, r6)
            if (r7 != 0) goto L_0x0170
            boolean r7 = r0.f(r2, r5, r10)
            if (r7 == 0) goto L_0x0170
            int r7 = r5 + 2
            boolean r7 = r0.h(r2, r7)
            if (r7 != 0) goto L_0x0170
            goto L_0x0235
        L_0x0170:
            if (r5 <= 0) goto L_0x0184
            java.lang.String r7 = "GN"
            boolean r7 = r0.j(r2, r5, r7)
            if (r7 != 0) goto L_0x0235
            java.lang.String r7 = "GNED"
            boolean r7 = r0.j(r2, r5, r7)
            if (r7 == 0) goto L_0x0184
            goto L_0x0235
        L_0x0184:
            boolean r7 = r0.g(r2, r5, r8)
            boolean r14 = r0.b(r1, r5)
            if (r14 != 0) goto L_0x010d
            char r6 = r2.charAt(r6)
            int r3 = r3.indexOf(r6)
            if (r3 < 0) goto L_0x010d
            if (r7 != 0) goto L_0x010d
            r4.append(r13)
            goto L_0x0235
        L_0x019f:
            r4.append(r6)
            goto L_0x0235
        L_0x01a4:
            int r6 = r5 + 1
            boolean r6 = r0.b(r1, r6)
            if (r6 != 0) goto L_0x01c4
            boolean r6 = r0.f(r2, r5, r8)
            if (r6 == 0) goto L_0x01c4
            int r6 = r5 + 2
            char r7 = r2.charAt(r6)
            int r3 = r3.indexOf(r7)
            if (r3 < 0) goto L_0x01c4
            r4.append(r13)
            r5 = r6
            goto L_0x0235
        L_0x01c4:
            r4.append(r14)
            goto L_0x0235
        L_0x01c9:
            boolean r6 = r0.g(r2, r5, r11)
            if (r6 == 0) goto L_0x01e2
            boolean r6 = r0.b(r1, r5)
            if (r6 != 0) goto L_0x01e2
            int r6 = r5 + 1
            char r6 = r2.charAt(r6)
            int r6 = r3.indexOf(r6)
            if (r6 < 0) goto L_0x01e2
            goto L_0x0235
        L_0x01e2:
            java.lang.String r6 = "CIA"
            boolean r6 = r0.j(r2, r5, r6)
            if (r6 == 0) goto L_0x01ec
            goto L_0x0108
        L_0x01ec:
            boolean r6 = r0.b(r1, r5)
            if (r6 != 0) goto L_0x0200
            int r6 = r5 + 1
            char r6 = r2.charAt(r6)
            int r3 = r3.indexOf(r6)
            if (r3 < 0) goto L_0x0200
            goto L_0x00ac
        L_0x0200:
            boolean r3 = r0.g(r2, r5, r11)
            if (r3 == 0) goto L_0x020e
            boolean r3 = r0.f(r2, r5, r10)
            if (r3 == 0) goto L_0x020e
            goto L_0x010d
        L_0x020e:
            boolean r3 = r0.f(r2, r5, r10)
            if (r3 == 0) goto L_0x010d
            if (r5 != 0) goto L_0x0108
            r3 = 3
            if (r1 < r3) goto L_0x0108
            r3 = 2
            boolean r3 = r0.h(r2, r3)
            if (r3 == 0) goto L_0x0108
            goto L_0x010d
        L_0x0222:
            r3 = 77
            boolean r3 = r0.g(r2, r5, r3)
            if (r3 == 0) goto L_0x019f
            boolean r3 = r0.b(r1, r5)
            if (r3 == 0) goto L_0x019f
            goto L_0x0235
        L_0x0231:
            if (r5 != 0) goto L_0x0235
            goto L_0x019f
        L_0x0235:
            r3 = 1
            int r5 = r5 + r3
        L_0x0237:
            int r6 = r4.length()
            int r7 = r16.a()
            if (r6 <= r7) goto L_0x007e
            int r6 = r16.a()
            r4.setLength(r6)
            goto L_0x007e
        L_0x024a:
            java.lang.String r1 = r4.toString()
            return r1
        L_0x024f:
            java.lang.String r1 = ""
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.i.i(java.lang.String):java.lang.String");
    }

    public void k(int i10) {
        this.f94674a = i10;
    }
}
