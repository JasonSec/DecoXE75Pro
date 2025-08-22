package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbsh extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbsh zbb;
    private int zbd;
    private float zbe;
    private float zbf;
    private float zbg;
    private String zbh = "";
    private int zbi = -1;
    private float zbj = -1.0f;
    private float zbk = -1.0f;
    private boolean zbl;
    private float zbm;
    private float zbn;
    private byte zbo = 2;

    static {
        zbsh zbsh = new zbsh();
        zbb = zbsh;
        zbuk.zbD(zbsh.class, zbsh);
    }

    private zbsh() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbo);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\n\u0000\u0001\u0001\u000b\n\u0000\u0000\u0001\u0001ᔁ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ဈ\u0003\u0005င\u0004\u0007ခ\u0005\bခ\u0006\tဇ\u0007\nခ\b\u000bခ\t", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", "zbm", "zbn"});
        } else if (i11 == 3) {
            return new zbsh();
        } else {
            if (i11 == 4) {
                return new zbsg((zbsf) null);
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
