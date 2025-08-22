package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaip extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaip zbb;
    private zbut zbd = zbuk.zby();
    private zbut zbe = zbuk.zby();
    private zbut zbf = zbuk.zby();
    private zbut zbg = zbuk.zby();

    static {
        zbaip zbaip = new zbaip();
        zbb = zbaip;
        zbuk.zbD(zbaip.class, zbaip);
    }

    private zbaip() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b", new Object[]{"zbd", zbaib.class, "zbe", zbahq.class, "zbf", zbaiu.class, "zbg", zbain.class});
        } else if (i11 == 3) {
            return new zbaip();
        } else {
            if (i11 == 4) {
                return new zbaio((zbahm) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
