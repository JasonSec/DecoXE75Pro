package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbrb extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbrb zbb;
    private int zbd;
    private int zbe = 1;
    private float zbf;
    private float zbg;
    private float zbh;
    private float zbi;
    private float zbj = 1.0f;
    private float zbk;
    private float zbl;
    private boolean zbm;

    static {
        zbrb zbrb = new zbrb();
        zbb = zbrb;
        zbuk.zbD(zbrb.class, zbrb);
    }

    private zbrb() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tဇ\b", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", "zbm"});
        } else if (i11 == 3) {
            return new zbrb();
        } else {
            if (i11 == 4) {
                return new zbra((zbpw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
