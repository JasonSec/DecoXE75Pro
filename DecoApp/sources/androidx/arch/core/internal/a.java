package androidx.arch.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.arch.core.internal.b;
import java.util.HashMap;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class a<K, V> extends b<K, V> {

    /* renamed from: e  reason: collision with root package name */
    private HashMap<K, b.c<K, V>> f2304e = new HashMap<>();

    /* access modifiers changed from: protected */
    public b.c<K, V> c(K k10) {
        return this.f2304e.get(k10);
    }

    public boolean contains(K k10) {
        return this.f2304e.containsKey(k10);
    }

    public V k(@NonNull K k10, @NonNull V v10) {
        b.c c10 = c(k10);
        if (c10 != null) {
            return c10.f2310b;
        }
        this.f2304e.put(k10, i(k10, v10));
        return null;
    }

    public V m(@NonNull K k10) {
        V m10 = super.m(k10);
        this.f2304e.remove(k10);
        return m10;
    }

    public Map.Entry<K, V> n(K k10) {
        if (contains(k10)) {
            return this.f2304e.get(k10).f2312d;
        }
        return null;
    }
}
