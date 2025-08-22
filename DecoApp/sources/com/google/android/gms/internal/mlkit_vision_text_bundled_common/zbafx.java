package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbafx extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbafx zbb;
    private int zbd = 0;
    private Object zbe;

    static {
        zbafx zbafx = new zbafx();
        zbb = zbafx;
        zbuk.zbD(zbafx.class, zbafx);
    }

    private zbafx() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zbe", "zbd", zbafp.class, zbafl.class});
        } else if (i11 == 3) {
            return new zbafx();
        } else {
            if (i11 == 4) {
                return new zbafw((zbafv) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
