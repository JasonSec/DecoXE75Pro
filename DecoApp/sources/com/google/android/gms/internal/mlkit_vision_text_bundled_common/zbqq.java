package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbqq extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbqq zbb;
    private int zbd;
    private float zbe = 1.5f;
    private float zbf = 3.0f;
    private float zbg = 3.0f;
    private float zbh = 2.0f;
    private float zbi = 0.5f;
    private float zbj = 1.5f;
    private float zbk = 1.7f;
    private float zbl = 2.0f;
    private boolean zbm;

    static {
        zbqq zbqq = new zbqq();
        zbb = zbqq;
        zbuk.zbD(zbqq.class, zbqq);
    }

    private zbqq() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tဇ\b", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", "zbm"});
        } else if (i11 == 3) {
            return new zbqq();
        } else {
            if (i11 == 4) {
                return new zbqp((zbpw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
