package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class x1 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final x1 zbb;
    private int zbd;
    private int zbe;
    private int zbf = 2;
    private String zbg = "";

    static {
        x1 x1Var = new x1();
        zbb = x1Var;
        zbuk.zbD(x1.class, x1Var);
    }

    private x1() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002င\u0001\u0003ဈ\u0002", new Object[]{"zbd", "zbe", w1.f16163a, "zbf", "zbg"});
        } else if (i11 == 3) {
            return new x1();
        } else {
            if (i11 == 4) {
                return new v1((u1) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
