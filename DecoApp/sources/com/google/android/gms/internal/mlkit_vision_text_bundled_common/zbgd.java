package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbgd extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbgd zbb;
    private int zbd;
    private int zbe;
    private int zbf;

    static {
        zbgd zbgd = new zbgd();
        zbb = zbgd;
        zbuk.zbD(zbgd.class, zbgd);
    }

    private zbgd() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbgd();
        } else {
            if (i11 == 4) {
                return new zbgc((zbfz) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
