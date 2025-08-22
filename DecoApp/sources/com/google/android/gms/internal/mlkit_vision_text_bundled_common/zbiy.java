package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbiy extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbiy zbb;
    private int zbd;
    private String zbe = "";
    private String zbf = "";
    private zbix zbg;
    private zbhm zbh;
    private zbhm zbi;
    private zbame zbj;
    private String zbk = "en";
    private int zbl = -1;
    private float zbm;
    private zbut zbn = zbuk.zby();
    private zbut zbo = zbuk.zby();
    private boolean zbp;
    private zbxv zbq;
    private int zbr = -1;

    static {
        zbiy zbiy = new zbiy();
        zbb = zbiy;
        zbuk.zbD(zbiy.class, zbiy);
    }

    private zbiy() {
    }

    public static zbiv zba() {
        return (zbiv) zbb.zbq();
    }

    static /* synthetic */ void zbd(zbiy zbiy, String str) {
        zbiy.zbd |= 1;
        zbiy.zbe = "PassThroughCoarseClassifier";
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u000e\u0000\u0001\u0001\u000f\u000e\u0000\u0002\u0000\u0001ဈ\u0000\u0002င\u0007\u0003ခ\b\u0004\u001a\u0005\u001a\u0006ဉ\u0002\bဇ\t\tဉ\n\nဉ\u0003\u000bဈ\u0006\fဉ\u0004\rင\u000b\u000eဉ\u0005\u000fဈ\u0001", new Object[]{"zbd", "zbe", "zbl", "zbm", "zbn", "zbo", "zbg", "zbp", "zbq", "zbh", "zbk", "zbi", "zbr", "zbj", "zbf"});
        } else if (i11 == 3) {
            return new zbiy();
        } else {
            if (i11 == 4) {
                return new zbiv((zbiu) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
