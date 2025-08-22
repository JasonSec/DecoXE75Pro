package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbafp extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbafp zbb;
    private int zbd;
    private float zbe = 10.0f;
    private float zbf = 10.0f;
    private float zbg = 5.0f;
    private float zbh = 5.0f;
    private float zbi = 10.0f;
    private float zbj = 10.0f;

    static {
        zbafp zbafp = new zbafp();
        zbb = zbafp;
        zbuk.zbD(zbafp.class, zbafp);
    }

    private zbafp() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj"});
        } else if (i11 == 3) {
            return new zbafp();
        } else {
            if (i11 == 4) {
                return new zbafo((zbafj) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
