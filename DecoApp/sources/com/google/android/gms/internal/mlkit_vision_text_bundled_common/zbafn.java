package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbafn extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbafn zbb;
    private zbup zbd = zbuk.zbv();
    private zbup zbe = zbuk.zbv();
    private zbup zbf = zbuk.zbv();
    private zbup zbg = zbuk.zbv();
    private zbup zbh = zbuk.zbv();
    private zbup zbi = zbuk.zbv();

    static {
        zbafn zbafn = new zbafn();
        zbb = zbafn;
        zbuk.zbD(zbafn.class, zbafn);
    }

    private zbafn() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0006\u0000\u0001\u0013\u0002\u0013\u0003\u0013\u0004\u0013\u0005\u0013\u0006\u0013", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        } else if (i11 == 3) {
            return new zbafn();
        } else {
            if (i11 == 4) {
                return new zbafm((zbafj) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
