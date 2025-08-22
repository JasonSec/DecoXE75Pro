package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbpt extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbpt zbb;
    private int zbd;
    private int zbe;
    private zbut zbf = zbuk.zby();
    private int zbg;
    private boolean zbh;
    private int zbi;
    private int zbj = 1;
    private boolean zbk;
    private zbxv zbl;

    static {
        zbpt zbpt = new zbpt();
        zbb = zbpt;
        zbuk.zbD(zbpt.class, zbpt);
    }

    private zbpt() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002\u001b\u0003င\u0001\u0004ဇ\u0002\u0005င\u0003\u0006င\u0004\u0007ဇ\u0005\bဉ\u0006", new Object[]{"zbd", "zbe", "zbf", zbpr.class, "zbg", "zbh", "zbi", "zbj", "zbk", "zbl"});
        } else if (i11 == 3) {
            return new zbpt();
        } else {
            if (i11 == 4) {
                return new zbps((zbpp) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
