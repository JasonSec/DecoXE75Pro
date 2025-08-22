package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class y2 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final y2 zbb;
    private int zbd;
    private q1 zbe;
    private u zbf;
    private h zbg;
    private c4 zbh;
    private boolean zbi;
    private x zbj;
    private t1 zbk;
    private h1 zbl;

    static {
        y2 y2Var = new y2();
        zbb = y2Var;
        zbuk.zbD(y2.class, y2Var);
    }

    private y2() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\b\u0000\u0001\u0001\t\b\u0000\u0000\u0000\u0001ဉ\u0001\u0003ဉ\u0005\u0004ဉ\u0000\u0005ဉ\u0002\u0006ဉ\u0003\u0007ဇ\u0004\bဉ\u0006\tဉ\u0007", new Object[]{"zbd", "zbf", "zbj", "zbe", "zbg", "zbh", "zbi", "zbk", "zbl"});
        } else if (i11 == 3) {
            return new y2();
        } else {
            if (i11 == 4) {
                return new x2((w2) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
