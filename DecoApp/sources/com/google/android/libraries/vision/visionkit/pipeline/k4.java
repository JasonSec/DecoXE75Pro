package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class k4 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final k4 zbb;
    private int zbd;
    private r3 zbe;

    static {
        k4 k4Var = new k4();
        zbb = k4Var;
        zbuk.zbD(k4.class, k4Var);
    }

    private k4() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zbd", "zbe"});
        } else if (i11 == 3) {
            return new k4();
        } else {
            if (i11 == 4) {
                return new j4((i4) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
