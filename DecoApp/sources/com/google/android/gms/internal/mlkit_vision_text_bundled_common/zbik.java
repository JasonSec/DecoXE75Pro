package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbik extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbik zbb;
    private int zbd;
    private String zbe = "";
    private zbii zbf;
    private zbhm zbg;
    private zbame zbh;
    private String zbi = "en";
    private int zbj = 1;
    private zbxv zbk;
    private int zbl = -1;
    private String zbm = "";

    static {
        zbik zbik = new zbik();
        zbb = zbik;
        zbuk.zbD(zbik.class, zbik);
    }

    private zbik() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဌ\u0005\u0004ဉ\u0006\u0005ဉ\u0002\u0006ဈ\u0004\u0007င\u0007\bဉ\u0003\tဈ\b", new Object[]{"zbd", "zbe", "zbf", "zbj", zbij.zba, "zbk", "zbg", "zbi", "zbl", "zbh", "zbm"});
        } else if (i11 == 3) {
            return new zbik();
        } else {
            if (i11 == 4) {
                return new zbig((zbif) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
