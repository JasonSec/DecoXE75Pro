package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbqo extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbqo zbb;
    private int zbd;
    private zbth zbe;
    private zbth zbf;
    private zbth zbg;
    private zbpy zbh;
    private String zbi;
    private byte zbj = 2;

    static {
        zbqo zbqo = new zbqo();
        zbb = zbqo;
        zbuk.zbD(zbqo.class, zbqo);
    }

    private zbqo() {
        zbth zbth = zbth.zbb;
        this.zbe = zbth;
        this.zbf = zbth;
        this.zbg = zbth;
        this.zbi = "";
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbj);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0002\u0001ᔊ\u0000\u0002ည\u0001\u0003ည\u0002\u0004ᐉ\u0003\u0005ဈ\u0004", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        } else if (i11 == 3) {
            return new zbqo();
        } else {
            if (i11 == 4) {
                return new zbqn((zbpw) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbj = b10;
            return null;
        }
    }
}
