package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbyr extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbyr zbb;
    private int zbd;
    private int zbe;
    private long zbf;

    static {
        zbyr zbyr = new zbyr();
        zbb = zbyr;
        zbuk.zbD(zbyr.class, zbyr);
    }

    private zbyr() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001", new Object[]{"zbd", "zbe", zbys.zba, "zbf"});
        } else if (i11 == 3) {
            return new zbyr();
        } else {
            if (i11 == 4) {
                return new zbyq((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
