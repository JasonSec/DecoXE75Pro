package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbaeb;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class a0 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final a0 zbb;
    private int zbd = 0;
    private Object zbe;
    private zbut zbf = zbuk.zby();
    private byte zbg = 2;

    static {
        a0 a0Var = new a0();
        zbb = a0Var;
        zbuk.zbD(a0.class, a0Var);
    }

    private a0() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0001\u0000\u0001\u0003\u0002\u0000\u0001\u0001\u0001:\u0000\u0003Л", new Object[]{"zbe", "zbd", "zbf", zbaeb.class});
        } else if (i11 == 3) {
            return new a0();
        } else {
            if (i11 == 4) {
                return new z((y) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbg = b10;
            return null;
        }
    }
}
