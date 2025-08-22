package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbadr extends zbug implements zbvy {
    /* access modifiers changed from: private */
    public static final zbadr zbd;
    private int zbe;
    private zbadj zbf;
    private zbut zbg = zbuk.zby();
    private float zbh;
    private float zbi;
    private zbut zbj = zbuk.zby();
    private zbth zbk = zbth.zbb;
    private zbadj zbl;
    private zbada zbm;
    private zbut zbn = zbuk.zby();
    private byte zbo = 2;

    static {
        zbadr zbadr = new zbadr();
        zbd = zbadr;
        zbuk.zbD(zbadr.class, zbadr);
    }

    private zbadr() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbo);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0003\u0001\u0001ဉ\u0000\u0002\u001b\u0003ခ\u0001\u0004\u001b\u0005ᐉ\u0005\u0006\u001b\u0007ည\u0003\bဉ\u0004\tခ\u0002", new Object[]{"zbe", "zbf", "zbg", zbadq.class, "zbh", "zbj", zbadm.class, "zbm", "zbn", zbadh.class, "zbk", "zbl", "zbi"});
        } else if (i11 == 3) {
            return new zbadr();
        } else {
            if (i11 == 4) {
                return new zbadk((zbade) null);
            }
            if (i11 == 5) {
                return zbd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbo = b10;
            return null;
        }
    }
}
