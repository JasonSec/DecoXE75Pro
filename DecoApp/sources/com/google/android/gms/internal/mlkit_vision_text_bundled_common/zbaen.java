package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaen extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaen zbb;
    private int zbd;
    private int zbe = 0;
    private Object zbf;
    private String zbg = "";

    static {
        zbaen zbaen = new zbaen();
        zbb = zbaen;
        zbuk.zbD(zbaen.class, zbaen);
    }

    private zbaen() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"zbf", "zbe", "zbd", "zbg", zbaee.class, zbaeg.class, zbaet.class, zbaek.class});
        } else if (i11 == 3) {
            return new zbaen();
        } else {
            if (i11 == 4) {
                return new zbaem((zbaec) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
