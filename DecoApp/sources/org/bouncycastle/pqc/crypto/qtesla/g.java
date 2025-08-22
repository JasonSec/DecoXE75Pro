package org.bouncycastle.pqc.crypto.qtesla;

public class g {

    /* renamed from: a  reason: collision with root package name */
    public static final int f101666a = 5;

    /* renamed from: b  reason: collision with root package name */
    public static final int f101667b = 6;

    private g() {
    }

    public static String a(int i10) {
        if (i10 == 5) {
            return "qTESLA-p-I";
        }
        if (i10 == 6) {
            return "qTESLA-p-III";
        }
        throw new IllegalArgumentException("unknown security category: " + i10);
    }

    static int b(int i10) {
        if (i10 == 5) {
            return 5224;
        }
        if (i10 == 6) {
            return 12392;
        }
        throw new IllegalArgumentException("unknown security category: " + i10);
    }

    static int c(int i10) {
        if (i10 == 5) {
            return 14880;
        }
        if (i10 == 6) {
            return 38432;
        }
        throw new IllegalArgumentException("unknown security category: " + i10);
    }

    static int d(int i10) {
        if (i10 == 5) {
            return 2592;
        }
        if (i10 == 6) {
            return 5664;
        }
        throw new IllegalArgumentException("unknown security category: " + i10);
    }

    static void e(int i10) {
        if (i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException("unknown security category: " + i10);
        }
    }
}
