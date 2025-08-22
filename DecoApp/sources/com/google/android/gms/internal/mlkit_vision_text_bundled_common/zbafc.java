package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbafc extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbafc zbb;
    private int zbd;
    private zbaew zbe;
    private zbut zbf = zbuk.zby();
    private float zbg;

    static {
        zbafc zbafc = new zbafc();
        zbb = zbafc;
        zbuk.zbD(zbafc.class, zbafc);
    }

    private zbafc() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ခ\u0001", new Object[]{"zbd", "zbe", "zbf", zbafb.class, "zbg"});
        } else if (i11 == 3) {
            return new zbafc();
        } else {
            if (i11 == 4) {
                return new zbaex((zbaeu) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
