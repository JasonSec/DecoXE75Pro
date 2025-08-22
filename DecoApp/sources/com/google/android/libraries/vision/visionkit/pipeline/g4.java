package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class g4 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final g4 zbb;
    private int zbd;
    private int zbe = 1;
    private boolean zbf;

    static {
        g4 g4Var = new g4();
        zbb = g4Var;
        zbuk.zbD(g4.class, g4Var);
    }

    private g4() {
    }

    public static e4 a() {
        return (e4) zbb.zbq();
    }

    static /* synthetic */ void c(g4 g4Var, int i10) {
        g4Var.zbe = 1;
        g4Var.zbd = 1 | g4Var.zbd;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001", new Object[]{"zbd", "zbe", l4.f16141a, "zbf"});
        } else if (i11 == 3) {
            return new g4();
        } else {
            if (i11 == 4) {
                return new e4((d4) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
