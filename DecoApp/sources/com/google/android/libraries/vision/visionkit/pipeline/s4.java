package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbajk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class s4 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final s4 zbb;
    private int zbd;
    private zbajk zbe;
    private String zbf = "";
    private int zbg;
    private boolean zbh;
    private int zbi;

    static {
        s4 s4Var = new s4();
        zbb = s4Var;
        zbuk.zbD(s4.class, s4Var);
    }

    private s4() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004ဇ\u0003\u0005ဌ\u0004", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", r4.f16154a});
        } else if (i11 == 3) {
            return new s4();
        } else {
            if (i11 == 4) {
                return new q4((p4) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
