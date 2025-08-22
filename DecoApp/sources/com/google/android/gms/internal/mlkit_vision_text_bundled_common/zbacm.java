package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbacm extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbacm zbb;
    private zbut zbd = zbuk.zby();
    private zbut zbe = zbuk.zby();

    static {
        zbacm zbacm = new zbacm();
        zbb = zbacm;
        zbuk.zbD(zbacm.class, zbacm);
    }

    private zbacm() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zbd", zbacj.class, "zbe", zbadx.class});
        } else if (i11 == 3) {
            return new zbacm();
        } else {
            if (i11 == 4) {
                return new zbacl((zback) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
