package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbagl extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbagl zbb;
    private int zbd = 0;
    private Object zbe;

    static {
        zbagl zbagl = new zbagl();
        zbb = zbagl;
        zbuk.zbD(zbagl.class, zbagl);
    }

    private zbagl() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001;\u0000\u0002=\u0000", new Object[]{"zbe", "zbd"});
        } else if (i11 == 3) {
            return new zbagl();
        } else {
            if (i11 == 4) {
                return new zbagk((zbagj) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
