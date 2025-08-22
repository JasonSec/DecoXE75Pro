package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbadx extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbadx zbb;
    private int zbd;
    private int zbe;
    private int zbf;

    static {
        zbadx zbadx = new zbadx();
        zbb = zbadx;
        zbuk.zbD(zbadx.class, zbadx);
    }

    private zbadx() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbadx();
        } else {
            if (i11 == 4) {
                return new zbadw((zbadv) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
