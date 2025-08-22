package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbzt extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbzt zbb;
    private int zbd;
    private String zbe = "";
    private long zbf;
    private long zbg;
    private long zbh;

    static {
        zbzt zbzt = new zbzt();
        zbb = zbzt;
        zbuk.zbD(zbzt.class, zbzt);
    }

    private zbzt() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbzt();
        } else {
            if (i11 == 4) {
                return new zbzs((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
