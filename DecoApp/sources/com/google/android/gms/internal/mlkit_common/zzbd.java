package com.google.android.gms.internal.mlkit_common;

import java.util.Iterator;
import java.util.Set;

public final class zzbd {
    static int zza(Set set) {
        Iterator it2 = set.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            i10 += next != null ? next.hashCode() : 0;
        }
        return i10;
    }
}
