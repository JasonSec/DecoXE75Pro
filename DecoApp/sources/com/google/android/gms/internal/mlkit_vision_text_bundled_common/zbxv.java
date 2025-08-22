package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbxv extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbxv zbb;
    private int zbd;
    private int zbe;
    private zbaah zbf;
    private zbzp zbg;
    private zbzr zbh;

    static {
        zbxv zbxv = new zbxv();
        zbb = zbxv;
        zbuk.zbD(zbxv.class, zbxv);
    }

    private zbxv() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0005ဉ\u0003", new Object[]{"zbd", "zbe", zbyx.zba, "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbxv();
        } else {
            if (i11 == 4) {
                return new zbxu((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
