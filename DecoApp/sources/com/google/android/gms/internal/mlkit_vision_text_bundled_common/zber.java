package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zber extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zber zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private int zbf;
    private int zbg;
    private String zbh = "";
    private float zbi;

    static {
        zber zber = new zber();
        zbb = zber;
        zbuk.zbD(zber.class, zber);
    }

    private zber() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001c\u0002င\u0000\u0003င\u0001\u0004ဈ\u0002\u0005ခ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        } else if (i11 == 3) {
            return new zber();
        } else {
            if (i11 == 4) {
                return new zbeq((zbep) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
