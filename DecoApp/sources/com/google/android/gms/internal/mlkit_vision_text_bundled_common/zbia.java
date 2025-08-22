package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbia extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbia zbb;
    private zbut zbd = zbuk.zby();

    static {
        zbia zbia = new zbia();
        zbb = zbia;
        zbuk.zbD(zbia.class, zbia);
    }

    private zbia() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbhy.class});
        } else if (i11 == 3) {
            return new zbia();
        } else {
            if (i11 == 4) {
                return new zbhz((zbht) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
