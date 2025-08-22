package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbgp extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbgp zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private int zbh;

    static {
        zbgp zbgp = new zbgp();
        zbb = zbgp;
        zbuk.zbD(zbgp.class, zbgp);
    }

    private zbgp() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbgp();
        } else {
            if (i11 == 4) {
                return new zbgo((zbgn) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
