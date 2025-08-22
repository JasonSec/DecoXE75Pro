package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbqc extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbqc zbb;
    private int zbd;
    private float zbe;
    private int zbf;
    private byte zbg = 2;

    static {
        zbqc zbqc = new zbqc();
        zbb = zbqc;
        zbuk.zbD(zbqc.class, zbqc);
    }

    private zbqc() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔁ\u0000\u0002င\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbqc();
        } else {
            if (i11 == 4) {
                return new zbqb((zbpw) null);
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
