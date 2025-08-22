package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbcz extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbcz zbb;
    private int zbd;
    private zbame zbe;
    private zbhm zbf;
    private String zbg = "en";
    private int zbh = -1;
    private float zbi;
    private zbut zbj = zbuk.zby();
    private zbut zbk = zbuk.zby();
    private int zbl = -1;
    private zbxv zbm;

    static {
        zbcz zbcz = new zbcz();
        zbb = zbcz;
        zbuk.zbD(zbcz.class, zbcz);
    }

    private zbcz() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0000\u0001ဉ\u0001\u0002ဈ\u0002\u0003င\u0003\u0004ခ\u0004\u0005\u001a\u0006\u001a\u0007င\u0005\bဉ\u0006\tဉ\u0000", new Object[]{"zbd", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", "zbm", "zbe"});
        } else if (i11 == 3) {
            return new zbcz();
        } else {
            if (i11 == 4) {
                return new zbcy((zbcx) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
