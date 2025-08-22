package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbaja;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbq;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbiy;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class o4 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final o4 zbb;
    private int zbd;
    private int zbe = 0;
    private Object zbf;
    private zbiy zbg;

    static {
        o4 o4Var = new o4();
        zbb = o4Var;
        zbuk.zbD(o4.class, o4Var);
    }

    private o4() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zbf", "zbe", "zbd", "zbg", zbbq.class, zbaja.class});
        } else if (i11 == 3) {
            return new o4();
        } else {
            if (i11 == 4) {
                return new n4((m4) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
