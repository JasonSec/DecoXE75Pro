package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zboy extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zboy zbb;
    private int zbd;
    private zbow zbe;
    private double zbf;
    private boolean zbg;
    private zbpd zbh;
    private byte zbi = 2;

    static {
        zboy zboy = new zboy();
        zbb = zboy;
        zbuk.zbD(zboy.class, zboy);
    }

    private zboy() {
    }

    public static zboy zbc() {
        return zbb;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbi);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ဉ\u0000\u0002က\u0001\u0003ဇ\u0002\u0004ᐉ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zboy();
        } else {
            if (i11 == 4) {
                return new zbox((zbos) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbi = b10;
            return null;
        }
    }

    public final zbpd zbd() {
        zbpd zbpd = this.zbh;
        return zbpd == null ? zbpd.zbh() : zbpd;
    }
}
