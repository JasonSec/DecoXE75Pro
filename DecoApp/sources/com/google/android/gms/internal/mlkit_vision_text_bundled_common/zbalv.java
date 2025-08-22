package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbalv extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbalv zbb;
    private zbalm zbd;
    private double zbe;
    private double zbf;

    static {
        zbalv zbalv = new zbalv();
        zbb = zbalv;
        zbuk.zbD(zbalv.class, zbalv);
    }

    private zbalv() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u0000\u0003\u0000", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbalv();
        } else {
            if (i11 == 4) {
                return new zbalu((zbalt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
