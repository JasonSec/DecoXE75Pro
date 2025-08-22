package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Map;

final class zbuz implements Map.Entry {
    private final Map.Entry zba;

    /* synthetic */ zbuz(Map.Entry entry, zbuy zbuy) {
        this.zba = entry;
    }

    public final Object getKey() {
        return this.zba.getKey();
    }

    public final Object getValue() {
        if (((zbvb) this.zba.getValue()) == null) {
            return null;
        }
        throw null;
    }

    public final Object setValue(Object obj) {
        if (obj instanceof zbvx) {
            return ((zbvb) this.zba.getValue()).zbc((zbvx) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    public final zbvb zba() {
        return (zbvb) this.zba.getValue();
    }
}
