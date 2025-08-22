package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaix extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaix zbb;
    private int zbd;
    private float zbe = 0.05f;
    private float zbf = 0.5f;
    private boolean zbg;
    private int zbh = 10;
    private int zbi = 200;
    private float zbj = 0.8f;
    private int zbk = 4;
    private int zbl = 10;
    private float zbm = 0.2f;
    private float zbn = 0.1f;
    private boolean zbo;

    static {
        zbaix zbaix = new zbaix();
        zbb = zbaix;
        zbuk.zbD(zbaix.class, zbaix);
    }

    private zbaix() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003င\u0003\u0004င\u0004\u0005င\u0006\u0006င\u0007\u0007ခ\b\bခ\t\tဇ\n\nခ\u0005\u000bဇ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbh", "zbi", "zbk", "zbl", "zbm", "zbn", "zbo", "zbj", "zbg"});
        } else if (i11 == 3) {
            return new zbaix();
        } else {
            if (i11 == 4) {
                return new zbaiw((zbaiv) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
