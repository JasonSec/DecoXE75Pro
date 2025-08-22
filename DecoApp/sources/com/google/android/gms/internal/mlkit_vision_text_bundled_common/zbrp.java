package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbrp extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbrp zbb;
    private int zbd;
    private zbpy zbe;
    private String zbf = "";
    private zbuq zbg = zbuk.zbw();
    private int zbh;
    private int zbi;
    private byte zbj = 2;

    static {
        zbrp zbrp = new zbrp();
        zbb = zbrp;
        zbuk.zbD(zbrp.class, zbrp);
    }

    private zbrp() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbj);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ᐉ\u0000\u0002ဈ\u0001\u0003\u0016\u0004င\u0002\u0005ဌ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", zbabu.zba()});
        } else if (i11 == 3) {
            return new zbrp();
        } else {
            if (i11 == 4) {
                return new zbro((zbpw) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbj = b10;
            return null;
        }
    }
}
