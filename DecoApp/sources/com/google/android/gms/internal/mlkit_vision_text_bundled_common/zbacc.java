package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.List;

public final class zbacc extends zbug implements zbvy {
    /* access modifiers changed from: private */
    public static final zbacc zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private zbabk zbh;
    private String zbi = "";
    private int zbj;
    private int zbk;
    private zbut zbl = zbuk.zby();
    private zbabo zbm;
    private String zbn = "";
    private zbut zbo = zbuk.zby();
    private long zbp;
    private byte zbq = 2;

    static {
        zbacc zbacc = new zbacc();
        zbd = zbacc;
        zbuk.zbD(zbacc.class, zbacc);
    }

    private zbacc() {
    }

    public static zbacc zbe() {
        return zbd;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbq);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbd, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0002\u0003\u0001င\u0000\u0002င\u0001\u0003ᐉ\u0002\u0004ဈ\u0003\u0005င\u0004\u0006င\u0005\u0007Л\bᐉ\u0006\tဈ\u0007\n\u001a\u000bဂ\b", new Object[]{"zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", zbaca.class, "zbm", "zbn", "zbo", "zbp"});
        } else if (i11 == 3) {
            return new zbacc();
        } else {
            if (i11 == 4) {
                return new zbacb((zbaaw) null);
            }
            if (i11 == 5) {
                return zbd;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbq = b10;
            return null;
        }
    }

    public final List zbg() {
        return this.zbl;
    }
}
