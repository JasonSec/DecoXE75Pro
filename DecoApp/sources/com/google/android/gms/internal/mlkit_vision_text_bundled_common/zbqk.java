package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbqk extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbqk zbb;
    private zbup zbA;
    private zbuq zbB;
    private float zbC;
    private int zbD;
    private int zbE;
    private byte zbF = 2;
    private int zbd;
    private zbpy zbe;
    private float zbf;
    private zbth zbg;
    private zbth zbh;
    private zbpy zbi;
    private int zbj;
    private zbut zbk;
    private boolean zbl;
    private boolean zbm;
    private zbut zbn;
    private String zbo;
    private String zbp;
    private zbut zbq;
    private zbut zbr;
    private int zbs;
    private int zbt;
    private float zbu;
    private float zbv;
    private float zbw;
    private int zbx;
    private zbrb zby;
    private zbut zbz;

    static {
        zbqk zbqk = new zbqk();
        zbb = zbqk;
        zbuk.zbD(zbqk.class, zbqk);
    }

    private zbqk() {
        zbth zbth = zbth.zbb;
        this.zbg = zbth;
        this.zbh = zbth;
        this.zbk = zbuk.zby();
        this.zbn = zbuk.zby();
        this.zbo = "";
        this.zbp = "";
        this.zbq = zbuk.zby();
        this.zbr = zbuk.zby();
        this.zbt = 1;
        this.zbz = zbuk.zby();
        this.zbA = zbuk.zbv();
        this.zbB = zbuk.zbw();
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbF);
        }
        byte b10 = 1;
        if (i11 == 2) {
            Class<zbpy> cls = zbpy.class;
            return zbuk.zbA(zbb, "\u0001\u001b\u0000\u0001\u0001d\u001b\u0000\u0007\u0007\u0001ᔉ\u0000\u0002ခ\u0001\u0003ည\u0002\u0004ည\u0003\u0005င\u0005\u0006ᐉ\u0004\u0007Л\bဇ\u0006\tဇ\u0007\nЛ\u000bဈ\b\fЛ\rЛ\u000eင\n\u000fဌ\u000b\u0010ခ\u000e\u0011ဈ\t\u0012င\u000f\u0013ဉ\u0010\u0014Л\u0015\u0013\u0016\u0016\u0017ခ\f\u0018ခ\r\u0019ခ\u0011\u001aင\u0012dင\u0013", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbj", "zbi", "zbk", zbqm.class, "zbl", "zbm", "zbn", zbsh.class, "zbo", "zbq", cls, "zbr", zbqc.class, "zbs", "zbt", zbqt.zba, "zbw", "zbp", "zbx", "zby", "zbz", cls, "zbA", "zbB", "zbu", "zbv", "zbC", "zbD", "zbE"});
        } else if (i11 == 3) {
            return new zbqk();
        } else {
            if (i11 == 4) {
                return new zbqj((zbpw) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbF = b10;
            return null;
        }
    }
}
