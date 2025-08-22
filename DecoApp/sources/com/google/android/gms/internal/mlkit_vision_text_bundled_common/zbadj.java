package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbadj extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbadj zbb;
    private int zbd;
    private float zbe;
    private float zbf;
    private float zbg;
    private float zbh;

    static {
        zbadj zbadj = new zbadj();
        zbb = zbadj;
        zbuk.zbD(zbadj.class, zbadj);
    }

    private zbadj() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbadj();
        } else {
            if (i11 == 4) {
                return new zbadi((zbade) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
