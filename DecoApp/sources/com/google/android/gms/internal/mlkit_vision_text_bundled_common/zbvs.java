package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Map;

final class zbvs {
    zbvs() {
    }

    public static final int zba(int i10, Object obj, Object obj2) {
        zbvr zbvr = (zbvr) obj;
        zbvq zbvq = (zbvq) obj2;
        int i11 = 0;
        if (!zbvr.isEmpty()) {
            for (Map.Entry entry : zbvr.entrySet()) {
                i11 += zbvq.zba(i10, entry.getKey(), entry.getValue());
            }
        }
        return i11;
    }

    public static final Object zbb(Object obj, Object obj2) {
        zbvr zbvr = (zbvr) obj;
        zbvr zbvr2 = (zbvr) obj2;
        if (!zbvr2.isEmpty()) {
            if (!zbvr.zbe()) {
                zbvr = zbvr.zbb();
            }
            zbvr.zbd(zbvr2);
        }
        return zbvr;
    }
}
