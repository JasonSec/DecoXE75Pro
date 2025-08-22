package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbzp extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbzp zbb;
    private int zbd;
    private String zbe = "";
    private zbzv zbf;

    static {
        zbzp zbzp = new zbzp();
        zbb = zbzp;
        zbuk.zbD(zbzp.class, zbzp);
    }

    private zbzp() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbzp();
        } else {
            if (i11 == 4) {
                return new zbzo((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
