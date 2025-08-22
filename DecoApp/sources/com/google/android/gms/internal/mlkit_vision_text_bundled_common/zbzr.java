package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbzr extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbzr zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private zbzt zbf;
    private zbyb zbg;

    static {
        zbzr zbzr = new zbzr();
        zbb = zbzr;
        zbuk.zbD(zbzr.class, zbzr);
    }

    private zbzr() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zbd", "zbe", zbaah.class, "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbzr();
        } else {
            if (i11 == 4) {
                return new zbzq((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
