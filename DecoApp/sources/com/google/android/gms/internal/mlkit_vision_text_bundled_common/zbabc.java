package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbabc extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbabc zbb;
    private int zbd = 0;
    private Object zbe;
    private byte zbf = 2;

    static {
        zbabc zbabc = new zbabc();
        zbb = zbabc;
        zbuk.zbD(zbabc.class, zbabc);
    }

    private zbabc() {
    }

    public static zbabc zbh() {
        return zbb;
    }

    public final boolean zbH() {
        return this.zbd == 1;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbf);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0003\u0001м\u0000\u0002м\u0000\u0003м\u0000", new Object[]{"zbe", "zbd", zbabb.class, zbpd.class, zboy.class});
        } else if (i11 == 3) {
            return new zbabc();
        } else {
            if (i11 == 4) {
                return new zbaax((zbaaw) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbf = b10;
            return null;
        }
    }

    public final zboy zbc() {
        return this.zbd == 3 ? (zboy) this.zbe : zboy.zbc();
    }

    public final zbpd zbe() {
        return this.zbd == 2 ? (zbpd) this.zbe : zbpd.zbh();
    }

    public final zbabb zbf() {
        return this.zbd == 1 ? (zbabb) this.zbe : zbabb.zbf();
    }

    public final boolean zbi() {
        return this.zbd == 3;
    }
}
