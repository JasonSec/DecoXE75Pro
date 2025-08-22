package com.google.mlkit.vision.text.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabn;
import java.util.Iterator;
import java.util.List;

final class i {
    static String a(List list) {
        Iterator it2 = list.iterator();
        float f10 = 0.0f;
        String str = "und";
        while (it2.hasNext()) {
            zbabn zbabn = (zbabn) it2.next();
            if (f10 < zbabn.zbc()) {
                f10 = zbabn.zbc();
                str = zbabn.zbf();
            }
        }
        return str;
    }
}
