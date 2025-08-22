package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbacg extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbacg zbb;
    private zbvr zbd = zbvr.zba();

    static {
        zbacg zbacg = new zbacg();
        zbb = zbacg;
        zbuk.zbD(zbacg.class, zbacg);
    }

    private zbacg() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zbd", zbacf.zba});
        } else if (i11 == 3) {
            return new zbacg();
        } else {
            if (i11 == 4) {
                return new zbace((zbacd) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
