package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbpm extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbpm zbb;
    private zbvr zbd = zbvr.zba();
    /* access modifiers changed from: private */
    public String zbe = "";
    private String zbf = "";
    private String zbg = "";
    private boolean zbh;
    private boolean zbi;
    private String zbj = "";
    private String zbk = "";
    private String zbl = "";
    private zbut zbm = zbuk.zby();
    private boolean zbn;

    static {
        zbpm zbpm = new zbpm();
        zbb = zbpm;
        zbuk.zbD(zbpm.class, zbpm);
    }

    private zbpm() {
    }

    public static zbpk zba() {
        return (zbpk) zbb.zbq();
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0000\u000b\u0000\u0000\u0001\r\u000b\u0001\u0001\u0000\u00012\u0004\u0007\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0007\tȈ\nȈ\u000bȚ\f\u0007\rȈ", new Object[]{"zbd", zbpl.zba, "zbi", "zbe", "zbf", "zbj", "zbh", "zbk", "zbl", "zbm", "zbn", "zbg"});
        } else if (i11 == 3) {
            return new zbpm();
        } else {
            if (i11 == 4) {
                return new zbpk((zbpj) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
