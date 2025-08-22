package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class h extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final h zbb;
    private int zbd;
    private long zbe;
    private float zbf = 0.5f;

    static {
        h hVar = new h();
        zbb = hVar;
        zbuk.zbD(h.class, hVar);
    }

    private h() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        } else if (i11 == 3) {
            return new h();
        } else {
            if (i11 == 4) {
                return new g((f) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
