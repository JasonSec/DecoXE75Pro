package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbagz extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbagz zbb;
    private int zbd;
    private long zbe;
    private String zbf = "";
    private String zbg = "";
    private int zbh;
    private int zbi;
    private zbut zbj = zbuk.zby();
    private String zbk = "";
    private zbagr zbl;
    private zbth zbm;
    private zbahl zbn;
    private String zbo;
    private zbut zbp;
    private zbut zbq;
    private zbth zbr;
    private String zbs;
    private byte zbt = 2;

    static {
        zbagz zbagz = new zbagz();
        zbb = zbagz;
        zbuk.zbD(zbagz.class, zbagz);
    }

    private zbagz() {
        zbth zbth = zbth.zbb;
        this.zbm = zbth;
        this.zbo = "";
        this.zbp = zbuk.zby();
        this.zbq = zbuk.zby();
        this.zbr = zbth;
        this.zbs = "";
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbt);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u000f\u0000\u0001\u0001\u001c\u000f\u0000\u0003\u0004\u0001ᔂ\u0000\u0002б\u0010ဈ\u0001\u0011ဈ\u0002\u0012င\u0003\u0013င\u0004\u0014\u001a\u0015ဈ\u0005\u0016ည\u0007\u0017ᐉ\b\u0018ᐉ\u0006\u0019ည\n\u001aဈ\t\u001bဈ\u000b\u001c\u001b", new Object[]{"zbd", "zbe", "zbp", zbagy.class, "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbm", "zbn", "zbl", "zbr", "zbo", "zbs", "zbq", zbagu.class});
        } else if (i11 == 3) {
            return new zbagz();
        } else {
            if (i11 == 4) {
                return new zbagw((zbagv) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbt = b10;
            return null;
        }
    }
}
