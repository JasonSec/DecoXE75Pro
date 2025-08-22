package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.internal.a;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class h<K, V> extends a<K, V, V> {

    /* renamed from: b  reason: collision with root package name */
    private static final sl.a<Map<Object, Object>> f21145b = f.a(Collections.emptyMap());

    public static final class b<K, V> extends a.C0241a<K, V, V> {
        private b(int i10) {
            super(i10);
        }

        public h<K, V> c() {
            return new h<>(this.f21135a);
        }

        /* renamed from: d */
        public b<K, V> a(K k10, sl.a<V> aVar) {
            super.a(k10, aVar);
            return this;
        }

        /* renamed from: e */
        public b<K, V> b(sl.a<Map<K, V>> aVar) {
            super.b(aVar);
            return this;
        }
    }

    private h(Map<K, sl.a<V>> map) {
        super(map);
    }

    public static <K, V> b<K, V> c(int i10) {
        return new b<>(i10);
    }

    public static <K, V> sl.a<Map<K, V>> d() {
        return f21145b;
    }

    /* renamed from: e */
    public Map<K, V> get() {
        LinkedHashMap d10 = b.d(b().size());
        for (Map.Entry entry : b().entrySet()) {
            d10.put(entry.getKey(), ((sl.a) entry.getValue()).get());
        }
        return Collections.unmodifiableMap(d10);
    }
}
