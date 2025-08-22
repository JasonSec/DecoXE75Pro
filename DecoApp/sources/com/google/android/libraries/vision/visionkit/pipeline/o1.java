package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class o1 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final o1 zbb;
    private zbut zbd = zbuk.zby();

    static {
        o1 o1Var = new o1();
        zbb = o1Var;
        zbuk.zbD(o1.class, o1Var);
    }

    private o1() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", m1.class});
        } else if (i11 == 3) {
            return new o1();
        } else {
            if (i11 == 4) {
                return new n1((i1) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
