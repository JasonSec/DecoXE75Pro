package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbjb extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbjb zbb;
    private int zbd;
    private String zbe = "";
    private String zbf = "";
    private zbhm zbg;
    private zbhm zbh;
    private boolean zbi;
    private boolean zbj;
    private boolean zbk;
    private int zbl = 1;
    private zbxv zbm;

    static {
        zbjb zbjb = new zbjb();
        zbb = zbjb;
        zbuk.zbD(zbjb.class, zbjb);
    }

    private zbjb() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\t\u0000\u0001\u0001\n\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0005\u0003ဇ\u0006\u0004ဉ\u0002\u0006ဇ\u0004\u0007င\u0007\bဉ\b\tဉ\u0003\nဈ\u0001", new Object[]{"zbd", "zbe", "zbj", "zbk", "zbg", "zbi", "zbl", "zbm", "zbh", "zbf"});
        } else if (i11 == 3) {
            return new zbjb();
        } else {
            if (i11 == 4) {
                return new zbja((zbiz) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
