package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbef;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbei;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbel;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class k0 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final k0 zbb;
    private int zbd;
    private zbef zbe;
    private zbel zbf;
    private zbei zbg;

    static {
        k0 k0Var = new k0();
        zbb = k0Var;
        zbuk.zbD(k0.class, k0Var);
    }

    private k0() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0004ဉ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new k0();
        } else {
            if (i11 == 4) {
                return new j0((i0) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
