package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class zbtu {
    static final zbtu zba = new zbtu(true);
    public static final /* synthetic */ int zbb = 0;
    private static volatile boolean zbc = false;
    private static volatile zbtu zbd;
    private final Map zbe;

    zbtu() {
        this.zbe = new HashMap();
    }

    zbtu(boolean z10) {
        this.zbe = Collections.emptyMap();
    }

    public static zbtu zba() {
        return zba;
    }

    public static zbtu zbb() {
        zbtu zbtu = zbd;
        if (zbtu != null) {
            return zbtu;
        }
        synchronized (zbtu.class) {
            zbtu zbtu2 = zbd;
            if (zbtu2 != null) {
                return zbtu2;
            }
            zbtu zbb2 = zbuc.zbb(zbtu.class);
            zbd = zbb2;
            return zbb2;
        }
    }

    public final zbui zbc(zbvx zbvx, int i10) {
        return (zbui) this.zbe.get(new zbtt(zbvx, i10));
    }
}
