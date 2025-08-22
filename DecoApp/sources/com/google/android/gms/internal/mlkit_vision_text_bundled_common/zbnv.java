package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbnv extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbnv zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private int zbf;
    private int zbg;

    static {
        zbnv zbnv = new zbnv();
        zbb = zbnv;
        zbuk.zbD(zbnv.class, zbnv);
    }

    private zbnv() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဌ\u0000\u0003ဌ\u0001", new Object[]{"zbd", "zbe", zbnt.class, "zbf", zbnu.zba, "zbg", zbnp.zba});
        } else if (i11 == 3) {
            return new zbnv();
        } else {
            if (i11 == 4) {
                return new zbnr((zbnq) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
