package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbabk extends zbug implements zbvy {
    /* access modifiers changed from: private */
    public static final zbabk zbd;
    private int zbe;
    private int zbf = 0;
    private Object zbg;
    private String zbh = "";
    private int zbi;
    private int zbj;
    private int zbk;
    private byte zbl = 2;

    static {
        zbabk zbabk = new zbabk();
        zbd = zbabk;
        zbuk.zbD(zbabk.class, zbabk);
    }

    private zbabk() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbl);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\u0007\u0001\u0001\u0001\b\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0006=\u0000\u0007=\u0000\b6\u0000", new Object[]{"zbg", "zbf", "zbe", "zbh", "zbi", "zbj", "zbk"});
        } else if (i11 == 3) {
            return new zbabk();
        } else {
            if (i11 == 4) {
                return new zbabj((zbaaw) null);
            }
            if (i11 == 5) {
                return zbd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbl = b10;
            return null;
        }
    }
}
