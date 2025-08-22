package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbii extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbii zbb;
    private int zbd;
    private zbhm zbe;
    private zbhm zbf;

    static {
        zbii zbii = new zbii();
        zbb = zbii;
        zbuk.zbD(zbii.class, zbii);
    }

    private zbii() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbii();
        } else {
            if (i11 == 4) {
                return new zbih((zbif) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
