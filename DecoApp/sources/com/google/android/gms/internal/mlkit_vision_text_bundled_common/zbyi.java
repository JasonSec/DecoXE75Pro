package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbyi extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbyi zbb;
    private int zbd;
    private String zbe = "";
    private int zbf = 1;
    private boolean zbg;
    private int zbh;

    static {
        zbyi zbyi = new zbyi();
        zbb = zbyi;
        zbuk.zbD(zbyi.class, zbyi);
    }

    private zbyi() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zbd", "zbe", "zbf", zbyh.zba, "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbyi();
        } else {
            if (i11 == 4) {
                return new zbyg((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
