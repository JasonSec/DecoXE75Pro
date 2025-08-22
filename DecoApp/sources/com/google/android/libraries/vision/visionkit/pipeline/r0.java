package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbdg;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class r0 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final r0 zbb;
    private int zbd;
    private int zbe;
    private zbdg zbf;
    private v4 zbg;

    static {
        r0 r0Var = new r0();
        zbb = r0Var;
        zbuk.zbD(r0.class, r0Var);
    }

    private r0() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zbd", "zbe", q0.f16151a, "zbf", "zbg"});
        } else if (i11 == 3) {
            return new r0();
        } else {
            if (i11 == 4) {
                return new p0((o0) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
