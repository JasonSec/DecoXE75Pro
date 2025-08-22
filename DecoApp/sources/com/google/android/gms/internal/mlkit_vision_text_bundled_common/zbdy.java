package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbdy extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbdy zbb;
    private int zbd;
    private zbdj zbe;
    private zbdr zbf;
    private zbdn zbg;
    private zbdv zbh;

    static {
        zbdy zbdy = new zbdy();
        zbb = zbdy;
        zbuk.zbD(zbdy.class, zbdy);
    }

    private zbdy() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbdy();
        } else {
            if (i11 == 4) {
                return new zbdx((zbdw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
