package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbrr extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbrr zbb;
    private int zbd;
    private zbth zbe = zbth.zbb;
    private int zbf;
    private int zbg;
    private String zbh = "";
    private zbut zbi = zbuk.zby();
    private zbrt zbj;
    private zbut zbk = zbuk.zby();
    private zbqz zbl;
    private zbqw zbm;
    private zbut zbn = zbuk.zby();
    private byte zbo = 2;

    static {
        zbrr zbrr = new zbrr();
        zbb = zbrr;
        zbuk.zbD(zbrr.class, zbrr);
    }

    private zbrr() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbo);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0003\u0004\u0001ᔊ\u0000\u0002ဈ\u0003\u0003Л\u0004ဉ\u0004\u0005Л\u0006ဉ\u0005\u0007ဉ\u0006\bЛ\tင\u0001\nင\u0002", new Object[]{"zbd", "zbe", "zbh", "zbi", zbqs.class, "zbj", "zbk", zbrp.class, "zbl", "zbm", "zbn", zbrn.class, "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbrr();
        } else {
            if (i11 == 4) {
                return new zbrq((zbpw) null);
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
