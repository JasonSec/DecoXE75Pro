package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbrj extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbrj zbb;
    private int zbd;
    private int zbe;
    private zbuq zbf = zbuk.zbw();
    private float zbg;
    private byte zbh = 2;

    static {
        zbrj zbrj = new zbrj();
        zbb = zbrj;
        zbuk.zbD(zbrj.class, zbrj);
    }

    private zbrj() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbh);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0002\u0001ᔄ\u0000\u0002ᔁ\u0001\u0003\u0016", new Object[]{"zbd", "zbe", "zbg", "zbf"});
        } else if (i11 == 3) {
            return new zbrj();
        } else {
            if (i11 == 4) {
                return new zbri((zbpw) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbh = b10;
            return null;
        }
    }
}
