package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.List;

public final class zbabo extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbabo zbb;
    private zbut zbd = zbuk.zby();
    private byte zbe = 2;

    static {
        zbabo zbabo = new zbabo();
        zbb = zbabo;
        zbuk.zbD(zbabo.class, zbabo);
    }

    private zbabo() {
    }

    public static zbabo zbe() {
        return zbb;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbe);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zbd", zbabn.class});
        } else if (i11 == 3) {
            return new zbabo();
        } else {
            if (i11 == 4) {
                return new zbabl((zbaaw) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbe = b10;
            return null;
        }
    }

    public final List zbf() {
        return this.zbd;
    }
}
