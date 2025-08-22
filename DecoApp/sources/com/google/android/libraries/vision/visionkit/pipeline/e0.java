package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class e0 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final e0 zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private long zbf;

    static {
        e0 e0Var = new e0();
        zbb = e0Var;
        zbuk.zbD(e0.class, e0Var);
    }

    private e0() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဂ\u0000", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new e0();
        } else {
            if (i11 == 4) {
                return new d0((c0) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
