package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbzc extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbzc zbb;
    private int zbd;
    private boolean zbe;
    private int zbf;
    private boolean zbg = true;
    private int zbh;
    private int zbi;
    private int zbj;
    private int zbk;
    private String zbl = "";
    private String zbm = "";

    static {
        zbzc zbzc = new zbzc();
        zbb = zbzc;
        zbuk.zbD(zbzc.class, zbzc);
    }

    private zbzc() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zbuo zbuo = zbzd.zba;
            return zbuk.zbA(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဌ\u0001\u0003ဇ\u0002\u0004ဌ\u0003\u0005ဌ\u0004\u0006ဌ\u0005\u0007ဌ\u0006\bဈ\u0007\tဈ\b", new Object[]{"zbd", "zbe", "zbf", zbze.zba, "zbg", "zbh", zbza.zba, "zbi", zbuo, "zbj", zbuo, "zbk", zbuo, "zbl", "zbm"});
        } else if (i11 == 3) {
            return new zbzc();
        } else {
            if (i11 == 4) {
                return new zbzb((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
