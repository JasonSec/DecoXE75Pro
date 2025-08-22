package androidx.arch.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a  reason: collision with root package name */
    c<K, V> f2305a;

    /* renamed from: b  reason: collision with root package name */
    private c<K, V> f2306b;

    /* renamed from: c  reason: collision with root package name */
    private WeakHashMap<f<K, V>, Boolean> f2307c = new WeakHashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private int f2308d = 0;

    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        /* access modifiers changed from: package-private */
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f2312d;
        }

        /* access modifiers changed from: package-private */
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f2311c;
        }
    }

    /* renamed from: androidx.arch.core.internal.b$b  reason: collision with other inner class name */
    private static class C0020b<K, V> extends e<K, V> {
        C0020b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        /* access modifiers changed from: package-private */
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f2311c;
        }

        /* access modifiers changed from: package-private */
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f2312d;
        }
    }

    static class c<K, V> implements Map.Entry<K, V> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final K f2309a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        final V f2310b;

        /* renamed from: c  reason: collision with root package name */
        c<K, V> f2311c;

        /* renamed from: d  reason: collision with root package name */
        c<K, V> f2312d;

        c(@NonNull K k10, @NonNull V v10) {
            this.f2309a = k10;
            this.f2310b = v10;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f2309a.equals(cVar.f2309a) && this.f2310b.equals(cVar.f2310b);
        }

        @NonNull
        public K getKey() {
            return this.f2309a;
        }

        @NonNull
        public V getValue() {
            return this.f2310b;
        }

        public int hashCode() {
            return this.f2309a.hashCode() ^ this.f2310b.hashCode();
        }

        public V setValue(V v10) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f2309a + "=" + this.f2310b;
        }
    }

    private class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private c<K, V> f2313a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f2314b = true;

        d() {
        }

        public void a(@NonNull c<K, V> cVar) {
            c<K, V> cVar2 = this.f2313a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f2312d;
                this.f2313a = cVar3;
                this.f2314b = cVar3 == null;
            }
        }

        /* renamed from: b */
        public Map.Entry<K, V> next() {
            c<K, V> cVar;
            if (this.f2314b) {
                this.f2314b = false;
                cVar = b.this.f2305a;
            } else {
                c<K, V> cVar2 = this.f2313a;
                cVar = cVar2 != null ? cVar2.f2311c : null;
            }
            this.f2313a = cVar;
            return this.f2313a;
        }

        public boolean hasNext() {
            if (this.f2314b) {
                return b.this.f2305a != null;
            }
            c<K, V> cVar = this.f2313a;
            return (cVar == null || cVar.f2311c == null) ? false : true;
        }
    }

    private static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* renamed from: a  reason: collision with root package name */
        c<K, V> f2316a;

        /* renamed from: b  reason: collision with root package name */
        c<K, V> f2317b;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f2316a = cVar2;
            this.f2317b = cVar;
        }

        private c<K, V> e() {
            c<K, V> cVar = this.f2317b;
            c<K, V> cVar2 = this.f2316a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        public void a(@NonNull c<K, V> cVar) {
            if (this.f2316a == cVar && cVar == this.f2317b) {
                this.f2317b = null;
                this.f2316a = null;
            }
            c<K, V> cVar2 = this.f2316a;
            if (cVar2 == cVar) {
                this.f2316a = b(cVar2);
            }
            if (this.f2317b == cVar) {
                this.f2317b = e();
            }
        }

        /* access modifiers changed from: package-private */
        public abstract c<K, V> b(c<K, V> cVar);

        /* access modifiers changed from: package-private */
        public abstract c<K, V> c(c<K, V> cVar);

        /* renamed from: d */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f2317b;
            this.f2317b = e();
            return cVar;
        }

        public boolean hasNext() {
            return this.f2317b != null;
        }
    }

    interface f<K, V> {
        void a(@NonNull c<K, V> cVar);
    }

    public Map.Entry<K, V> b() {
        return this.f2305a;
    }

    /* access modifiers changed from: protected */
    public c<K, V> c(K k10) {
        c<K, V> cVar = this.f2305a;
        while (cVar != null && !cVar.f2309a.equals(k10)) {
            cVar = cVar.f2311c;
        }
        return cVar;
    }

    public b<K, V>.d d() {
        b<K, V>.d dVar = new d();
        this.f2307c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0020b bVar = new C0020b(this.f2306b, this.f2305a);
        this.f2307c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator it2 = iterator();
        Iterator it3 = bVar.iterator();
        while (it2.hasNext() && it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Object next = it3.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return !it2.hasNext() && !it3.hasNext();
    }

    public Map.Entry<K, V> f() {
        return this.f2306b;
    }

    public int hashCode() {
        Iterator it2 = iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            i10 += ((Map.Entry) it2.next()).hashCode();
        }
        return i10;
    }

    /* access modifiers changed from: protected */
    public c<K, V> i(@NonNull K k10, @NonNull V v10) {
        c<K, V> cVar = new c<>(k10, v10);
        this.f2308d++;
        c<K, V> cVar2 = this.f2306b;
        if (cVar2 == null) {
            this.f2305a = cVar;
        } else {
            cVar2.f2311c = cVar;
            cVar.f2312d = cVar2;
        }
        this.f2306b = cVar;
        return cVar;
    }

    @NonNull
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f2305a, this.f2306b);
        this.f2307c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public V k(@NonNull K k10, @NonNull V v10) {
        c c10 = c(k10);
        if (c10 != null) {
            return c10.f2310b;
        }
        i(k10, v10);
        return null;
    }

    public V m(@NonNull K k10) {
        c c10 = c(k10);
        if (c10 == null) {
            return null;
        }
        this.f2308d--;
        if (!this.f2307c.isEmpty()) {
            for (f<K, V> a10 : this.f2307c.keySet()) {
                a10.a(c10);
            }
        }
        c<K, V> cVar = c10.f2312d;
        c<K, V> cVar2 = c10.f2311c;
        if (cVar != null) {
            cVar.f2311c = cVar2;
        } else {
            this.f2305a = cVar2;
        }
        c<K, V> cVar3 = c10.f2311c;
        if (cVar3 != null) {
            cVar3.f2312d = cVar;
        } else {
            this.f2306b = cVar;
        }
        c10.f2311c = null;
        c10.f2312d = null;
        return c10.f2310b;
    }

    public int size() {
        return this.f2308d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            sb2.append(((Map.Entry) it2.next()).toString());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
