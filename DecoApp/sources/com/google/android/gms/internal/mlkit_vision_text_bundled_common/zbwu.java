package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

final class zbwu extends AbstractSet {
    final /* synthetic */ zbww zba;

    /* synthetic */ zbwu(zbww zbww, zbwt zbwt) {
        this.zba = zbww;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        if (contains(entry)) {
            return false;
        }
        this.zba.put((Comparable) entry.getKey(), entry.getValue());
        return true;
    }

    public final void clear() {
        this.zba.clear();
    }

    public final boolean contains(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.zba.get(entry.getKey());
        Object value = entry.getValue();
        if (obj2 == value) {
            return true;
        }
        if (obj2 != null) {
            return obj2.equals(value);
        }
        return false;
    }

    public final Iterator iterator() {
        return new zbws(this.zba, (zbwr) null);
    }

    public final boolean remove(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        if (!contains(entry)) {
            return false;
        }
        this.zba.remove(entry.getKey());
        return true;
    }

    public final int size() {
        return this.zba.size();
    }
}
