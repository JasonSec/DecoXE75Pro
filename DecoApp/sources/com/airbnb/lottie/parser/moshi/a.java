package com.airbnb.lottie.parser.moshi;

final class a {

    /* renamed from: a  reason: collision with root package name */
    static final int f17149a = 1;

    /* renamed from: b  reason: collision with root package name */
    static final int f17150b = 2;

    /* renamed from: c  reason: collision with root package name */
    static final int f17151c = 3;

    /* renamed from: d  reason: collision with root package name */
    static final int f17152d = 4;

    /* renamed from: e  reason: collision with root package name */
    static final int f17153e = 5;

    /* renamed from: f  reason: collision with root package name */
    static final int f17154f = 6;

    /* renamed from: g  reason: collision with root package name */
    static final int f17155g = 7;

    /* renamed from: h  reason: collision with root package name */
    static final int f17156h = 8;

    private a() {
    }

    static String a(int i10, int[] iArr, String[] strArr, int[] iArr2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            if (i12 == 1 || i12 == 2) {
                sb2.append('[');
                sb2.append(iArr2[i11]);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append('.');
                String str = strArr[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }
}
