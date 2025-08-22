package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbqw extends zbuk implements zbvy {
    private static final zbur zbb = new zbqu();
    /* access modifiers changed from: private */
    public static final zbqw zbd;
    private int zbe;
    private int zbf;
    private String zbg = "";
    private zbuq zbh = zbuk.zbw();

    static {
        zbqw zbqw = new zbqw();
        zbd = zbqw;
        zbuk.zbD(zbqw.class, zbqw);
    }

    private zbqw() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0001\u0002င\u0000\u0003\u001e", new Object[]{"zbe", "zbg", "zbf", "zbh", zbqx.zba});
        } else if (i11 == 3) {
            return new zbqw();
        } else {
            if (i11 == 4) {
                return new zbqv((zbpw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbd;
        }
    }
}
