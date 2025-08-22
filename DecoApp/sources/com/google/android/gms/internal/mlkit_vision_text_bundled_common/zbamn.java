package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbamn extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbamn zbb;
    private int zbd;
    private boolean zbe;
    private boolean zbf;

    static {
        zbamn zbamn = new zbamn();
        zbb = zbamn;
        zbuk.zbD(zbamn.class, zbamn);
    }

    private zbamn() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbamn();
        } else {
            if (i11 == 4) {
                return new zbamm((zbaml) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
