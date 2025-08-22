package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbnh extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbnh zbb;
    private int zbd;
    private int zbe;
    private zbgp zbf;
    private String zbg = "";

    static {
        zbnh zbnh = new zbnh();
        zbb = zbnh;
        zbuk.zbD(zbnh.class, zbnh);
    }

    private zbnh() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဈ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new zbnh();
        } else {
            if (i11 == 4) {
                return new zbng((zbnf) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
