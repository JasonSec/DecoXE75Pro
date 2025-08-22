package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbdn extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbdn zbb;
    private int zbd;
    private int zbe;
    private String zbf = "";

    static {
        zbdn zbdn = new zbdn();
        zbb = zbdn;
        zbuk.zbD(zbdn.class, zbdn);
    }

    private zbdn() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001", new Object[]{"zbd", "zbe", zbdm.zba, "zbf"});
        } else if (i11 == 3) {
            return new zbdn();
        } else {
            if (i11 == 4) {
                return new zbdl((zbdk) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
