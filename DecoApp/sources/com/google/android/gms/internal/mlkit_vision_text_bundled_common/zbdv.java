package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbdv extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbdv zbb;
    private int zbd;
    private String zbe = "";
    private int zbf;

    static {
        zbdv zbdv = new zbdv();
        zbb = zbdv;
        zbuk.zbD(zbdv.class, zbdv);
    }

    private zbdv() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဌ\u0001", new Object[]{"zbd", "zbe", "zbf", zbdu.zba});
        } else if (i11 == 3) {
            return new zbdv();
        } else {
            if (i11 == 4) {
                return new zbdt((zbds) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
