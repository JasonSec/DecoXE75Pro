package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbakx extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbakx zbb;
    private zbalm zbd;
    private double zbe;

    static {
        zbakx zbakx = new zbakx();
        zbb = zbakx;
        zbuk.zbD(zbakx.class, zbakx);
    }

    private zbakx() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u0000", new Object[]{"zbd", "zbe"});
        } else if (i11 == 3) {
            return new zbakx();
        } else {
            if (i11 == 4) {
                return new zbakw((zbakv) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
