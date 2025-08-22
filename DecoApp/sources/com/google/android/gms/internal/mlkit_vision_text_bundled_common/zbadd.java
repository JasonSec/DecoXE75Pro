package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbadd extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbadd zbb;
    private zbut zbd = zbuk.zby();
    private byte zbe = 2;

    static {
        zbadd zbadd = new zbadd();
        zbb = zbadd;
        zbuk.zbD(zbadd.class, zbadd);
    }

    private zbadd() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbe);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zbd", zbada.class});
        } else if (i11 == 3) {
            return new zbadd();
        } else {
            if (i11 == 4) {
                return new zbadc((zbadb) null);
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
}
