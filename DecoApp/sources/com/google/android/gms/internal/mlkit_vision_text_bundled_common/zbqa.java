package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbqa extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbqa zbb;
    private int zbd;
    private int zbe = -1;
    private int zbf = -1;
    private zbup zbg = zbuk.zbv();
    private zbuq zbh = zbuk.zbw();
    private zbup zbi = zbuk.zbv();

    static {
        zbqa zbqa = new zbqa();
        zbb = zbqa;
        zbuk.zbD(zbqa.class, zbqa);
    }

    private zbqa() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0003\u0000\u0001င\u0000\u0002င\u0001\u0003\u0013\u0004\u0016\u0006\u0013", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        } else if (i11 == 3) {
            return new zbqa();
        } else {
            if (i11 == 4) {
                return new zbpz((zbpw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
