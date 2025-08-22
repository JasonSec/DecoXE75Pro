package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaeo extends zbug implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaeo zbd;
    private zbut zbe = zbuk.zby();
    private byte zbf = 2;

    static {
        zbaeo zbaeo = new zbaeo();
        zbd = zbaeo;
        zbuk.zbD(zbaeo.class, zbaeo);
    }

    private zbaeo() {
    }

    public static zbaeo zbe() {
        return zbd;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbf);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\u0001\u0000\u0000\u0003\u0003\u0001\u0000\u0001\u0000\u0003\u001b", new Object[]{"zbe", zbaen.class});
        } else if (i11 == 3) {
            return new zbaeo();
        } else {
            if (i11 == 4) {
                return new zbael((zbaec) null);
            }
            if (i11 == 5) {
                return zbd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbf = b10;
            return null;
        }
    }
}
