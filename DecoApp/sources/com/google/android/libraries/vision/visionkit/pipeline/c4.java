package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class c4 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final c4 zbb;
    private zbut zbd = zbuk.zby();

    static {
        c4 c4Var = new c4();
        zbb = c4Var;
        zbuk.zbD(c4.class, c4Var);
    }

    private c4() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", b4.class});
        } else if (i11 == 3) {
            return new c4();
        } else {
            if (i11 == 4) {
                return new z3((y3) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
