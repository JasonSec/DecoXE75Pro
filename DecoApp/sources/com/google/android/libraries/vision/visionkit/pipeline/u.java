package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class u extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final u zbb;
    private zbut zbd = zbuk.zby();

    static {
        u uVar = new u();
        zbb = uVar;
        zbuk.zbD(u.class, uVar);
    }

    private u() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", r.class});
        } else if (i11 == 3) {
            return new u();
        } else {
            if (i11 == 4) {
                return new p((o) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
