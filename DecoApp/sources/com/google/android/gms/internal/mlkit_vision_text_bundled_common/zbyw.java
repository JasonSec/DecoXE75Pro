package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbyw extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbyw zbb;
    private int zbd;
    private int zbe;
    private zbut zbf = zbuk.zby();
    private int zbg = -1;
    private zbyp zbh;
    private String zbi = "";
    private int zbj;
    private int zbk;
    private zbuq zbl = zbuk.zbw();
    private String zbm = "";

    static {
        zbyw zbyw = new zbyw();
        zbb = zbyw;
        zbuk.zbD(zbyw.class, zbyw);
    }

    private zbyw() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0000\u0001ဌ\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006ဌ\u0004\u0007ဌ\u0005\b'\tဈ\u0006", new Object[]{"zbd", "zbe", zbys.zba, "zbf", zbyr.class, "zbg", "zbh", "zbi", "zbj", zbyu.zba, "zbk", zbyv.zba, "zbl", "zbm"});
        } else if (i11 == 3) {
            return new zbyw();
        } else {
            if (i11 == 4) {
                return new zbyt((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
