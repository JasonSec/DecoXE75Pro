package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbajk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class v4 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final v4 zbb;
    private int zbd;
    private zbajk zbe;
    private String zbf = "";
    private int zbg;
    private int zbh = 93;

    static {
        v4 v4Var = new v4();
        zbb = v4Var;
        zbuk.zbD(v4.class, v4Var);
    }

    private v4() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new v4();
        } else {
            if (i11 == 4) {
                return new u4((t4) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
