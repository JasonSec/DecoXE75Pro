package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbbq extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbbq zbb;
    private int zbd;
    private double zbe = 1.0d;
    private int zbf;
    private float zbg = 0.3f;
    private zban zbh;

    static {
        zbbq zbbq = new zbbq();
        zbb = zbbq;
        zbuk.zbD(zbbq.class, zbbq);
    }

    private zbbq() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001က\u0000\u0002င\u0001\u0003ခ\u0002\u0004ဉ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbbq();
        } else {
            if (i11 == 4) {
                return new zbbp((zbbo) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
