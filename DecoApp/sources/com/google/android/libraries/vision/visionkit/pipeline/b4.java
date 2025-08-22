package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class b4 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final b4 zbb;
    private int zbd;
    private String zbe = "";
    private zbut zbf = zbuk.zby();
    private boolean zbg;

    static {
        b4 b4Var = new b4();
        zbb = b4Var;
        zbuk.zbD(b4.class, b4Var);
    }

    private b4() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001a\u0003ဇ\u0001", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        } else if (i11 == 3) {
            return new b4();
        } else {
            if (i11 == 4) {
                return new a4((y3) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
