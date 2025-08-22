package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbagy extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbagy zbb;
    private int zbd;
    private int zbe;
    private zbut zbf = zbuk.zby();
    private int zbg;
    private boolean zbh;
    private byte zbi = 2;

    static {
        zbagy zbagy = new zbagy();
        zbb = zbagy;
        zbuk.zbD(zbagy.class, zbagy);
    }

    private zbagy() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbi);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0003\u0006\u0004\u0000\u0001\u0002\u0003ᔄ\u0000\u0004Л\u0005င\u0001\u0006ဇ\u0002", new Object[]{"zbd", "zbe", "zbf", zbahc.class, "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbagy();
        } else {
            if (i11 == 4) {
                return new zbagx((zbagv) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbi = b10;
            return null;
        }
    }
}
