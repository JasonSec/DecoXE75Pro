package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbsc extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbsc zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private zbut zbf = zbuk.zby();
    private int zbg;

    static {
        zbsc zbsc = new zbsc();
        zbb = zbsc;
        zbuk.zbD(zbsc.class, zbsc);
    }

    private zbsc() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003င\u0000", new Object[]{"zbd", "zbe", zbse.class, "zbf", zbry.class, "zbg"});
        } else if (i11 == 3) {
            return new zbsc();
        } else {
            if (i11 == 4) {
                return new zbsb((zbrw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
