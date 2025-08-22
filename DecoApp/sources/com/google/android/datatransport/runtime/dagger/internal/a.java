package com.google.android.datatransport.runtime.dagger.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

abstract class a<K, V, V2> implements e<Map<K, V2>> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Map<K, sl.a<V>> f21134a;

    /* renamed from: com.google.android.datatransport.runtime.dagger.internal.a$a  reason: collision with other inner class name */
    public static abstract class C0241a<K, V, V2> {

        /* renamed from: a  reason: collision with root package name */
        final LinkedHashMap<K, sl.a<V>> f21135a;

        C0241a(int i10) {
            this.f21135a = b.d(i10);
        }

        /* access modifiers changed from: package-private */
        public C0241a<K, V, V2> a(K k10, sl.a<V> aVar) {
            this.f21135a.put(k.c(k10, "key"), k.c(aVar, "provider"));
            return this;
        }

        /* access modifiers changed from: package-private */
        public C0241a<K, V, V2> b(sl.a<Map<K, V2>> aVar) {
            if (aVar instanceof c) {
                return b(((c) aVar).a());
            }
            this.f21135a.putAll(((a) aVar).f21134a);
            return this;
        }
    }

    a(Map<K, sl.a<V>> map) {
        this.f21134a = Collections.unmodifiableMap(map);
    }

    /* access modifiers changed from: package-private */
    public final Map<K, sl.a<V>> b() {
        return this.f21134a;
    }
}
