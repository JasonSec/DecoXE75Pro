package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbpo extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbpo zbb;
    private zbss zbd;

    static {
        zbpo zbpo = new zbpo();
        zbb = zbpo;
        zbuk.zbD(zbpo.class, zbpo);
    }

    private zbpo() {
    }

    public static zbpo zbc() {
        return zbb;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"zbd"});
        } else if (i11 == 3) {
            return new zbpo();
        } else {
            if (i11 == 4) {
                return new zbpn((zbpj) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
