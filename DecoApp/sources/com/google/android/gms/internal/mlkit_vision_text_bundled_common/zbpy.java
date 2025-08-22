package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbpy extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbpy zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private int zbh;
    private float zbi;
    private zbqi zbj;
    private byte zbk = 2;

    static {
        zbpy zbpy = new zbpy();
        zbb = zbpy;
        zbuk.zbD(zbpy.class, zbpy);
    }

    private zbpy() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbk);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0004\u0001ᔄ\u0000\u0002ᔄ\u0001\u0003ᔄ\u0002\u0004ᔄ\u0003\u0005ခ\u0004\u0006ဉ\u0005", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj"});
        } else if (i11 == 3) {
            return new zbpy();
        } else {
            if (i11 == 4) {
                return new zbpx((zbpw) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbk = b10;
            return null;
        }
    }
}
