package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbqm extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbqm zbb;
    private int zbd;
    private zbqo zbe;
    private float zbf;
    private zbup zbg = zbuk.zbv();
    private byte zbh = 2;

    static {
        zbqm zbqm = new zbqm();
        zbb = zbqm;
        zbuk.zbD(zbqm.class, zbqm);
    }

    private zbqm() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbh);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001ᐉ\u0000\u0002ခ\u0001\u0003\u0013", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbqm();
        } else {
            if (i11 == 4) {
                return new zbql((zbpw) null);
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
