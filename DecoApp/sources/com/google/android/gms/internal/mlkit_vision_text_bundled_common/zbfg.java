package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbfg extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbfg zbb;
    private int zbd;
    private float zbe;

    static {
        zbfg zbfg = new zbfg();
        zbb = zbfg;
        zbuk.zbD(zbfg.class, zbfg);
    }

    private zbfg() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ခ\u0000", new Object[]{"zbd", "zbe"});
        } else if (i11 == 3) {
            return new zbfg();
        } else {
            if (i11 == 4) {
                return new zbff((zbfe) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
