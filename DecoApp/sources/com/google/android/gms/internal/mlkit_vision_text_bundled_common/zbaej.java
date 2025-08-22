package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaej extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaej zbb;
    private int zbd;
    private String zbe = "";
    private zbup zbf = zbuk.zbv();
    private zbup zbg = zbuk.zbv();
    private zbut zbh = zbuk.zby();

    static {
        zbaej zbaej = new zbaej();
        zbb = zbaej;
        zbuk.zbD(zbaej.class, zbaej);
    }

    private zbaej() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001ဈ\u0000\u0002$\u0003$\u0004\u001a", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbaej();
        } else {
            if (i11 == 4) {
                return new zbaei((zbaec) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
