package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbhs extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbhs zbb;
    private int zbd;
    private int zbe = 0;
    private Object zbf;
    private boolean zbg;
    private zbut zbh = zbuk.zby();
    private long zbi;
    private zbup zbj = zbuk.zbv();
    private float zbk = 0.15f;
    private float zbl;
    private float zbm;
    private float zbn;
    private byte zbo = 2;

    static {
        zbhs zbhs = new zbhs();
        zbb = zbhs;
        zbuk.zbD(zbhs.class, zbhs);
    }

    private zbhs() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbo);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\t\u0001\u0001\u0002\f\t\u0000\u0002\u0001\u0002м\u0000\u0003ဇ\u0000\u0004\u001b\u0005\u0013\u0006ခ\u0002\u0007ခ\u0003\bခ\u0004\u000bခ\u0005\fဂ\u0001", new Object[]{"zbf", "zbe", "zbd", zbin.class, "zbg", "zbh", zbhj.class, "zbj", "zbk", "zbl", "zbm", "zbn", "zbi"});
        } else if (i11 == 3) {
            return new zbhs();
        } else {
            if (i11 == 4) {
                return new zbhr((zbhq) null);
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
