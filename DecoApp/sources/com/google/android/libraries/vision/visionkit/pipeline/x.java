package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class x extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final x zbb;
    private int zbd;
    private int zbe;

    static {
        x xVar = new x();
        zbb = xVar;
        zbuk.zbD(x.class, xVar);
    }

    private x() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zbd", "zbe"});
        } else if (i11 == 3) {
            return new x();
        } else {
            if (i11 == 4) {
                return new w((v) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
