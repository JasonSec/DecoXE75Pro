package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class r extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final r zbb;
    private int zbd;
    private String zbe = "";
    private zbut zbf = zbuk.zby();
    private zbut zbg = zbuk.zby();
    private long zbh;

    static {
        r rVar = new r();
        zbb = rVar;
        zbuk.zbD(r.class, rVar);
    }

    private r() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001a\u0003\u001b\u0004ဂ\u0001", new Object[]{"zbd", "zbe", "zbf", "zbg", t.class, "zbh"});
        } else if (i11 == 3) {
            return new r();
        } else {
            if (i11 == 4) {
                return new q((o) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
