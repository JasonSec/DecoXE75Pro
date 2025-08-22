package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbcw extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbcw zbb;
    private zbut zbd = zbuk.zby();

    static {
        zbcw zbcw = new zbcw();
        zbb = zbcw;
        zbuk.zbD(zbcw.class, zbcw);
    }

    private zbcw() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbcv.class});
        } else if (i11 == 3) {
            return new zbcw();
        } else {
            if (i11 == 4) {
                return new zbct((zbcs) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
