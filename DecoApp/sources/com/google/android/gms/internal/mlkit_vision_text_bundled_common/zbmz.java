package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbmz extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbmz zbb;
    private int zbd;
    private String zbe = "";
    private zbut zbf = zbuk.zby();
    private zbut zbg = zbuk.zby();
    private zbmf zbh;
    private byte zbi = 2;

    static {
        zbmz zbmz = new zbmz();
        zbb = zbmz;
        zbuk.zbD(zbmz.class, zbmz);
    }

    private zbmz() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbi);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001Ϫ\u0004\u0000\u0002\u0001\u0001ဈ\u0000\u0002\u001a\u0003ᐉ\u0001Ϫ\u001a", new Object[]{"zbd", "zbe", "zbf", "zbh", "zbg"});
        } else if (i11 == 3) {
            return new zbmz();
        } else {
            if (i11 == 4) {
                return new zbmy((zbmx) null);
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
