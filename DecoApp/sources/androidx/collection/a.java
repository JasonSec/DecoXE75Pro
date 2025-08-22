package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class a<K, V> extends l<K, V> implements Map<K, V> {
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    k<K, V> f5422m;

    /* renamed from: androidx.collection.a$a  reason: collision with other inner class name */
    class C0042a extends k<K, V> {
        C0042a() {
        }

        /* access modifiers changed from: protected */
        public void a() {
            a.this.clear();
        }

        /* access modifiers changed from: protected */
        public Object b(int i10, int i11) {
            return a.this.f5484b[(i10 << 1) + i11];
        }

        /* access modifiers changed from: protected */
        public Map<K, V> c() {
            return a.this;
        }

        /* access modifiers changed from: protected */
        public int d() {
            return a.this.f5485c;
        }

        /* access modifiers changed from: protected */
        public int e(Object obj) {
            return a.this.h(obj);
        }

        /* access modifiers changed from: protected */
        public int f(Object obj) {
            return a.this.k(obj);
        }

        /* access modifiers changed from: protected */
        public void g(K k10, V v10) {
            a.this.put(k10, v10);
        }

        /* access modifiers changed from: protected */
        public void h(int i10) {
            a.this.n(i10);
        }

        /* access modifiers changed from: protected */
        public V i(int i10, V v10) {
            return a.this.o(i10, v10);
        }
    }

    public a() {
    }

    public a(int i10) {
        super(i10);
    }

    public a(l lVar) {
        super(lVar);
    }

    private k<K, V> r() {
        if (this.f5422m == null) {
            this.f5422m = new C0042a();
        }
        return this.f5422m;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return r().l();
    }

    public Set<K> keySet() {
        return r().m();
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        e(this.f5485c + map.size());
        for (Map.Entry next : map.entrySet()) {
            put(next.getKey(), next.getValue());
        }
    }

    public boolean q(@NonNull Collection<?> collection) {
        return k.j(this, collection);
    }

    public boolean s(@NonNull Collection<?> collection) {
        return k.o(this, collection);
    }

    public boolean t(@NonNull Collection<?> collection) {
        return k.p(this, collection);
    }

    public Collection<V> values() {
        return r().n();
    }
}
