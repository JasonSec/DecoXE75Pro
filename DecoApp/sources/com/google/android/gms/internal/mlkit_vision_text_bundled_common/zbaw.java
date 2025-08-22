package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaw extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaw zbb;
    private int zbd;
    private float zbe = 50.0f;
    private int zbf = 1;

    static {
        zbaw zbaw = new zbaw();
        zbb = zbaw;
        zbuk.zbD(zbaw.class, zbaw);
    }

    private zbaw() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ခ\u0000\u0002င\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbaw();
        } else {
            if (i11 == 4) {
                return new zbav((zbau) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
