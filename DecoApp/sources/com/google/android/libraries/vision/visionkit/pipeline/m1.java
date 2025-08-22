package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class m1 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final m1 zbb;
    private int zbd;
    private long zbe;
    private long zbf;

    static {
        m1 m1Var = new m1();
        zbb = m1Var;
        zbuk.zbD(m1.class, m1Var);
    }

    private m1() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new m1();
        } else {
            if (i11 == 4) {
                return new l1((i1) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
