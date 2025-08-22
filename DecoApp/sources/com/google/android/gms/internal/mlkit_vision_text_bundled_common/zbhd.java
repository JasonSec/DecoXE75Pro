package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbhd extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbhd zbb;
    private int zbd;
    private String zbe = "";
    private float zbf;

    static {
        zbhd zbhd = new zbhd();
        zbb = zbhd;
        zbuk.zbD(zbhd.class, zbhd);
    }

    private zbhd() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbhd();
        } else {
            if (i11 == 4) {
                return new zbhc((zbhb) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
