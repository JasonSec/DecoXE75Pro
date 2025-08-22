package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbe;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbmm;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class x3 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final x3 zbb;
    private int zbd;
    private String zbe = "";
    private zbut zbf = zbuk.zby();
    private zbut zbg = zbuk.zby();
    private zbut zbh = zbuk.zby();
    private zbbe zbi;
    private zbmm zbj;

    static {
        x3 x3Var = new x3();
        zbb = x3Var;
        zbuk.zbD(x3.class, x3Var);
    }

    private x3() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0003\u0000\u0001ဈ\u0000\u0002\u001a\u0003ဉ\u0001\u0004\u001a\u0005ဉ\u0002\u0006\u001a", new Object[]{"zbd", "zbe", "zbf", "zbi", "zbh", "zbj", "zbg"});
        } else if (i11 == 3) {
            return new x3();
        } else {
            if (i11 == 4) {
                return new w3((v3) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
