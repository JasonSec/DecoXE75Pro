package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbpr extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbpr zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private String zbh = "";

    static {
        zbpr zbpr = new zbpr();
        zbb = zbpr;
        zbuk.zbD(zbpr.class, zbpr);
    }

    private zbpr() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဏ\u0002\u0004ဈ\u0003", new Object[]{"zbd", "zbe", zbpv.zba, "zbf", zbpu.zba, "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbpr();
        } else {
            if (i11 == 4) {
                return new zbpq((zbpp) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
