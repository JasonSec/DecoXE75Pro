package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbzl extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbzl zbb;
    private int zbd;
    private int zbe;
    private int zbf = 100;
    private int zbg;

    static {
        zbzl zbzl = new zbzl();
        zbb = zbzl;
        zbuk.zbD(zbzl.class, zbzl);
    }

    private zbzl() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zbd", "zbe", zbzj.zba, "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbzl();
        } else {
            if (i11 == 4) {
                return new zbzk((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
