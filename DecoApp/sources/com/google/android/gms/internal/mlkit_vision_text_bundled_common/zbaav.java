package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaav extends zbug implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaav zbd;
    private int zbe;
    private int zbf;
    private byte zbg = 2;

    static {
        zbaav zbaav = new zbaav();
        zbd = zbaav;
        zbuk.zbD(zbaav.class, zbaav);
    }

    private zbaav() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"zbe", "zbf", zbaau.zba});
        } else if (i11 == 3) {
            return new zbaav();
        } else {
            if (i11 == 4) {
                return new zbaat((zbaas) null);
            }
            if (i11 == 5) {
                return zbd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbg = b10;
            return null;
        }
    }
}
