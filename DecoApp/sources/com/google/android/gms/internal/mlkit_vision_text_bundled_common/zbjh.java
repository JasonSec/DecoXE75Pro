package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbjh extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbjh zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private String zbf = "";

    static {
        zbjh zbjh = new zbjh();
        zbb = zbjh;
        zbuk.zbD(zbjh.class, zbjh);
    }

    private zbjh() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000", new Object[]{"zbd", "zbe", zbje.class, "zbf"});
        } else if (i11 == 3) {
            return new zbjh();
        } else {
            if (i11 == 4) {
                return new zbjg((zbjf) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
