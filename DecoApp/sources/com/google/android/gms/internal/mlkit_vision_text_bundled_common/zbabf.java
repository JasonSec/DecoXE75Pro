package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbabf extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbabf zbb;
    private int zbd;
    private int zbe = 2;
    private zbpd zbf;
    private float zbg;
    private byte zbh = 2;

    static {
        zbabf zbabf = new zbabf();
        zbb = zbabf;
        zbuk.zbD(zbabf.class, zbabf);
    }

    private zbabf() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbh);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0007\u0003\u0000\u0000\u0001\u0001ဌ\u0000\u0002ᐉ\u0001\u0007ခ\u0002", new Object[]{"zbd", "zbe", zbabd.zba, "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbabf();
        } else {
            if (i11 == 4) {
                return new zbabe((zbaaw) null);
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
