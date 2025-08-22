package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

final class zzes implements Iterator {
    private final Iterator zza;

    public zzes(Iterator it2) {
        this.zza = it2;
    }

    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        return entry.getValue() instanceof zzet ? new zzer(entry, (zzeq) null) : entry;
    }

    public final void remove() {
        this.zza.remove();
    }
}
