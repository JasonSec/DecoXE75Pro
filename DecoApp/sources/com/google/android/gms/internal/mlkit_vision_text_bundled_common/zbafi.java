package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbafi extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbafi zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private int zbh;
    private float zbi;
    private float zbj;
    private zbup zbk = zbuk.zbv();
    private zbuq zbl = zbuk.zbw();
    private zbuq zbm = zbuk.zbw();

    static {
        zbafi zbafi = new zbafi();
        zbb = zbafi;
        zbuk.zbD(zbafi.class, zbafi);
    }

    private zbafi() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0003\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007$\b'\t'", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", "zbm"});
        } else if (i11 == 3) {
            return new zbafi();
        } else {
            if (i11 == 4) {
                return new zbafh((zbafg) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
