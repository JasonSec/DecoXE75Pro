package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.internal.a;
import java.util.Map;

public final class i<K, V> extends a<K, V, sl.a<V>> implements q2.a<Map<K, sl.a<V>>> {

    public static final class b<K, V> extends a.C0241a<K, V, sl.a<V>> {
        private b(int i10) {
            super(i10);
        }

        public i<K, V> c() {
            return new i<>(this.f21135a);
        }

        /* renamed from: d */
        public b<K, V> a(K k10, sl.a<V> aVar) {
            super.a(k10, aVar);
            return this;
        }

        /* renamed from: e */
        public b<K, V> b(sl.a<Map<K, sl.a<V>>> aVar) {
            super.b(aVar);
            return this;
        }
    }

    private i(Map<K, sl.a<V>> map) {
        super(map);
    }

    public static <K, V> b<K, V> c(int i10) {
        return new b<>(i10);
    }

    /* renamed from: d */
    public Map<K, sl.a<V>> get() {
        return b();
    }
}
