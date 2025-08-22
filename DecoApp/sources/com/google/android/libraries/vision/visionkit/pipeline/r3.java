package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class r3 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final r3 zbb;
    private int zbd = 0;
    private Object zbe;

    static {
        r3 r3Var = new r3();
        zbb = r3Var;
        zbuk.zbD(r3.class, r3Var);
    }

    private r3() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zbe", "zbd", e0.class, y0.class});
        } else if (i11 == 3) {
            return new r3();
        } else {
            if (i11 == 4) {
                return new q3((p3) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
