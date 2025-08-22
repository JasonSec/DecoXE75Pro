package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaeb extends zbug implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaeb zbd;
    private int zbe;
    private int zbf = 0;
    private Object zbg;
    private int zbh = 0;
    private Object zbi;
    private String zbj = "FaceAttributesClientBrainEmbedder";
    private String zbk = "";
    private zbth zbl;
    private zbxv zbm;
    private int zbn;
    private boolean zbo;
    private int zbp;
    private zbth zbq;
    private byte zbr = 2;

    static {
        zbaeb zbaeb = new zbaeb();
        zbd = zbaeb;
        zbuk.zbD(zbaeb.class, zbaeb);
    }

    private zbaeb() {
        zbth zbth = zbth.zbb;
        this.zbl = zbth;
        this.zbo = true;
        this.zbp = 1;
        this.zbq = zbth;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbr);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\f\u0002\u0001\u0002\u000f\f\u0000\u0000\u0001\u0002<\u0000\u0003;\u0000\u0004ဇ\u0005\u0005ဌ\u0006\u0007м\u0001\b;\u0001\tဈ\u0000\nဈ\u0001\fင\u0004\rဉ\u0003\u000eည\u0007\u000fည\u0002", new Object[]{"zbg", "zbf", "zbi", "zbh", "zbe", zbacg.class, "zbo", "zbp", zbadz.zba, zbaeo.class, "zbj", "zbk", "zbn", "zbm", "zbq", "zbl"});
        } else if (i11 == 3) {
            return new zbaeb();
        } else {
            if (i11 == 4) {
                return new zbaea((zbady) null);
            }
            if (i11 == 5) {
                return zbd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbr = b10;
            return null;
        }
    }
}
