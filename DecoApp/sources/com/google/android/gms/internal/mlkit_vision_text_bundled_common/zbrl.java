package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbrl extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbrl zbb;
    private zbut zbd = zbuk.zby();
    private byte zbe = 2;

    static {
        zbrl zbrl = new zbrl();
        zbb = zbrl;
        zbuk.zbD(zbrl.class, zbrl);
    }

    private zbrl() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbe);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zbd", zbrj.class});
        } else if (i11 == 3) {
            return new zbrl();
        } else {
            if (i11 == 4) {
                return new zbrk((zbpw) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbe = b10;
            return null;
        }
    }
}
