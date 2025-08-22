package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbamk extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbamk zbb;
    private int zbd;
    private String zbe = "en";
    private int zbf = -1;
    private float zbg;
    private zbut zbh = zbuk.zby();
    private zbut zbi = zbuk.zby();

    static {
        zbamk zbamk = new zbamk();
        zbb = zbamk;
        zbuk.zbD(zbamk.class, zbamk);
    }

    private zbamk() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ခ\u0002\u0004\u001a\u0005\u001a", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        } else if (i11 == 3) {
            return new zbamk();
        } else {
            if (i11 == 4) {
                return new zbamj((zbami) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
