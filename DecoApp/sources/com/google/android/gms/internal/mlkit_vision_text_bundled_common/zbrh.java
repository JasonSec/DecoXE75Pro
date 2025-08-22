package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbrh extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbrh zbb;
    private int zbd;
    private int zbe;
    private zbuq zbf = zbuk.zbw();
    private zbpy zbg;
    private zbpy zbh;
    private String zbi = "";
    private float zbj;
    private zbut zbk = zbuk.zby();
    private zbpy zbl;
    private zbpy zbm;
    private zbqo zbn;
    private boolean zbo = true;
    private zbrl zbp;
    private byte zbq = 2;

    static {
        zbrh zbrh = new zbrh();
        zbb = zbrh;
        zbuk.zbD(zbrh.class, zbrh);
    }

    private zbrh() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbq);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0002\b\u0001ᔄ\u0000\u0002ᔉ\u0001\u0003ᐉ\u0002\u0004ဈ\u0003\u0005ခ\u0004\u0006ᐉ\u0005\u0007ᐉ\u0006\bᐉ\u0007\tဇ\b\nᐉ\t\u000bЛ\f\u0016", new Object[]{"zbd", "zbe", "zbg", "zbh", "zbi", "zbj", "zbl", "zbm", "zbn", "zbo", "zbp", "zbk", zbqc.class, "zbf"});
        } else if (i11 == 3) {
            return new zbrh();
        } else {
            if (i11 == 4) {
                return new zbrg((zbpw) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbq = b10;
            return null;
        }
    }
}
