package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class t1 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final t1 zbb;
    private int zbd;
    private boolean zbe;
    private String zbf = "";

    static {
        t1 t1Var = new t1();
        zbb = t1Var;
        zbuk.zbD(t1.class, t1Var);
    }

    private t1() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဈ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new t1();
        } else {
            if (i11 == 4) {
                return new s1((r1) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
