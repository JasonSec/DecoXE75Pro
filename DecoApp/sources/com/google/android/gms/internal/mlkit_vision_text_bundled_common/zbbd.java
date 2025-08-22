package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbbd extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbbd zbb;
    private int zbd;
    private String zbe = "";
    private String zbf = "";
    private String zbg = "";

    static {
        zbbd zbbd = new zbbd();
        zbb = zbbd;
        zbuk.zbD(zbbd.class, zbbd);
    }

    private zbbd() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbbd();
        } else {
            if (i11 == 4) {
                return new zbbc((zbba) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
