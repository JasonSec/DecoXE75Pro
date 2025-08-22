package dagger.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

abstract class a<K, V, V2> implements e<Map<K, V2>> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Map<K, sl.a<V>> f80255a;

    /* renamed from: dagger.internal.a$a  reason: collision with other inner class name */
    public static abstract class C0536a<K, V, V2> {

        /* renamed from: a  reason: collision with root package name */
        final LinkedHashMap<K, sl.a<V>> f80256a;

        C0536a(int i10) {
            this.f80256a = b.d(i10);
        }

        /* access modifiers changed from: package-private */
        public C0536a<K, V, V2> a(K k10, sl.a<V> aVar) {
            this.f80256a.put(j.c(k10, "key"), j.c(aVar, "provider"));
            return this;
        }

        /* access modifiers changed from: package-private */
        public C0536a<K, V, V2> b(sl.a<Map<K, V2>> aVar) {
            if (aVar instanceof c) {
                return b(((c) aVar).a());
            }
            this.f80256a.putAll(((a) aVar).f80255a);
            return this;
        }
    }

    a(Map<K, sl.a<V>> map) {
        this.f80255a = Collections.unmodifiableMap(map);
    }

    /* access modifiers changed from: package-private */
    public final Map<K, sl.a<V>> b() {
        return this.f80255a;
    }
}
