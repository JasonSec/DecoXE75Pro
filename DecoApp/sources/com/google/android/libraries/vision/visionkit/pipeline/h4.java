package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class h4 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final h4 zbb;
    private int zbd;
    private int zbe;
    private f2 zbf;

    static {
        h4 h4Var = new h4();
        zbb = h4Var;
        zbuk.zbD(h4.class, h4Var);
    }

    private h4() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zbd", "zbe", l4.f16141a, "zbf"});
        } else if (i11 == 3) {
            return new h4();
        } else {
            if (i11 == 4) {
                return new f4((e3) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
