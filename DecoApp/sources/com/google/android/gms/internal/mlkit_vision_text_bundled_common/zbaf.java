package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaf extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaf zbb;
    private int zbd;
    private zbaw zbe;
    private zbsk zbf;
    private String zbg = "";

    static {
        zbaf zbaf = new zbaf();
        zbb = zbaf;
        zbuk.zbD(zbaf.class, zbaf);
    }

    private zbaf() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဈ\u0002\u0003ဉ\u0001", new Object[]{"zbd", "zbe", "zbg", "zbf"});
        } else if (i11 == 3) {
            return new zbaf();
        } else {
            if (i11 == 4) {
                return new zbae((zbad) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
