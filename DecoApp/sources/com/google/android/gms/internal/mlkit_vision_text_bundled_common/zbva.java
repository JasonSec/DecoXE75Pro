package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Iterator;
import java.util.Map;

final class zbva implements Iterator {
    private final Iterator zba;

    public zbva(Iterator it2) {
        this.zba = it2;
    }

    public final boolean hasNext() {
        return this.zba.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zba.next();
        return entry.getValue() instanceof zbvb ? new zbuz(entry, (zbuy) null) : entry;
    }

    public final void remove() {
        this.zba.remove();
    }
}
