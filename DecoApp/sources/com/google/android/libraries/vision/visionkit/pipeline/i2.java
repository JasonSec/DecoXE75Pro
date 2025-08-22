package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbcw;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbgp;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbjh;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class i2 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final i2 zbb;
    private int zbd;
    private zbgp zbe;
    private zbut zbf = zbuk.zby();
    private zbut zbg = zbuk.zby();

    static {
        i2 i2Var = new i2();
        zbb = i2Var;
        zbuk.zbD(i2.class, i2Var);
    }

    private i2() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003\u001b", new Object[]{"zbd", "zbe", "zbf", zbjh.class, "zbg", zbcw.class});
        } else if (i11 == 3) {
            return new i2();
        } else {
            if (i11 == 4) {
                return new h2((g2) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
