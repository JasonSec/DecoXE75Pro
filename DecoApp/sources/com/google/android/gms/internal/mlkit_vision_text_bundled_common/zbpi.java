package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbpi extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbpi zbb;
    private zbpm zbd;
    private double zbe;
    private double zbf;

    static {
        zbpi zbpi = new zbpi();
        zbb = zbpi;
        zbuk.zbD(zbpi.class, zbpi);
    }

    private zbpi() {
    }

    public static zbph zba() {
        return (zbph) zbb.zbq();
    }

    static /* synthetic */ void zbd(zbpi zbpi, zbpm zbpm) {
        zbpm.getClass();
        zbpi.zbd = zbpm;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u0000\u0003\u0000", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbpi();
        } else {
            if (i11 == 4) {
                return new zbph((zbpg) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
