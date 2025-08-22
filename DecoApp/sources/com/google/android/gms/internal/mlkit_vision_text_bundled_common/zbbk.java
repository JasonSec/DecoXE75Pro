package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbbk extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbbk zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private boolean zbh;
    private int zbi;
    private boolean zbj;
    private int zbk;

    static {
        zbbk zbbk = new zbbk();
        zbb = zbbk;
        zbuk.zbD(zbbk.class, zbbk);
    }

    private zbbk() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003\u0005င\u0004\u0006ဇ\u0005\u0007င\u0006", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk"});
        } else if (i11 == 3) {
            return new zbbk();
        } else {
            if (i11 == 4) {
                return new zbbj((zbbi) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
