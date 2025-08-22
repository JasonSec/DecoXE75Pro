package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbpb extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbpb zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg = 2;
    private float zbh;
    private boolean zbi;

    static {
        zbpb zbpb = new zbpb();
        zbb = zbpb;
        zbuk.zbD(zbpb.class, zbpb);
    }

    private zbpb() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ခ\u0003\u0005ဇ\u0004", new Object[]{"zbd", "zbe", zboz.zba, "zbf", zbpf.zba, "zbg", zbpe.zba, "zbh", "zbi"});
        } else if (i11 == 3) {
            return new zbpb();
        } else {
            if (i11 == 4) {
                return new zbpa((zbos) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
