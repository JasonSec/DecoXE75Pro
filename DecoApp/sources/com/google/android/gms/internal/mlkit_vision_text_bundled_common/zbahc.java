package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbahc extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbahc zbb;
    private int zbd;
    private float zbe;
    private float zbf;
    private float zbg;
    private float zbh;
    private zbahf zbi;
    private float zbj;
    private zbago zbk;
    private float zbl;
    private zbth zbm;
    private zbth zbn;
    private byte zbo = 2;

    static {
        zbahc zbahc = new zbahc();
        zbb = zbahc;
        zbuk.zbD(zbahc.class, zbahc);
    }

    private zbahc() {
        zbth zbth = zbth.zbb;
        this.zbm = zbth;
        this.zbn = zbth;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbo);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0004\u0001ᔁ\u0000\u0002ᔁ\u0001\u0003ᔁ\u0002\u0004ခ\u0003\u0005ခ\u0007\u0006ည\b\u0007ခ\u0005\bဉ\u0006\tᐉ\u0004\nည\t", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbl", "zbm", "zbj", "zbk", "zbi", "zbn"});
        } else if (i11 == 3) {
            return new zbahc();
        } else {
            if (i11 == 4) {
                return new zbahb((zbaha) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbo = b10;
            return null;
        }
    }
}
