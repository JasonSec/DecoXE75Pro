package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbzi extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbzi zbb;
    private int zbd;
    private int zbe = -1;
    private boolean zbf;
    private int zbg;
    private zbth zbh = zbth.zbb;
    private String zbi = "";
    private boolean zbj;
    private boolean zbk = true;
    private boolean zbl = true;
    private int zbm;
    private int zbn;

    static {
        zbzi zbzi = new zbzi();
        zbb = zbzi;
        zbuk.zbD(zbzi.class, zbzi);
    }

    private zbzi() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zbuo zbuo = zbzh.zba;
            return zbuk.zbA(zbb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\tဌ\b\nဌ\t", new Object[]{"zbd", "zbe", "zbf", "zbg", zbzg.zba, "zbh", "zbi", "zbj", "zbk", "zbl", "zbm", zbuo, "zbn", zbuo});
        } else if (i11 == 3) {
            return new zbzi();
        } else {
            if (i11 == 4) {
                return new zbzf((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
