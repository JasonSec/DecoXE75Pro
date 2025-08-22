package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbhj extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbhj zbb;
    private int zbd;
    private int zbe = 0;
    private Object zbf;
    private float zbg;
    private String zbh = "";

    static {
        zbhj zbhj = new zbhj();
        zbb = zbhj;
        zbuk.zbD(zbhj.class, zbhj);
    }

    private zbhj() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001;\u0000\u0002ခ\u0000\u0003;\u0000\u0004ဈ\u0001", new Object[]{"zbf", "zbe", "zbd", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbhj();
        } else {
            if (i11 == 4) {
                return new zbhi((zbhh) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
