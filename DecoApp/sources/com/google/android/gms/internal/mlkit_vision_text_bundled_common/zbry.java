package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbry extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbry zbb;
    private int zbd;
    private String zbe = "";
    private double zbf = 1.0d;
    private zbut zbg = zbuk.zby();

    static {
        zbry zbry = new zbry();
        zbb = zbry;
        zbuk.zbD(zbry.class, zbry);
    }

    private zbry() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u000f\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002က\u0001\u000f\u001a", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbry();
        } else {
            if (i11 == 4) {
                return new zbrx((zbrw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
