package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbnc extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbnc zbb;
    private int zbd;
    private String zbe = "DefaultInputStreamHandler";
    private zbmf zbf;
    private byte zbg = 2;

    static {
        zbnc zbnc = new zbnc();
        zbb = zbnc;
        zbuk.zbD(zbnc.class, zbnc);
    }

    private zbnc() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0003ᐉ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new zbnc();
        } else {
            if (i11 == 4) {
                return new zbnb((zbna) null);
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
}
