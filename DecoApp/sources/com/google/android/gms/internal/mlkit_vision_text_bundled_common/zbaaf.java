package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaaf extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaaf zbb;
    private int zbd;
    private String zbe = "";
    private int zbf;
    private String zbg = "";
    private boolean zbh;
    private String zbi = "";
    private zbut zbj = zbuk.zby();
    private zbut zbk = zbuk.zby();
    private zbut zbl = zbuk.zby();
    private int zbm;

    static {
        zbaaf zbaaf = new zbaaf();
        zbb = zbaaf;
        zbuk.zbD(zbaaf.class, zbaaf);
    }

    private zbaaf() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\t\u0000\u0001\u0001\n\t\u0000\u0003\u0000\u0001ဈ\u0000\u0002င\u0001\u0003\u001a\u0004\u001b\u0006ဈ\u0002\u0007ဇ\u0003\bဈ\u0004\t\u001a\nင\u0005", new Object[]{"zbd", "zbe", "zbf", "zbj", "zbk", zbzz.class, "zbg", "zbh", "zbi", "zbl", "zbm"});
        } else if (i11 == 3) {
            return new zbaaf();
        } else {
            if (i11 == 4) {
                return new zbaae((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
