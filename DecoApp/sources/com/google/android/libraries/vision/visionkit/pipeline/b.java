package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbiy;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class b extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final b zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private int zbf;
    private zbut zbg = zbuk.zby();

    static {
        b bVar = new b();
        zbb = bVar;
        zbuk.zbD(b.class, bVar);
    }

    private b() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002င\u0000\u0003\u001a", new Object[]{"zbd", "zbe", zbiy.class, "zbf", "zbg"});
        } else if (i11 == 3) {
            return new b();
        } else {
            if (i11 == 4) {
                return new a5((z4) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
