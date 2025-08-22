package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbajk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class y4 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final y4 zbb;
    private int zbd;
    private zbajk zbe;
    private String zbf = "";
    private boolean zbg;
    private k3 zbh;

    static {
        y4 y4Var = new y4();
        zbb = y4Var;
        zbuk.zbD(y4.class, y4Var);
    }

    private y4() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004ဉ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new y4();
        } else {
            if (i11 == 4) {
                return new x4((w4) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
