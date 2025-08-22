package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaaz extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaaz zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private byte zbg = 2;

    static {
        zbaaz zbaaz = new zbaaz();
        zbb = zbaaz;
        zbuk.zbD(zbaaz.class, zbaaz);
    }

    private zbaaz() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbaaz();
        } else {
            if (i11 == 4) {
                return new zbaay((zbaaw) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbg = b10;
            return null;
        }
    }
}
