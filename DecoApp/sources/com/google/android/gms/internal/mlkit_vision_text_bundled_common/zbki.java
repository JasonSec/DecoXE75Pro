package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.Iterator;
import javax.annotation.CheckForNull;

public final class zbki {
    private final String zba = "\n";

    private zbki(String str) {
    }

    public static zbki zba(String str) {
        return new zbki("\n");
    }

    static final CharSequence zbc(@CheckForNull Object obj) {
        obj.getClass();
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final String zbb(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        StringBuilder sb2 = new StringBuilder();
        try {
            if (it2.hasNext()) {
                CharSequence zbc = zbc(it2.next());
                while (true) {
                    sb2.append(zbc);
                    if (!it2.hasNext()) {
                        break;
                    }
                    sb2.append(this.zba);
                    zbc = zbc(it2.next());
                }
            }
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
