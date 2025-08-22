package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

@Deprecated
public final class zbmu extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbmu zbb;
    private int zbd;
    private String zbe = "";
    private zbut zbf = zbuk.zby();
    private zbut zbg = zbuk.zby();
    private zbut zbh = zbuk.zby();
    private zbut zbi = zbuk.zby();
    private zbmw zbj;
    private byte zbk = 2;

    static {
        zbmu zbmu = new zbmu();
        zbb = zbmu;
        zbuk.zbD(zbmu.class, zbmu);
    }

    private zbmu() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbk);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0006\u0000\u0001\u0001ϫ\u0006\u0000\u0004\u0001\u0001ဈ\u0000\u0002\u001a\u0003\u001a\u0004ᐉ\u0001Ϫ\u001aϫ\u001a", new Object[]{"zbd", "zbe", "zbf", "zbh", "zbj", "zbg", "zbi"});
        } else if (i11 == 3) {
            return new zbmu();
        } else {
            if (i11 == 4) {
                return new zbmt((zbms) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbk = b10;
            return null;
        }
    }
}
