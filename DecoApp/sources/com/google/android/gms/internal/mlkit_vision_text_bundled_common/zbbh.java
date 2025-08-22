package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbbh extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbbh zbb;
    private int zbd;
    private boolean zbe = true;
    private boolean zbf = true;
    private zbaix zbg;
    private zbjt zbh;
    private float zbi = 0.7f;
    private float zbj = 0.8f;
    private boolean zbk;

    static {
        zbbh zbbh = new zbbh();
        zbb = zbbh;
        zbuk.zbD(zbbh.class, zbbh);
    }

    private zbbh() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဉ\u0002\u0003ဉ\u0003\u0004ဇ\u0001\u0005ခ\u0004\u0006ခ\u0005\u0007ဇ\u0006", new Object[]{"zbd", "zbe", "zbg", "zbh", "zbf", "zbi", "zbj", "zbk"});
        } else if (i11 == 3) {
            return new zbbh();
        } else {
            if (i11 == 4) {
                return new zbbg((zbbf) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
