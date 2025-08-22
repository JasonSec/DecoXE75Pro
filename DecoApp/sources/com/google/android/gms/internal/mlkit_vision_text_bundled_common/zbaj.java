package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaj extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaj zbb;
    private int zbd;
    private String zbe = "";
    private String zbf = "";
    private String zbg = "";
    private int zbh;

    static {
        zbaj zbaj = new zbaj();
        zbb = zbaj;
        zbuk.zbD(zbaj.class, zbaj);
    }

    private zbaj() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဌ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", zbai.zba});
        } else if (i11 == 3) {
            return new zbaj();
        } else {
            if (i11 == 4) {
                return new zbah((zbag) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
