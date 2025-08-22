package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbse extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbse zbb;
    private zbut zbd = zbuk.zby();
    private zbut zbe = zbuk.zby();

    static {
        zbse zbse = new zbse();
        zbb = zbse;
        zbuk.zbD(zbse.class, zbse);
    }

    private zbse() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0000\u0001\u000f\u0002\u0000\u0002\u0000\u0001\u001b\u000f\u001a", new Object[]{"zbd", zbsa.class, "zbe"});
        } else if (i11 == 3) {
            return new zbse();
        } else {
            if (i11 == 4) {
                return new zbsd((zbrw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
