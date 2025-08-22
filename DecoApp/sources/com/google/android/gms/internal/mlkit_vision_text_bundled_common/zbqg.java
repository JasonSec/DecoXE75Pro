package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbqg extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbqg zbb;
    private zbut zbd = zbuk.zby();

    static {
        zbqg zbqg = new zbqg();
        zbb = zbqg;
        zbuk.zbD(zbqg.class, zbqg);
    }

    private zbqg() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", zbqf.class});
        } else if (i11 == 3) {
            return new zbqg();
        } else {
            if (i11 == 4) {
                return new zbqd((zbpw) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
