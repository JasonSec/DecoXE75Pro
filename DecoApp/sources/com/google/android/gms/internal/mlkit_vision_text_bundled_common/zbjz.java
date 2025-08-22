package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbjz extends zbuk implements zbvy {
    private static final zbur zbb = new zbjv();
    /* access modifiers changed from: private */
    public static final zbjz zbd;
    private int zbe;
    private int zbf = 1;
    private int zbg;
    private int zbh = 4;
    private int zbi = 240;
    private zbuq zbj = zbuk.zbw();

    static {
        zbjz zbjz = new zbjz();
        zbd = zbjz;
        zbuk.zbD(zbjz.class, zbjz);
    }

    private zbjz() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\u0005\u0000\u0001\u0003\n\u0005\u0000\u0001\u0000\u0003ဌ\u0000\u0007င\u0001\bင\u0002\tင\u0003\n,", new Object[]{"zbe", "zbf", zbjy.zba, "zbg", "zbh", "zbi", "zbj", zbjx.zba});
        } else if (i11 == 3) {
            return new zbjz();
        } else {
            if (i11 == 4) {
                return new zbjw((zbju) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbd;
        }
    }
}
