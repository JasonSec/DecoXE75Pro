package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class p1 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final p1 zbb;
    private int zbd;
    private int zbe = 0;
    private Object zbf;
    private String zbg = "";

    static {
        p1 p1Var = new p1();
        zbb = p1Var;
        zbuk.zbD(p1.class, p1Var);
    }

    private p1() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u00025\u0000\u0003<\u0000", new Object[]{"zbf", "zbe", "zbd", "zbg", o1.class});
        } else if (i11 == 3) {
            return new p1();
        } else {
            if (i11 == 4) {
                return new k1((i1) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
