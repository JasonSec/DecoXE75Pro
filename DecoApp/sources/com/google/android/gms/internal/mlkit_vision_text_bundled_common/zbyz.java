package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbyz extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbyz zbb;
    private int zbd;
    private boolean zbe;
    private boolean zbf;

    static {
        zbyz zbyz = new zbyz();
        zbb = zbyz;
        zbuk.zbD(zbyz.class, zbyz);
    }

    private zbyz() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဇ\u0000\u0006ဇ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbyz();
        } else {
            if (i11 == 4) {
                return new zbyy((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
