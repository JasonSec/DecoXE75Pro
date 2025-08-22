package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbfy extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbfy zbb;
    private int zbd;
    private float zbe = 0.7f;
    private int zbf = 2;
    private float zbg = 0.2f;

    static {
        zbfy zbfy = new zbfy();
        zbb = zbfy;
        zbuk.zbD(zbfy.class, zbfy);
    }

    private zbfy() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ခ\u0000\u0002င\u0001\u0003ခ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbfy();
        } else {
            if (i11 == 4) {
                return new zbfx((zbfw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
