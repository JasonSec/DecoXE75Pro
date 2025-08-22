package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbqi extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbqi zbb;
    private int zbd;
    private zbqg zbe;
    private double zbf;
    private boolean zbg;

    static {
        zbqi zbqi = new zbqi();
        zbb = zbqi;
        zbuk.zbD(zbqi.class, zbqi);
    }

    private zbqi() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002က\u0001\u0003ဇ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbqi();
        } else {
            if (i11 == 4) {
                return new zbqh((zbpw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
