package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbhm extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbhm zbb;
    private int zbd;
    private zbth zbe = zbth.zbb;
    private String zbf = "";
    private zbhp zbg;

    static {
        zbhm zbhm = new zbhm();
        zbb = zbhm;
        zbuk.zbD(zbhm.class, zbhm);
    }

    private zbhm() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဈ\u0001\u0002ည\u0000\u0004ဉ\u0002", new Object[]{"zbd", "zbf", "zbe", "zbg"});
        } else if (i11 == 3) {
            return new zbhm();
        } else {
            if (i11 == 4) {
                return new zbhl((zbhk) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
