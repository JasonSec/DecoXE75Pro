package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbmp extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbmp zbb;
    private int zbd;
    private String zbe = "";
    private String zbf = "";
    private String zbg = "";
    private zbmr zbh;
    private byte zbi = 2;

    static {
        zbmp zbmp = new zbmp();
        zbb = zbmp;
        zbuk.zbD(zbmp.class, zbmp);
    }

    private zbmp() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbi);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001Ϫ\u0004\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003ᐉ\u0003Ϫဈ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbh", "zbg"});
        } else if (i11 == 3) {
            return new zbmp();
        } else {
            if (i11 == 4) {
                return new zbmo((zbmn) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbi = b10;
            return null;
        }
    }
}
