package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbahl extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbahl zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private int zbh;
    private byte zbi = 2;

    static {
        zbahl zbahl = new zbahl();
        zbb = zbahl;
        zbuk.zbD(zbahl.class, zbahl);
    }

    private zbahl() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbi);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0004\u0001ᔄ\u0000\u0002ᔄ\u0001\u0003ᔄ\u0002\u0004ᔄ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbahl();
        } else {
            if (i11 == 4) {
                return new zbahk((zbahj) null);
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
