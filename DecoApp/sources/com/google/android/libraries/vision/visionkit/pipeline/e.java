package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class e extends zbuk<e, d> implements zbvy {
    /* access modifiers changed from: private */
    public static final e zbb;
    private int zbd;
    private zbut zbe = zbuk.zby();
    private String zbf = "";

    static {
        e eVar = new e();
        zbb = eVar;
        zbuk.zbD(e.class, eVar);
    }

    private e() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000", new Object[]{"zbd", "zbe", k.class, "zbf"});
        } else if (i11 == 3) {
            return new e();
        } else {
            if (i11 == 4) {
                return new d((c) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
