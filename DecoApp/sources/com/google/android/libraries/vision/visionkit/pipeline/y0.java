package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class y0 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final y0 zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private long zbf;

    static {
        y0 y0Var = new y0();
        zbb = y0Var;
        zbuk.zbD(y0.class, y0Var);
    }

    private y0() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဂ\u0000", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new y0();
        } else {
            if (i11 == 4) {
                return new x0((w0) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
