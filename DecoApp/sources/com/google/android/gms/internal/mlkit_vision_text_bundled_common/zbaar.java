package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbaar extends zbug implements zbvy {
    /* access modifiers changed from: private */
    public static final zbaar zbd;
    private int zbe;
    private double zbf;
    private int zbg;
    private int zbh;
    private double zbi;
    private double zbj;
    private byte zbk = 2;

    static {
        zbaar zbaar = new zbaar();
        zbd = zbaar;
        zbuk.zbD(zbaar.class, zbaar);
    }

    private zbaar() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbk);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001က\u0000\u0002င\u0001\u0003င\u0002\u0004က\u0003\u0005က\u0004", new Object[]{"zbe", "zbf", "zbg", "zbh", "zbi", "zbj"});
        } else if (i11 == 3) {
            return new zbaar();
        } else {
            if (i11 == 4) {
                return new zbaaq((zbaap) null);
            }
            if (i11 == 5) {
                return zbd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbk = b10;
            return null;
        }
    }
}
