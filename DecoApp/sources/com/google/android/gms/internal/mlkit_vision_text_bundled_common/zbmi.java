package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbmi extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbmi zbb;
    private int zbd = 0;
    private Object zbe;
    private zbut zbf = zbuk.zby();

    static {
        zbmi zbmi = new zbmi();
        zbb = zbmi;
        zbuk.zbD(zbmi.class, zbmi);
    }

    private zbmi() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001;\u0000\u00023\u0000\u0003<\u0000\u0004\u001b", new Object[]{"zbe", "zbd", zbmm.class, "zbf", zbmi.class});
        } else if (i11 == 3) {
            return new zbmi();
        } else {
            if (i11 == 4) {
                return new zbmh((zbmg) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
