package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbjn extends zbug implements zbvy {
    /* access modifiers changed from: private */
    public static final zbjn zbd;
    private int zbe;
    private long zbf;
    private zbgp zbg;
    private zbgx zbh;
    private zbut zbi = zbuk.zby();
    private byte zbj = 2;

    static {
        zbjn zbjn = new zbjn();
        zbd = zbjn;
        zbuk.zbD(zbjn.class, zbjn);
    }

    private zbjn() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbj);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ဉ\u0002", new Object[]{"zbe", "zbf", "zbg", "zbi", zbha.class, "zbh"});
        } else if (i11 == 3) {
            return new zbjn();
        } else {
            if (i11 == 4) {
                return new zbjm((zbjl) null);
            }
            if (i11 == 5) {
                return zbd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbj = b10;
            return null;
        }
    }
}
