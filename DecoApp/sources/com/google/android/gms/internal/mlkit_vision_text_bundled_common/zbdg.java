package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbdg extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbdg zbb;
    private int zbd;
    private zbdd zbe;
    private zbdf zbf;
    private zbhm zbg;
    private zbhm zbh;

    static {
        zbdg zbdg = new zbdg();
        zbb = zbdg;
        zbuk.zbD(zbdg.class, zbdg);
    }

    private zbdg() {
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
            return new zbdg();
        } else {
            if (i11 == 4) {
                return new zbdb((zbda) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
