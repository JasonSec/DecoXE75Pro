package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaz extends zbug implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaz zbd;
    private byte zbe = 2;

    static {
        zbaz zbaz = new zbaz();
        zbd = zbaz;
        zbuk.zbD(zbaz.class, zbaz);
    }

    private zbaz() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbe);
        }
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\u0000", (Object[]) null);
        }
        if (i11 == 3) {
            return new zbaz();
        }
        if (i11 == 4) {
            return new zbay((zbax) null);
        }
        if (i11 == 5) {
            return zbd;
        }
        this.zbe = obj == null ? (byte) 0 : 1;
        return null;
    }
}
