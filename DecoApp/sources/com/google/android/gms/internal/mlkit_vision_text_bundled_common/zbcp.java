package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbcp extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbcp zbb;
    private int zbd;
    private String zbe = "";
    private String zbf = "";
    private int zbg = 1;

    static {
        zbcp zbcp = new zbcp();
        zbb = zbcp;
        zbuk.zbD(zbcp.class, zbcp);
    }

    private zbcp() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဌ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg", zbco.zba});
        } else if (i11 == 3) {
            return new zbcp();
        } else {
            if (i11 == 4) {
                return new zbcn((zbcm) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
