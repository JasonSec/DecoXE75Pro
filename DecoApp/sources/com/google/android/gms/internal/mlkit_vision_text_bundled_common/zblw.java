package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zblw extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zblw zbb;
    private zbut zbd = zbuk.zby();
    private zbut zbe = zbuk.zby();
    private zbut zbf = zbuk.zby();
    private int zbg;
    private zbut zbh = zbuk.zby();
    private zbut zbi = zbuk.zby();
    private zbut zbj = zbuk.zby();
    private zbut zbk = zbuk.zby();
    private zbut zbl = zbuk.zby();
    private int zbm;
    private boolean zbn;
    private zbnc zbo;
    private zbne zbp;
    private zbut zbq = zbuk.zby();
    private zbmc zbr;
    private String zbs = "";
    private String zbt = "";
    private zbmf zbu;
    private zbut zbv = zbuk.zby();
    private byte zbw = 2;

    static {
        zblw zblw = new zblw();
        zbb = zblw;
        zbuk.zbD(zblw.class, zblw);
    }

    private zblw() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbw);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0000\u0013\u0000\u0000\u0001Ϫ\u0013\u0000\n\b\u0001Л\u0006Л\u0007Л\b\u0004\tЛ\nȚ\u000b\u0004\fЉ\rЉ\u000eЛ\u000fȚ\u0010Ț\u0011Ț\u0012\t\u0013Ȉ\u0014Ȉ\u0015\u0007ϩЉϪ\u001b", new Object[]{"zbd", zblv.class, "zbe", zbmp.class, "zbf", zbmu.class, "zbg", "zbh", zbmz.class, "zbi", "zbm", "zbo", "zbp", "zbq", zbly.class, "zbj", "zbk", "zbl", "zbr", "zbs", "zbt", "zbn", "zbu", "zbv", zbss.class});
        } else if (i11 == 3) {
            return new zblw();
        } else {
            if (i11 == 4) {
                return new zblt((zbls) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbw = b10;
            return null;
        }
    }
}
