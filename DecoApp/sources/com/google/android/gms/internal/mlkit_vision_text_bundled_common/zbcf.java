package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbcf extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbcf zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private float zbf;
    private boolean zbg = true;
    private float zbh = 0.8f;
    private int zbi;
    private float zbj;

    static {
        zbcf zbcf = new zbcf();
        zbb = zbcf;
        zbuk.zbD(zbcf.class, zbcf);
    }

    private zbcf() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001a\u0002ခ\u0000\u0003ဇ\u0001\u0004ခ\u0002\u0005င\u0003\u0006ခ\u0004", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj"});
        } else if (i11 == 3) {
            return new zbcf();
        } else {
            if (i11 == 4) {
                return new zbce((zbcd) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
