package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbfp extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbfp zbb;
    private int zbd;
    private boolean zbe;
    private float zbf = 0.8f;
    private int zbg;
    private int zbh;

    static {
        zbfp zbfp = new zbfp();
        zbb = zbfp;
        zbuk.zbD(zbfp.class, zbfp);
    }

    private zbfp() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002ခ\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbfp();
        } else {
            if (i11 == 4) {
                return new zbfo((zbfn) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
