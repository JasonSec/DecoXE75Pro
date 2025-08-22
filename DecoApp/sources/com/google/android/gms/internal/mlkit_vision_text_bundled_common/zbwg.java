package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

final class zbwg {
    private static final zbwg zba = new zbwg();
    private final zbwk zbb = new zbvo();
    private final ConcurrentMap zbc = new ConcurrentHashMap();

    private zbwg() {
    }

    public static zbwg zba() {
        return zba;
    }

    public final zbwj zbb(Class cls) {
        zbuu.zbc(cls, "messageType");
        zbwj zbwj = (zbwj) this.zbc.get(cls);
        if (zbwj == null) {
            zbwj = this.zbb.zba(cls);
            zbuu.zbc(cls, "messageType");
            zbuu.zbc(zbwj, "schema");
            zbwj zbwj2 = (zbwj) this.zbc.putIfAbsent(cls, zbwj);
            return zbwj2 == null ? zbwj : zbwj2;
        }
    }
}
