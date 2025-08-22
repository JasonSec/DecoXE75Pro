package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbabb extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbabb zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private zbpd zbf;
    private byte zbg = 2;

    static {
        zbabb zbabb = new zbabb();
        zbb = zbabb;
        zbuk.zbD(zbabb.class, zbabb);
    }

    private zbabb() {
    }

    public static zbabb zbf() {
        return zbb;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0002\u0001Л\u0002ᐉ\u0000", new Object[]{"zbd", "zbe", zbaaz.class, "zbf"});
        } else if (i11 == 3) {
            return new zbabb();
        } else {
            if (i11 == 4) {
                return new zbaba((zbaaw) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbg = b10;
            return null;
        }
    }

    public final zbpd zbc() {
        zbpd zbpd = this.zbf;
        return zbpd == null ? zbpd.zbh() : zbpd;
    }
}
