package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbno extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbno zbb;
    private int zbd;
    private zbnv zbe;
    private float zbf;
    private int zbg;
    private boolean zbh;

    static {
        zbno zbno = new zbno();
        zbb = zbno;
        zbuk.zbD(zbno.class, zbno);
    }

    private zbno() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ခ\u0001\u0003ဌ\u0002\u0004ဇ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", zbnn.zba, "zbh"});
        } else if (i11 == 3) {
            return new zbno();
        } else {
            if (i11 == 4) {
                return new zbnm((zbnl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
