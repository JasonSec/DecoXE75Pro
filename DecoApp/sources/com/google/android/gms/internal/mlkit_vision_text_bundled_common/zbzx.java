package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbzx extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbzx zbb;
    private int zbd;
    private String zbe = "";
    private String zbf = "";
    private String zbg = "";
    private int zbh;
    private int zbi;
    private zbyz zbj;
    private boolean zbk;
    private int zbl;
    private boolean zbm;
    private boolean zbn;
    private boolean zbo;
    private long zbp;

    static {
        zbzx zbzx = new zbzx();
        zbb = zbzx;
        zbuk.zbD(zbzx.class, zbzx);
    }

    private zbzx() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဌ\u0003\u0005င\u0004\u0006ဉ\u0005\u0007ဇ\u0006\bဌ\u0007\tဇ\b\nဇ\t\u000bဇ\n\fဂ\u000b", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", zbaaa.zba, "zbi", "zbj", "zbk", "zbl", zbaab.zba, "zbm", "zbn", "zbo", "zbp"});
        } else if (i11 == 3) {
            return new zbzx();
        } else {
            if (i11 == 4) {
                return new zbzw((zbxt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
