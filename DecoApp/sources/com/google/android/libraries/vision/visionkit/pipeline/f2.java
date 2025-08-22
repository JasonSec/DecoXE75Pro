package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class f2 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final f2 zbb;
    private int zbd;
    private int zbe = 1;
    private int zbf = 5;

    static {
        f2 f2Var = new f2();
        zbb = f2Var;
        zbuk.zbD(f2.class, f2Var);
    }

    private f2() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002င\u0001", new Object[]{"zbd", "zbe", e2.f16115a, "zbf"});
        } else if (i11 == 3) {
            return new f2();
        } else {
            if (i11 == 4) {
                return new c2((b2) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
