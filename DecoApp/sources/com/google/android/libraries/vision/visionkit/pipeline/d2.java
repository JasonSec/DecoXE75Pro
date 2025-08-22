package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class d2 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final d2 zbb;
    private int zbd;
    private boolean zbe;
    private String zbf = "";

    static {
        d2 d2Var = new d2();
        zbb = d2Var;
        zbuk.zbD(d2.class, d2Var);
    }

    private d2() {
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
            return new d2();
        } else {
            if (i11 == 4) {
                return new c1((b0) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
