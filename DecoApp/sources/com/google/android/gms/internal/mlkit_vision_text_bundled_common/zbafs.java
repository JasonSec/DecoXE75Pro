package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbafs extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbafs zbb;
    private int zbd;
    private String zbe = "";
    private int zbf;
    private zbup zbg = zbuk.zbv();
    private String zbh = "";
    private zbut zbi = zbuk.zby();

    static {
        zbafs zbafs = new zbafs();
        zbb = zbafs;
        zbuk.zbD(zbafs.class, zbafs);
    }

    private zbafs() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001ဈ\u0000\u0002င\u0001\u0003$\u0004ဈ\u0002\u0005\u001a", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        } else if (i11 == 3) {
            return new zbafs();
        } else {
            if (i11 == 4) {
                return new zbafr((zbafq) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
