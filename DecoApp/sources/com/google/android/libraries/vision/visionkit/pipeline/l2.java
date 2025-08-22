package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class l2 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final l2 zbb;
    private int zbd;
    private boolean zbe;

    static {
        l2 l2Var = new l2();
        zbb = l2Var;
        zbuk.zbD(l2.class, l2Var);
    }

    private l2() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zbd", "zbe"});
        } else if (i11 == 3) {
            return new l2();
        } else {
            if (i11 == 4) {
                return new k2((j2) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
