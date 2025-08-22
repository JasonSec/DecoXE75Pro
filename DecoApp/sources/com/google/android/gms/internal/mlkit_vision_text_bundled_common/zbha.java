package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbha extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbha zbb;
    private int zbd;
    private int zbe;
    private float zbf;
    private String zbg = "";
    private String zbh = "";

    static {
        zbha zbha = new zbha();
        zbb = zbha;
        zbuk.zbD(zbha.class, zbha);
    }

    private zbha() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbha();
        } else {
            if (i11 == 4) {
                return new zbgz((zbgy) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
