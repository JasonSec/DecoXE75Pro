package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbhw extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbhw zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private String zbh = "";
    private String zbi = "";

    static {
        zbhw zbhw = new zbhw();
        zbb = zbhw;
        zbuk.zbD(zbhw.class, zbhw);
    }

    private zbhw() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        } else if (i11 == 3) {
            return new zbhw();
        } else {
            if (i11 == 4) {
                return new zbhv((zbht) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
