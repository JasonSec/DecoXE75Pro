package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class k extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final k zbb;
    private int zbd;
    private String zbe = "";
    private int zbf;

    static {
        k kVar = new k();
        zbb = kVar;
        zbuk.zbD(k.class, kVar);
    }

    private k() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new k();
        } else {
            if (i11 == 4) {
                return new j((i) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
