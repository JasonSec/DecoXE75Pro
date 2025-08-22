package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbacj extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbacj zbb;
    private int zbd;
    private zbup zbe = zbuk.zbv();
    private zbup zbf = zbuk.zbv();
    private int zbg;
    private int zbh;
    private int zbi;
    private int zbj;

    static {
        zbacj zbacj = new zbacj();
        zbb = zbacj;
        zbuk.zbD(zbacj.class, zbacj);
    }

    private zbacj() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj"});
        } else if (i11 == 3) {
            return new zbacj();
        } else {
            if (i11 == 4) {
                return new zbaci((zbach) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
