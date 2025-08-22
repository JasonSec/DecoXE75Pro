package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.x0;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

class z2<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final int f10931a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public List<z2<K, V>.e> f10932b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Map<K, V> f10933c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f10934d;

    /* renamed from: e  reason: collision with root package name */
    private volatile z2<K, V>.defpackage.g f10935e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Map<K, V> f10936f;

    /* renamed from: g  reason: collision with root package name */
    private volatile z2<K, V>.defpackage.c f10937g;

    static class a extends z2<FieldDescriptorType, Object> {
        a(int i10) {
            super(i10, (a) null);
        }

        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return z2.super.put((x0.c) obj, obj2);
        }

        public void t() {
            if (!s()) {
                for (int i10 = 0; i10 < n(); i10++) {
                    Map.Entry m10 = m(i10);
                    if (((x0.c) m10.getKey()).d()) {
                        m10.setValue(Collections.unmodifiableList((List) m10.getValue()));
                    }
                }
                for (Map.Entry entry : p()) {
                    if (((x0.c) entry.getKey()).d()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            z2.super.t();
        }
    }

    private class b implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private int f10938a;

        /* renamed from: b  reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f10939b;

        private b() {
            this.f10938a = z2.this.f10932b.size();
        }

        /* synthetic */ b(z2 z2Var, a aVar) {
            this();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f10939b == null) {
                this.f10939b = z2.this.f10936f.entrySet().iterator();
            }
            return this.f10939b;
        }

        /* renamed from: b */
        public Map.Entry<K, V> next() {
            Object obj;
            if (a().hasNext()) {
                obj = a().next();
            } else {
                List d10 = z2.this.f10932b;
                int i10 = this.f10938a - 1;
                this.f10938a = i10;
                obj = d10.get(i10);
            }
            return (Map.Entry) obj;
        }

        public boolean hasNext() {
            int i10 = this.f10938a;
            return (i10 > 0 && i10 <= z2.this.f10932b.size()) || a().hasNext();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private class c extends z2<K, V>.defpackage.g {
        private c() {
            super(z2.this, (a) null);
        }

        /* synthetic */ c(z2 z2Var, a aVar) {
            this();
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(z2.this, (a) null);
        }
    }

    private static class d {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final Iterator<Object> f10942a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final Iterable<Object> f10943b = new b();

        static class a implements Iterator<Object> {
            a() {
            }

            public boolean hasNext() {
                return false;
            }

            public Object next() {
                throw new NoSuchElementException();
            }

            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        static class b implements Iterable<Object> {
            b() {
            }

            public Iterator<Object> iterator() {
                return d.f10942a;
            }
        }

        private d() {
        }

        static <T> Iterable<T> b() {
            return f10943b;
        }
    }

    private class e implements Map.Entry<K, V>, Comparable<z2<K, V>.e> {

        /* renamed from: a  reason: collision with root package name */
        private final K f10944a;

        /* renamed from: b  reason: collision with root package name */
        private V f10945b;

        e(K k10, V v10) {
            this.f10944a = k10;
            this.f10945b = v10;
        }

        e(z2 z2Var, Map.Entry<K, V> entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean c(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        /* renamed from: a */
        public int compareTo(z2<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        /* renamed from: e */
        public K getKey() {
            return this.f10944a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return c(this.f10944a, entry.getKey()) && c(this.f10945b, entry.getValue());
        }

        public V getValue() {
            return this.f10945b;
        }

        public int hashCode() {
            K k10 = this.f10944a;
            int i10 = 0;
            int hashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f10945b;
            if (v10 != null) {
                i10 = v10.hashCode();
            }
            return hashCode ^ i10;
        }

        public V setValue(V v10) {
            z2.this.j();
            V v11 = this.f10945b;
            this.f10945b = v10;
            return v11;
        }

        public String toString() {
            return this.f10944a + "=" + this.f10945b;
        }
    }

    private class f implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private int f10947a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f10948b;

        /* renamed from: c  reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f10949c;

        private f() {
            this.f10947a = -1;
        }

        /* synthetic */ f(z2 z2Var, a aVar) {
            this();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f10949c == null) {
                this.f10949c = z2.this.f10933c.entrySet().iterator();
            }
            return this.f10949c;
        }

        /* renamed from: b */
        public Map.Entry<K, V> next() {
            this.f10948b = true;
            int i10 = this.f10947a + 1;
            this.f10947a = i10;
            return (Map.Entry) (i10 < z2.this.f10932b.size() ? z2.this.f10932b.get(this.f10947a) : a().next());
        }

        public boolean hasNext() {
            if (this.f10947a + 1 >= z2.this.f10932b.size()) {
                return !z2.this.f10933c.isEmpty() && a().hasNext();
            }
            return true;
        }

        public void remove() {
            if (this.f10948b) {
                this.f10948b = false;
                z2.this.j();
                if (this.f10947a < z2.this.f10932b.size()) {
                    z2 z2Var = z2.this;
                    int i10 = this.f10947a;
                    this.f10947a = i10 - 1;
                    Object unused = z2Var.x(i10);
                    return;
                }
                a().remove();
                return;
            }
            throw new IllegalStateException("remove() was called before next()");
        }
    }

    private class g extends AbstractSet<Map.Entry<K, V>> {
        private g() {
        }

        /* synthetic */ g(z2 z2Var, a aVar) {
            this();
        }

        /* renamed from: b */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            z2.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        public void clear() {
            z2.this.clear();
        }

        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = z2.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(z2.this, (a) null);
        }

        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            z2.this.remove(entry.getKey());
            return true;
        }

        public int size() {
            return z2.this.size();
        }
    }

    private z2(int i10) {
        this.f10931a = i10;
        this.f10932b = Collections.emptyList();
        this.f10933c = Collections.emptyMap();
        this.f10936f = Collections.emptyMap();
    }

    /* synthetic */ z2(int i10, a aVar) {
        this(i10);
    }

    private int h(K k10) {
        int size = this.f10932b.size() - 1;
        if (size >= 0) {
            int compareTo = k10.compareTo(this.f10932b.get(size).getKey());
            if (compareTo > 0) {
                return -(size + 2);
            }
            if (compareTo == 0) {
                return size;
            }
        }
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) / 2;
            int compareTo2 = k10.compareTo(this.f10932b.get(i11).getKey());
            if (compareTo2 < 0) {
                size = i11 - 1;
            } else if (compareTo2 <= 0) {
                return i11;
            } else {
                i10 = i11 + 1;
            }
        }
        return -(i10 + 1);
    }

    /* access modifiers changed from: private */
    public void j() {
        if (this.f10934d) {
            throw new UnsupportedOperationException();
        }
    }

    private void l() {
        j();
        if (this.f10932b.isEmpty() && !(this.f10932b instanceof ArrayList)) {
            this.f10932b = new ArrayList(this.f10931a);
        }
    }

    private SortedMap<K, V> r() {
        j();
        if (this.f10933c.isEmpty() && !(this.f10933c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f10933c = treeMap;
            this.f10936f = treeMap.descendingMap();
        }
        return (SortedMap) this.f10933c;
    }

    static <FieldDescriptorType extends x0.c<FieldDescriptorType>> z2<FieldDescriptorType, Object> u(int i10) {
        return new a(i10);
    }

    static <K extends Comparable<K>, V> z2<K, V> v(int i10) {
        return new z2<>(i10);
    }

    /* access modifiers changed from: private */
    public V x(int i10) {
        j();
        V value = this.f10932b.remove(i10).getValue();
        if (!this.f10933c.isEmpty()) {
            Iterator it2 = r().entrySet().iterator();
            this.f10932b.add(new e(this, (Map.Entry) it2.next()));
            it2.remove();
        }
        return value;
    }

    public void clear() {
        j();
        if (!this.f10932b.isEmpty()) {
            this.f10932b.clear();
        }
        if (!this.f10933c.isEmpty()) {
            this.f10933c.clear();
        }
    }

    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return h(comparable) >= 0 || this.f10933c.containsKey(comparable);
    }

    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f10935e == null) {
            this.f10935e = new g(this, (a) null);
        }
        return this.f10935e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2)) {
            return super.equals(obj);
        }
        z2 z2Var = (z2) obj;
        int size = size();
        if (size != z2Var.size()) {
            return false;
        }
        int n10 = n();
        if (n10 != z2Var.n()) {
            return entrySet().equals(z2Var.entrySet());
        }
        for (int i10 = 0; i10 < n10; i10++) {
            if (!m(i10).equals(z2Var.m(i10))) {
                return false;
            }
        }
        if (n10 != size) {
            return this.f10933c.equals(z2Var.f10933c);
        }
        return true;
    }

    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int h10 = h(comparable);
        return h10 >= 0 ? this.f10932b.get(h10).getValue() : this.f10933c.get(comparable);
    }

    public int hashCode() {
        int n10 = n();
        int i10 = 0;
        for (int i11 = 0; i11 < n10; i11++) {
            i10 += this.f10932b.get(i11).hashCode();
        }
        return o() > 0 ? i10 + this.f10933c.hashCode() : i10;
    }

    /* access modifiers changed from: package-private */
    public Set<Map.Entry<K, V>> k() {
        if (this.f10937g == null) {
            this.f10937g = new c(this, (a) null);
        }
        return this.f10937g;
    }

    public Map.Entry<K, V> m(int i10) {
        return this.f10932b.get(i10);
    }

    public int n() {
        return this.f10932b.size();
    }

    public int o() {
        return this.f10933c.size();
    }

    public Iterable<Map.Entry<K, V>> p() {
        return this.f10933c.isEmpty() ? d.b() : this.f10933c.entrySet();
    }

    /* access modifiers changed from: package-private */
    public Iterable<Map.Entry<K, V>> q() {
        return this.f10936f.isEmpty() ? d.b() : this.f10936f.entrySet();
    }

    public V remove(Object obj) {
        j();
        Comparable comparable = (Comparable) obj;
        int h10 = h(comparable);
        if (h10 >= 0) {
            return x(h10);
        }
        if (this.f10933c.isEmpty()) {
            return null;
        }
        return this.f10933c.remove(comparable);
    }

    public boolean s() {
        return this.f10934d;
    }

    public int size() {
        return this.f10932b.size() + this.f10933c.size();
    }

    public void t() {
        if (!this.f10934d) {
            this.f10933c = this.f10933c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f10933c);
            this.f10936f = this.f10936f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f10936f);
            this.f10934d = true;
        }
    }

    /* renamed from: w */
    public V put(K k10, V v10) {
        j();
        int h10 = h(k10);
        if (h10 >= 0) {
            return this.f10932b.get(h10).setValue(v10);
        }
        l();
        int i10 = -(h10 + 1);
        if (i10 >= this.f10931a) {
            return r().put(k10, v10);
        }
        int size = this.f10932b.size();
        int i11 = this.f10931a;
        if (size == i11) {
            e remove = this.f10932b.remove(i11 - 1);
            r().put(remove.getKey(), remove.getValue());
        }
        this.f10932b.add(i10, new e(k10, v10));
        return null;
    }
}
