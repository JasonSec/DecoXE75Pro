package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

@Deprecated
public final class zbmw extends zbug implements zbvy {
    /* access modifiers changed from: private */
    public static final zbmw zbd;
    private int zbe;
    private boolean zbf = true;
    private byte zbg = 2;

    static {
        zbmw zbmw = new zbmw();
        zbd = zbmw;
        zbuk.zbD(zbmw.class, zbmw);
    }

    private zbmw() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbmw();
        } else {
            if (i11 == 4) {
                return new zbmv((zbms) null);
            }
            if (i11 == 5) {
                return zbd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbg = b10;
            return null;
        }
    }
}
