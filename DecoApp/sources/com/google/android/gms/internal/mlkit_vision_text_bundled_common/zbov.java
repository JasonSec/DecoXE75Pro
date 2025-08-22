package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbov extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbov zbb;
    private int zbd;
    private double zbe;
    private double zbf;

    static {
        zbov zbov = new zbov();
        zbb = zbov;
        zbuk.zbD(zbov.class, zbov);
    }

    private zbov() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001က\u0000\u0002က\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbov();
        } else {
            if (i11 == 4) {
                return new zbou((zbos) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
