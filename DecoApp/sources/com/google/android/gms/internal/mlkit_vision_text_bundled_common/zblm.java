package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zblm extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zblm zbb;
    private int zbd;
    private float zbe;
    private float zbf;
    private float zbg;
    private float zbh;
    private float zbi;

    static {
        zblm zblm = new zblm();
        zbb = zblm;
        zbuk.zbD(zblm.class, zblm);
    }

    private zblm() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        } else if (i11 == 3) {
            return new zblm();
        } else {
            if (i11 == 4) {
                return new zbll((zblk) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
