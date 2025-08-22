package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbcl extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbcl zbb;
    private int zbd;
    private zbbz zbe;
    private zbup zbf = zbuk.zbv();

    static {
        zbcl zbcl = new zbcl();
        zbb = zbcl;
        zbuk.zbD(zbcl.class, zbcl);
    }

    private zbcl() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u0013", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbcl();
        } else {
            if (i11 == 4) {
                return new zbck((zbcj) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
