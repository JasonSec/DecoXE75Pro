package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbacq extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbacq zbb;
    private int zbd;
    private int zbe;
    private String zbf = "";
    private float zbg;
    private float zbh;

    static {
        zbacq zbacq = new zbacq();
        zbb = zbacq;
        zbuk.zbD(zbacq.class, zbacq);
    }

    private zbacq() {
    }

    public static zbacq zbe() {
        return zbb;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ခ\u0002\u0004ခ\u0003", new Object[]{"zbd", "zbe", zbacp.zba, "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new zbacq();
        } else {
            if (i11 == 4) {
                return new zbaco((zbacn) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
