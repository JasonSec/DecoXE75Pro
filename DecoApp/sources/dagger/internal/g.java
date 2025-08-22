package dagger.internal;

import java.util.Collections;
import java.util.Map;

public final class g<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<K, V> f80265a;

    private g(int i10) {
        this.f80265a = b.d(i10);
    }

    public static <K, V> g<K, V> b(int i10) {
        return new g<>(i10);
    }

    public Map<K, V> a() {
        return this.f80265a.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f80265a);
    }

    public g<K, V> c(K k10, V v10) {
        this.f80265a.put(k10, v10);
        return this;
    }

    public g<K, V> d(Map<K, V> map) {
        this.f80265a.putAll(map);
        return this;
    }
}
