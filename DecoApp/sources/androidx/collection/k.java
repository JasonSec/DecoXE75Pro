package androidx.collection;

import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

abstract class k<K, V> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    k<K, V>.defpackage.b f5459a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    k<K, V>.defpackage.c f5460b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    k<K, V>.e f5461c;

    final class a<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        final int f5462a;

        /* renamed from: b  reason: collision with root package name */
        int f5463b;

        /* renamed from: c  reason: collision with root package name */
        int f5464c;

        /* renamed from: d  reason: collision with root package name */
        boolean f5465d = false;

        a(int i10) {
            this.f5462a = i10;
            this.f5463b = k.this.d();
        }

        public boolean hasNext() {
            return this.f5464c < this.f5463b;
        }

        public T next() {
            if (hasNext()) {
                T b10 = k.this.b(this.f5464c, this.f5462a);
                this.f5464c++;
                this.f5465d = true;
                return b10;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            if (this.f5465d) {
                int i10 = this.f5464c - 1;
                this.f5464c = i10;
                this.f5463b--;
                this.f5465d = false;
                k.this.h(i10);
                return;
            }
            throw new IllegalStateException();
        }
    }

    final class b implements Set<Map.Entry<K, V>> {
        b() {
        }

        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int d10 = k.this.d();
            for (Map.Entry entry : collection) {
                k.this.g(entry.getKey(), entry.getValue());
            }
            return d10 != k.this.d();
        }

        /* renamed from: b */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        public void clear() {
            k.this.a();
        }

        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int e10 = k.this.e(entry.getKey());
            if (e10 < 0) {
                return false;
            }
            return g.c(k.this.b(e10, 1), entry.getValue());
        }

        public boolean containsAll(Collection<?> collection) {
            for (Object contains : collection) {
                if (!contains(contains)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            return k.k(this, obj);
        }

        public int hashCode() {
            int i10 = 0;
            for (int d10 = k.this.d() - 1; d10 >= 0; d10--) {
                Object b10 = k.this.b(d10, 0);
                Object b11 = k.this.b(d10, 1);
                i10 += (b10 == null ? 0 : b10.hashCode()) ^ (b11 == null ? 0 : b11.hashCode());
            }
            return i10;
        }

        public boolean isEmpty() {
            return k.this.d() == 0;
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        public int size() {
            return k.this.d();
        }

        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        public <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }
    }

    final class c implements Set<K> {
        c() {
        }

        public boolean add(K k10) {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        public void clear() {
            k.this.a();
        }

        public boolean contains(Object obj) {
            return k.this.e(obj) >= 0;
        }

        public boolean containsAll(Collection<?> collection) {
            return k.j(k.this.c(), collection);
        }

        public boolean equals(Object obj) {
            return k.k(this, obj);
        }

        public int hashCode() {
            int i10 = 0;
            for (int d10 = k.this.d() - 1; d10 >= 0; d10--) {
                Object b10 = k.this.b(d10, 0);
                i10 += b10 == null ? 0 : b10.hashCode();
            }
            return i10;
        }

        public boolean isEmpty() {
            return k.this.d() == 0;
        }

        public Iterator<K> iterator() {
            return new a(0);
        }

        public boolean remove(Object obj) {
            int e10 = k.this.e(obj);
            if (e10 < 0) {
                return false;
            }
            k.this.h(e10);
            return true;
        }

        public boolean removeAll(Collection<?> collection) {
            return k.o(k.this.c(), collection);
        }

        public boolean retainAll(Collection<?> collection) {
            return k.p(k.this.c(), collection);
        }

        public int size() {
            return k.this.d();
        }

        public Object[] toArray() {
            return k.this.q(0);
        }

        public <T> T[] toArray(T[] tArr) {
            return k.this.r(tArr, 0);
        }
    }

    final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        int f5469a;

        /* renamed from: b  reason: collision with root package name */
        int f5470b;

        /* renamed from: c  reason: collision with root package name */
        boolean f5471c = false;

        d() {
            this.f5469a = k.this.d() - 1;
            this.f5470b = -1;
        }

        /* renamed from: a */
        public Map.Entry<K, V> next() {
            if (hasNext()) {
                this.f5470b++;
                this.f5471c = true;
                return this;
            }
            throw new NoSuchElementException();
        }

        public boolean equals(Object obj) {
            if (!this.f5471c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            } else if (!(obj instanceof Map.Entry)) {
                return false;
            } else {
                Map.Entry entry = (Map.Entry) obj;
                return g.c(entry.getKey(), k.this.b(this.f5470b, 0)) && g.c(entry.getValue(), k.this.b(this.f5470b, 1));
            }
        }

        public K getKey() {
            if (this.f5471c) {
                return k.this.b(this.f5470b, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public V getValue() {
            if (this.f5471c) {
                return k.this.b(this.f5470b, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public boolean hasNext() {
            return this.f5470b < this.f5469a;
        }

        public int hashCode() {
            if (this.f5471c) {
                int i10 = 0;
                Object b10 = k.this.b(this.f5470b, 0);
                Object b11 = k.this.b(this.f5470b, 1);
                int hashCode = b10 == null ? 0 : b10.hashCode();
                if (b11 != null) {
                    i10 = b11.hashCode();
                }
                return hashCode ^ i10;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public void remove() {
            if (this.f5471c) {
                k.this.h(this.f5470b);
                this.f5470b--;
                this.f5469a--;
                this.f5471c = false;
                return;
            }
            throw new IllegalStateException();
        }

        public V setValue(V v10) {
            if (this.f5471c) {
                return k.this.i(this.f5470b, v10);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    final class e implements Collection<V> {
        e() {
        }

        public boolean add(V v10) {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        public void clear() {
            k.this.a();
        }

        public boolean contains(Object obj) {
            return k.this.f(obj) >= 0;
        }

        public boolean containsAll(Collection<?> collection) {
            for (Object contains : collection) {
                if (!contains(contains)) {
                    return false;
                }
            }
            return true;
        }

        public boolean isEmpty() {
            return k.this.d() == 0;
        }

        public Iterator<V> iterator() {
            return new a(1);
        }

        public boolean remove(Object obj) {
            int f10 = k.this.f(obj);
            if (f10 < 0) {
                return false;
            }
            k.this.h(f10);
            return true;
        }

        public boolean removeAll(Collection<?> collection) {
            int d10 = k.this.d();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < d10) {
                if (collection.contains(k.this.b(i10, 1))) {
                    k.this.h(i10);
                    i10--;
                    d10--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        public boolean retainAll(Collection<?> collection) {
            int d10 = k.this.d();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < d10) {
                if (!collection.contains(k.this.b(i10, 1))) {
                    k.this.h(i10);
                    i10--;
                    d10--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        public int size() {
            return k.this.d();
        }

        public Object[] toArray() {
            return k.this.q(1);
        }

        public <T> T[] toArray(T[] tArr) {
            return k.this.r(tArr, 1);
        }
    }

    k() {
    }

    public static <K, V> boolean j(Map<K, V> map, Collection<?> collection) {
        for (Object containsKey : collection) {
            if (!map.containsKey(containsKey)) {
                return false;
            }
        }
        return true;
    }

    public static <T> boolean k(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static <K, V> boolean o(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        for (Object remove : collection) {
            map.remove(remove);
        }
        return size != map.size();
    }

    public static <K, V> boolean p(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (!collection.contains(it2.next())) {
                it2.remove();
            }
        }
        return size != map.size();
    }

    /* access modifiers changed from: protected */
    public abstract void a();

    /* access modifiers changed from: protected */
    public abstract Object b(int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract Map<K, V> c();

    /* access modifiers changed from: protected */
    public abstract int d();

    /* access modifiers changed from: protected */
    public abstract int e(Object obj);

    /* access modifiers changed from: protected */
    public abstract int f(Object obj);

    /* access modifiers changed from: protected */
    public abstract void g(K k10, V v10);

    /* access modifiers changed from: protected */
    public abstract void h(int i10);

    /* access modifiers changed from: protected */
    public abstract V i(int i10, V v10);

    public Set<Map.Entry<K, V>> l() {
        if (this.f5459a == null) {
            this.f5459a = new b();
        }
        return this.f5459a;
    }

    public Set<K> m() {
        if (this.f5460b == null) {
            this.f5460b = new c();
        }
        return this.f5460b;
    }

    public Collection<V> n() {
        if (this.f5461c == null) {
            this.f5461c = new e();
        }
        return this.f5461c;
    }

    public Object[] q(int i10) {
        int d10 = d();
        Object[] objArr = new Object[d10];
        for (int i11 = 0; i11 < d10; i11++) {
            objArr[i11] = b(i11, i10);
        }
        return objArr;
    }

    public <T> T[] r(T[] tArr, int i10) {
        int d10 = d();
        if (tArr.length < d10) {
            tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), d10);
        }
        for (int i11 = 0; i11 < d10; i11++) {
            tArr[i11] = b(i11, i10);
        }
        if (tArr.length > d10) {
            tArr[d10] = null;
        }
        return tArr;
    }
}
