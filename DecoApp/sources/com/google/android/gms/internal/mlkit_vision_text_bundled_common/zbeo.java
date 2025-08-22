package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbeo extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbeo zbb;
    private int zbd;
    private zbfv zbe;
    private zbno zbf;
    private zbbn zbg;
    private zbfm zbh;
    private zbeu zbi;
    private zber zbj;
    private zbfg zbk;
    private byte zbl = 2;

    static {
        zbeo zbeo = new zbeo();
        zbb = zbeo;
        zbuk.zbD(zbeo.class, zbeo);
    }

    private zbeo() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbl);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0001\u0001ဉ\u0000\u0002ဉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk"});
        } else if (i11 == 3) {
            return new zbeo();
        } else {
            if (i11 == 4) {
                return new zben((zbem) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbl = b10;
            return null;
        }
    }
}
