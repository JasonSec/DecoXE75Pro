package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class v2 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final v2 zbb;
    private zbut zbd = zbuk.zby();

    static {
        v2 v2Var = new v2();
        zbb = v2Var;
        zbuk.zbD(v2.class, v2Var);
    }

    private v2() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", u2.class});
        } else if (i11 == 3) {
            return new v2();
        } else {
            if (i11 == 4) {
                return new s2((r2) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
