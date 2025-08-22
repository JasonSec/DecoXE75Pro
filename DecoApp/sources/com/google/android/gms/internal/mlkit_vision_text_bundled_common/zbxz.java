package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbxz extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbxz zbb;
    private int zbd;
    private zbzp zbe;
    private zbut zbf = zbuk.zby();
    private zbut zbg = zbuk.zby();

    static {
        zbxz zbxz = new zbxz();
        zbb = zbxz;
        zbuk.zbD(zbxz.class, zbxz);
    }

    private zbxz() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003\u001b", new Object[]{"zbd", "zbe", "zbf", zbaaf.class, "zbg", zbxv.class});
        } else if (i11 == 3) {
            return new zbxz();
        } else {
            if (i11 == 4) {
                return new zbxy((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
