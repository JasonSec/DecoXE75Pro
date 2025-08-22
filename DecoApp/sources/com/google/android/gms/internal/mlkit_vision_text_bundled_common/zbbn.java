package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbbn extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbbn zbb;
    private int zbd;
    private String zbe = "";
    private String zbf = "";
    private zbut zbg = zbuk.zby();
    private float zbh;
    private byte zbi = 2;

    static {
        zbbn zbbn = new zbbn();
        zbb = zbbn;
        zbuk.zbD(zbbn.class, zbbn);
    }

    private zbbn() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbi);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003Л\u0004ခ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg", zbrh.class, "zbh"});
        } else if (i11 == 3) {
            return new zbbn();
        } else {
            if (i11 == 4) {
                return new zbbm((zbbl) null);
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
