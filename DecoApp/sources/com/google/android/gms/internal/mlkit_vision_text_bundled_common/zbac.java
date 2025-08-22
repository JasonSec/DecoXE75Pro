package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbac extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbac zbb;
    private int zbd;
    private String zbe = "";
    private int zbf;
    private String zbg = "";
    private float zbh;
    private boolean zbi;
    private boolean zbj;

    static {
        zbac zbac = new zbac();
        zbb = zbac;
        zbuk.zbD(zbac.class, zbac);
    }

    private zbac() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ခ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj"});
        } else if (i11 == 3) {
            return new zbac();
        } else {
            if (i11 == 4) {
                return new zbab((zbaa) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
