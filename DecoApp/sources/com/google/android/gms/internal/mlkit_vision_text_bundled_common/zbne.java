package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbne extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbne zbb;
    private int zbd;
    private String zbe = "InOrderOutputStreamHandler";
    private zbut zbf = zbuk.zby();
    private zbmf zbg;
    private byte zbh = 2;

    static {
        zbne zbne = new zbne();
        zbb = zbne;
        zbuk.zbD(zbne.class, zbne);
    }

    private zbne() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbh);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001ဈ\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbne();
        } else {
            if (i11 == 4) {
                return new zbnd((zbna) null);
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
