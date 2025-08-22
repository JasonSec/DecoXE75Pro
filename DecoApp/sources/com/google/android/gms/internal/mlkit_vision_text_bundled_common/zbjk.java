package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbjk extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbjk zbb;
    private int zbd;
    private zbup zbe = zbuk.zbv();
    private zbth zbf = zbth.zbb;

    static {
        zbjk zbjk = new zbjk();
        zbb = zbjk;
        zbuk.zbD(zbjk.class, zbjk);
    }

    private zbjk() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001$\u0002ည\u0000", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbjk();
        } else {
            if (i11 == 4) {
                return new zbjj((zbji) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
