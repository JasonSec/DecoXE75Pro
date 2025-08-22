package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbajd extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbajd zbb;
    private int zbd;
    private int zbe;
    private int zbf = 100;
    private int zbg = -100;
    private boolean zbh;
    private float zbi = 40.0f;

    static {
        zbajd zbajd = new zbajd();
        zbb = zbajd;
        zbuk.zbD(zbajd.class, zbajd);
    }

    private zbajd() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003\u0005ခ\u0004", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        } else if (i11 == 3) {
            return new zbajd();
        } else {
            if (i11 == 4) {
                return new zbajc((zbajb) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
