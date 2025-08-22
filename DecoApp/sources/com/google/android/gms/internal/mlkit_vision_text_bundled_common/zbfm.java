package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbfm extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbfm zbb;
    private int zbd;
    private float zbe;
    private boolean zbf;
    private zbth zbg = zbth.zbb;

    static {
        zbfm zbfm = new zbfm();
        zbb = zbfm;
        zbuk.zbD(zbfm.class, zbfm);
    }

    private zbfm() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ခ\u0000\u0002ဇ\u0001\u0003ည\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbfm();
        } else {
            if (i11 == 4) {
                return new zbfl((zbfk) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
