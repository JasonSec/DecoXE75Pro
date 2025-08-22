package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbex extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbex zbb;
    private int zbd;
    private boolean zbe;
    private float zbf = 0.2f;
    private zbut zbg = zbuk.zby();

    static {
        zbex zbex = new zbex();
        zbb = zbex;
        zbuk.zbD(zbex.class, zbex);
    }

    private zbex() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0001\u0000\u0001ဇ\u0000\u0002ခ\u0001\u0004\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", zbfa.class});
        } else if (i11 == 3) {
            return new zbex();
        } else {
            if (i11 == 4) {
                return new zbew((zbev) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
