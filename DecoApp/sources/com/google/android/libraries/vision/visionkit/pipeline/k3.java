package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class k3 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final k3 zbb;
    private int zbd;
    private j3 zbe;

    static {
        k3 k3Var = new k3();
        zbb = k3Var;
        zbuk.zbD(k3.class, k3Var);
    }

    private k3() {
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
            return new k3();
        } else {
            if (i11 == 4) {
                return new h3((g3) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
