package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaes extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaes zbb;
    private int zbd;
    private String zbe = "";
    private float zbf;
    private float zbg;
    private float zbh = 1.0f;
    private float zbi;
    private zbut zbj = zbuk.zby();

    static {
        zbaes zbaes = new zbaes();
        zbb = zbaes;
        zbuk.zbD(zbaes.class, zbaes);
    }

    private zbaes() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006\u001a", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj"});
        } else if (i11 == 3) {
            return new zbaes();
        } else {
            if (i11 == 4) {
                return new zbaer((zbaec) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
