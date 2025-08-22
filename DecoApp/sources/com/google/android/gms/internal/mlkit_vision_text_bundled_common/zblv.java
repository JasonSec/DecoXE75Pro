package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zblv extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zblv zbb;
    private String zbd = "";
    private String zbe = "";
    private zbut zbf = zbuk.zby();
    private zbut zbg = zbuk.zby();
    private zbut zbh = zbuk.zby();
    private zbut zbi = zbuk.zby();
    private zblr zbj;
    private zbut zbk = zbuk.zby();
    private int zbl;
    private int zbm;
    private zbnc zbn;
    private zbne zbo;
    private zbut zbp = zbuk.zby();
    private String zbq = "";
    private zbmc zbr;
    private int zbs;
    private zbut zbt = zbuk.zby();
    private zbut zbu = zbuk.zby();
    private byte zbv = 2;

    static {
        zblv zblv = new zblv();
        zbb = zblv;
        zbuk.zbD(zblv.class, zblv);
    }

    private zblv() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbv);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0000\u0012\u0000\u0000\u0001ϭ\u0012\u0000\b\u0003\u0001Ȉ\u0002Ȉ\u0003Ț\u0004Ț\u0005Ț\u0006Ț\u0007Љ\b\u001b\t\u0004\n\u0004\u000bЉ\fЉ\r\u001b\u000eȈ\u000f\t\u0010\u0004\u0011ȚϭȚ", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", zbss.class, "zbl", "zbm", "zbn", "zbo", "zbp", zbma.class, "zbq", "zbr", "zbs", "zbt", "zbu"});
        } else if (i11 == 3) {
            return new zblv();
        } else {
            if (i11 == 4) {
                return new zblu((zbls) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbv = b10;
            return null;
        }
    }
}
