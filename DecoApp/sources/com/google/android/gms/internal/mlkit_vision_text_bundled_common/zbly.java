package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbly extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbly zbb;
    private String zbd = "";
    private String zbe = "";
    private zbmf zbf;
    private byte zbg = 2;

    static {
        zbly zbly = new zbly();
        zbb = zbly;
        zbuk.zbD(zbly.class, zbly);
    }

    private zbly() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0001\u0001Ȉ\u0002Ȉ\u0003Љ", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbly();
        } else {
            if (i11 == 4) {
                return new zblx((zbls) null);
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
