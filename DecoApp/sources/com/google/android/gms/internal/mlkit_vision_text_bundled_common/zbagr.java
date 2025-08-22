package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbagr extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbagr zbb;
    private int zbd;
    private double zbe;
    private double zbf;
    private String zbg = "";
    private double zbh;
    private boolean zbi;
    private double zbj;
    private double zbk;
    private byte zbl = 2;

    static {
        zbagr zbagr = new zbagr();
        zbb = zbagr;
        zbuk.zbD(zbagr.class, zbagr);
    }

    private zbagr() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbl);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0007\u0000\u0001\u0001\b\u0007\u0000\u0000\u0002\u0001ᔀ\u0000\u0002ᔀ\u0001\u0004က\u0005\u0005က\u0006\u0006ဇ\u0004\u0007က\u0003\bဈ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbj", "zbk", "zbi", "zbh", "zbg"});
        } else if (i11 == 3) {
            return new zbagr();
        } else {
            if (i11 == 4) {
                return new zbagq((zbagp) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbl = b10;
            return null;
        }
    }
}
