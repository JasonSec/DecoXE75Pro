package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbgj extends zbuk implements zbvy {
    private static final zbur zbb = new zbgg();
    /* access modifiers changed from: private */
    public static final zbgj zbd;
    private int zbe;
    private zbuq zbf = zbuk.zbw();
    private float zbg;
    private boolean zbh;
    private int zbi = 1;
    private zbxv zbj;
    private boolean zbk;
    private boolean zbl;

    static {
        zbgj zbgj = new zbgj();
        zbd = zbgj;
        zbuk.zbD(zbgj.class, zbgj);
    }

    private zbgj() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\u0007\u0000\u0001\u0001\b\u0007\u0000\u0001\u0000\u0001\u001e\u0002ခ\u0000\u0003ဇ\u0001\u0004ဌ\u0002\u0005ဉ\u0003\u0007ဇ\u0004\bဇ\u0005", new Object[]{"zbe", "zbf", zbgf.zba, "zbg", "zbh", "zbi", zbgi.zba, "zbj", "zbk", "zbl"});
        } else if (i11 == 3) {
            return new zbgj();
        } else {
            if (i11 == 4) {
                return new zbgh((zbgg) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbd;
        }
    }
}
