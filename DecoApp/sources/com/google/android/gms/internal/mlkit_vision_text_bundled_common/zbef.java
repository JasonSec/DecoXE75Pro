package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbef extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbef zbb;
    private int zbd;
    private int zbe = 3;
    private float zbf = 100000.0f;
    private float zbg;

    static {
        zbef zbef = new zbef();
        zbb = zbef;
        zbuk.zbD(zbef.class, zbef);
    }

    private zbef() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ခ\u0001\u0003ခ\u0002", new Object[]{"zbd", "zbe", zbed.zba, "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbef();
        } else {
            if (i11 == 4) {
                return new zbee((zbec) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
