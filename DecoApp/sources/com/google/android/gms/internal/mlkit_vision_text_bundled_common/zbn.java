package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbn extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbn zbb;
    private int zbd;
    private String zbe = "";
    private float zbf;
    private zbut zbg = zbuk.zby();
    private zbut zbh = zbuk.zby();

    static {
        zbn zbn = new zbn();
        zbb = zbn;
        zbuk.zbD(zbn.class, zbn);
    }

    private zbn() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0000\u0005\u0000\u0000\u0001\u0005\u0000\u0002\u0000\u0001\f\u0002Ȉ\u0003\u0001\u0004ȚȚ", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbn();
        } else {
            if (i11 == 4) {
                return new zbm((zbl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
