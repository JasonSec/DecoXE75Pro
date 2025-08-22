package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbcv extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbcv zbb;
    private int zbd;
    private zbth zbe = zbth.zbb;
    private float zbf;
    private zbgx zbg;
    private long zbh;

    static {
        zbcv zbcv = new zbcv();
        zbb = zbcv;
        zbuk.zbD(zbcv.class, zbcv);
    }

    private zbcv() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ခ\u0001\u0003ဉ\u0002\u0004ဂ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbcv();
        } else {
            if (i11 == 4) {
                return new zbcu((zbcs) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
