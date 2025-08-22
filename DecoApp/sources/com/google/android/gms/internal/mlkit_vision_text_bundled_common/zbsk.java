package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbsk extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbsk zbb;
    private int zbd;
    private String zbe = "";
    private float zbf;
    private int zbg = 1;

    static {
        zbsk zbsk = new zbsk();
        zbb = zbsk;
        zbuk.zbD(zbsk.class, zbsk);
    }

    private zbsk() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ခ\u0001\u0003င\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbsk();
        } else {
            if (i11 == 4) {
                return new zbsj((zbsi) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
