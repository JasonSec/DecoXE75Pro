package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbbz extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbbz zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private zbbw zbf;

    static {
        zbbz zbbz = new zbbz();
        zbb = zbbz;
        zbuk.zbD(zbbz.class, zbbz);
    }

    private zbbz() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zbd", "zbe", zbgs.class, "zbf"});
        } else if (i11 == 3) {
            return new zbbz();
        } else {
            if (i11 == 4) {
                return new zbby((zbbx) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
