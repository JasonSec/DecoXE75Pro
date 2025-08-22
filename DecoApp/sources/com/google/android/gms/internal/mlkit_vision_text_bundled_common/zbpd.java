package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbpd extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbpd zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private int zbh;
    private float zbi;
    private byte zbj = 2;

    static {
        zbpd zbpd = new zbpd();
        zbb = zbpd;
        zbuk.zbD(zbpd.class, zbpd);
    }

    private zbpd() {
    }

    public static zbpd zbh() {
        return zbb;
    }

    public final float zba() {
        return this.zbi;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbj);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0004\u0001ᔄ\u0000\u0002ᔄ\u0001\u0003ᔄ\u0002\u0004ᔄ\u0003\u0005ခ\u0004", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        } else if (i11 == 3) {
            return new zbpd();
        } else {
            if (i11 == 4) {
                return new zbpc((zbos) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbj = b10;
            return null;
        }
    }

    public final int zbc() {
        return this.zbh;
    }

    public final int zbd() {
        return this.zbe;
    }

    public final int zbe() {
        return this.zbf;
    }

    public final int zbf() {
        return this.zbg;
    }
}
