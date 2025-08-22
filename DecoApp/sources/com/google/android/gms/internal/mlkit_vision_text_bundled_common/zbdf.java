package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbdf extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbdf zbb;
    private int zbd;
    private int zbe = -1;
    private float zbf = 1.0f;
    private int zbg;

    static {
        zbdf zbdf = new zbdf();
        zbb = zbdf;
        zbuk.zbD(zbdf.class, zbdf);
    }

    private zbdf() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003င\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbdf();
        } else {
            if (i11 == 4) {
                return new zbde((zbda) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
