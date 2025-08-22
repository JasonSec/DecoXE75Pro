package com.google.gson.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new a();
    Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.defpackage.b entrySet;
    final e<K, V> header;
    private LinkedTreeMap<K, V>.defpackage.c keySet;
    int modCount;
    e<K, V> root;
    int size;

    class a implements Comparator<Comparable> {
        a() {
        }

        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    class b extends AbstractSet<Map.Entry<K, V>> {

        class a extends LinkedTreeMap<K, V>.d<Map.Entry<K, V>> {
            a() {
                super();
            }

            /* renamed from: b */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        b() {
        }

        public void clear() {
            LinkedTreeMap.this.clear();
        }

        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        public boolean remove(Object obj) {
            e findByEntry;
            if (!(obj instanceof Map.Entry) || (findByEntry = LinkedTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.removeInternal(findByEntry, true);
            return true;
        }

        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    final class c extends AbstractSet<K> {

        class a extends LinkedTreeMap<K, V>.d<K> {
            a() {
                super();
            }

            public K next() {
                return a().f26093f;
            }
        }

        c() {
        }

        public void clear() {
            LinkedTreeMap.this.clear();
        }

        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        public Iterator<K> iterator() {
            return new a();
        }

        public boolean remove(Object obj) {
            return LinkedTreeMap.this.removeInternalByKey(obj) != null;
        }

        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    private abstract class d<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        e<K, V> f26084a;

        /* renamed from: b  reason: collision with root package name */
        e<K, V> f26085b = null;

        /* renamed from: c  reason: collision with root package name */
        int f26086c;

        d() {
            this.f26084a = LinkedTreeMap.this.header.f26091d;
            this.f26086c = LinkedTreeMap.this.modCount;
        }

        /* access modifiers changed from: package-private */
        public final e<K, V> a() {
            e<K, V> eVar = this.f26084a;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (eVar == linkedTreeMap.header) {
                throw new NoSuchElementException();
            } else if (linkedTreeMap.modCount == this.f26086c) {
                this.f26084a = eVar.f26091d;
                this.f26085b = eVar;
                return eVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        public final boolean hasNext() {
            return this.f26084a != LinkedTreeMap.this.header;
        }

        public final void remove() {
            e<K, V> eVar = this.f26085b;
            if (eVar != null) {
                LinkedTreeMap.this.removeInternal(eVar, true);
                this.f26085b = null;
                this.f26086c = LinkedTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    static final class e<K, V> implements Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        e<K, V> f26088a;

        /* renamed from: b  reason: collision with root package name */
        e<K, V> f26089b;

        /* renamed from: c  reason: collision with root package name */
        e<K, V> f26090c;

        /* renamed from: d  reason: collision with root package name */
        e<K, V> f26091d;

        /* renamed from: e  reason: collision with root package name */
        e<K, V> f26092e;

        /* renamed from: f  reason: collision with root package name */
        final K f26093f;

        /* renamed from: g  reason: collision with root package name */
        V f26094g;

        /* renamed from: h  reason: collision with root package name */
        int f26095h;

        e() {
            this.f26093f = null;
            this.f26092e = this;
            this.f26091d = this;
        }

        e(e<K, V> eVar, K k10, e<K, V> eVar2, e<K, V> eVar3) {
            this.f26088a = eVar;
            this.f26093f = k10;
            this.f26095h = 1;
            this.f26091d = eVar2;
            this.f26092e = eVar3;
            eVar3.f26091d = this;
            eVar2.f26092e = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f26089b; eVar2 != null; eVar2 = eVar2.f26089b) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e<K, V> b() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f26090c; eVar2 != null; eVar2 = eVar2.f26090c) {
                eVar = eVar2;
            }
            return eVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x002d A[ORIG_RETURN, RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                boolean r0 = r4 instanceof java.util.Map.Entry
                r1 = 0
                if (r0 == 0) goto L_0x002e
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                K r0 = r3.f26093f
                if (r0 != 0) goto L_0x0012
                java.lang.Object r0 = r4.getKey()
                if (r0 != 0) goto L_0x002e
                goto L_0x001c
            L_0x0012:
                java.lang.Object r2 = r4.getKey()
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L_0x002e
            L_0x001c:
                V r0 = r3.f26094g
                java.lang.Object r4 = r4.getValue()
                if (r0 != 0) goto L_0x0027
                if (r4 != 0) goto L_0x002e
                goto L_0x002d
            L_0x0027:
                boolean r4 = r0.equals(r4)
                if (r4 == 0) goto L_0x002e
            L_0x002d:
                r1 = 1
            L_0x002e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.LinkedTreeMap.e.equals(java.lang.Object):boolean");
        }

        public K getKey() {
            return this.f26093f;
        }

        public V getValue() {
            return this.f26094g;
        }

        public int hashCode() {
            K k10 = this.f26093f;
            int i10 = 0;
            int hashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f26094g;
            if (v10 != null) {
                i10 = v10.hashCode();
            }
            return hashCode ^ i10;
        }

        public V setValue(V v10) {
            V v11 = this.f26094g;
            this.f26094g = v10;
            return v11;
        }

        public String toString() {
            return this.f26093f + "=" + this.f26094g;
        }
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER);
    }

    public LinkedTreeMap(Comparator<? super K> comparator2) {
        this.size = 0;
        this.modCount = 0;
        this.header = new e<>();
        this.comparator = comparator2 == null ? NATURAL_ORDER : comparator2;
    }

    private boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void rebalance(e<K, V> eVar, boolean z10) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f26089b;
            e<K, V> eVar3 = eVar.f26090c;
            int i10 = 0;
            int i11 = eVar2 != null ? eVar2.f26095h : 0;
            int i12 = eVar3 != null ? eVar3.f26095h : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                e<K, V> eVar4 = eVar3.f26089b;
                e<K, V> eVar5 = eVar3.f26090c;
                int i14 = eVar5 != null ? eVar5.f26095h : 0;
                if (eVar4 != null) {
                    i10 = eVar4.f26095h;
                }
                int i15 = i10 - i14;
                if (i15 != -1 && (i15 != 0 || z10)) {
                    rotateRight(eVar3);
                }
                rotateLeft(eVar);
                if (z10) {
                    return;
                }
            } else if (i13 == 2) {
                e<K, V> eVar6 = eVar2.f26089b;
                e<K, V> eVar7 = eVar2.f26090c;
                int i16 = eVar7 != null ? eVar7.f26095h : 0;
                if (eVar6 != null) {
                    i10 = eVar6.f26095h;
                }
                int i17 = i10 - i16;
                if (i17 != 1 && (i17 != 0 || z10)) {
                    rotateLeft(eVar2);
                }
                rotateRight(eVar);
                if (z10) {
                    return;
                }
            } else if (i13 == 0) {
                eVar.f26095h = i11 + 1;
                if (z10) {
                    return;
                }
            } else {
                eVar.f26095h = Math.max(i11, i12) + 1;
                if (!z10) {
                    return;
                }
            }
            eVar = eVar.f26088a;
        }
    }

    private void replaceInParent(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f26088a;
        eVar.f26088a = null;
        if (eVar2 != null) {
            eVar2.f26088a = eVar3;
        }
        if (eVar3 == null) {
            this.root = eVar2;
        } else if (eVar3.f26089b == eVar) {
            eVar3.f26089b = eVar2;
        } else {
            eVar3.f26090c = eVar2;
        }
    }

    private void rotateLeft(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f26089b;
        e<K, V> eVar3 = eVar.f26090c;
        e<K, V> eVar4 = eVar3.f26089b;
        e<K, V> eVar5 = eVar3.f26090c;
        eVar.f26090c = eVar4;
        if (eVar4 != null) {
            eVar4.f26088a = eVar;
        }
        replaceInParent(eVar, eVar3);
        eVar3.f26089b = eVar;
        eVar.f26088a = eVar3;
        int i10 = 0;
        int max = Math.max(eVar2 != null ? eVar2.f26095h : 0, eVar4 != null ? eVar4.f26095h : 0) + 1;
        eVar.f26095h = max;
        if (eVar5 != null) {
            i10 = eVar5.f26095h;
        }
        eVar3.f26095h = Math.max(max, i10) + 1;
    }

    private void rotateRight(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f26089b;
        e<K, V> eVar3 = eVar.f26090c;
        e<K, V> eVar4 = eVar2.f26089b;
        e<K, V> eVar5 = eVar2.f26090c;
        eVar.f26089b = eVar5;
        if (eVar5 != null) {
            eVar5.f26088a = eVar;
        }
        replaceInParent(eVar, eVar2);
        eVar2.f26090c = eVar;
        eVar.f26088a = eVar2;
        int i10 = 0;
        int max = Math.max(eVar3 != null ? eVar3.f26095h : 0, eVar5 != null ? eVar5.f26095h : 0) + 1;
        eVar.f26095h = max;
        if (eVar4 != null) {
            i10 = eVar4.f26095h;
        }
        eVar2.f26095h = Math.max(max, i10) + 1;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        e<K, V> eVar = this.header;
        eVar.f26092e = eVar;
        eVar.f26091d = eVar;
    }

    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.defpackage.b bVar = this.entrySet;
        if (bVar != null) {
            return bVar;
        }
        LinkedTreeMap<K, V>.defpackage.b bVar2 = new b();
        this.entrySet = bVar2;
        return bVar2;
    }

    /* access modifiers changed from: package-private */
    public e<K, V> find(K k10, boolean z10) {
        int i10;
        e<K, V> eVar;
        Comparator<? super K> comparator2 = this.comparator;
        e<K, V> eVar2 = this.root;
        if (eVar2 != null) {
            Comparable comparable = comparator2 == NATURAL_ORDER ? (Comparable) k10 : null;
            while (true) {
                K k11 = eVar2.f26093f;
                i10 = comparable != null ? comparable.compareTo(k11) : comparator2.compare(k10, k11);
                if (i10 == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = i10 < 0 ? eVar2.f26089b : eVar2.f26090c;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            i10 = 0;
        }
        if (!z10) {
            return null;
        }
        e<K, V> eVar4 = this.header;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k10, eVar4, eVar4.f26092e);
            if (i10 < 0) {
                eVar2.f26089b = eVar;
            } else {
                eVar2.f26090c = eVar;
            }
            rebalance(eVar2, true);
        } else if (comparator2 != NATURAL_ORDER || (k10 instanceof Comparable)) {
            eVar = new e<>(eVar2, k10, eVar4, eVar4.f26092e);
            this.root = eVar;
        } else {
            throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
        }
        this.size++;
        this.modCount++;
        return eVar;
    }

    /* access modifiers changed from: package-private */
    public e<K, V> findByEntry(Map.Entry<?, ?> entry) {
        e<K, V> findByObject = findByObject(entry.getKey());
        if (findByObject != null && equal(findByObject.f26094g, entry.getValue())) {
            return findByObject;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public e<K, V> findByObject(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return find(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public V get(Object obj) {
        e findByObject = findByObject(obj);
        if (findByObject != null) {
            return findByObject.f26094g;
        }
        return null;
    }

    public Set<K> keySet() {
        LinkedTreeMap<K, V>.defpackage.c cVar = this.keySet;
        if (cVar != null) {
            return cVar;
        }
        LinkedTreeMap<K, V>.defpackage.c cVar2 = new c();
        this.keySet = cVar2;
        return cVar2;
    }

    public V put(K k10, V v10) {
        if (k10 != null) {
            e find = find(k10, true);
            V v11 = find.f26094g;
            find.f26094g = v10;
            return v11;
        }
        throw new NullPointerException("key == null");
    }

    public V remove(Object obj) {
        e removeInternalByKey = removeInternalByKey(obj);
        if (removeInternalByKey != null) {
            return removeInternalByKey.f26094g;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void removeInternal(e<K, V> eVar, boolean z10) {
        int i10;
        if (z10) {
            e<K, V> eVar2 = eVar.f26092e;
            eVar2.f26091d = eVar.f26091d;
            eVar.f26091d.f26092e = eVar2;
        }
        e<K, V> eVar3 = eVar.f26089b;
        e<K, V> eVar4 = eVar.f26090c;
        e<K, V> eVar5 = eVar.f26088a;
        int i11 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                replaceInParent(eVar, eVar3);
                eVar.f26089b = null;
            } else if (eVar4 != null) {
                replaceInParent(eVar, eVar4);
                eVar.f26090c = null;
            } else {
                replaceInParent(eVar, (e<K, V>) null);
            }
            rebalance(eVar5, false);
            this.size--;
            this.modCount++;
            return;
        }
        e<K, V> b10 = eVar3.f26095h > eVar4.f26095h ? eVar3.b() : eVar4.a();
        removeInternal(b10, false);
        e<K, V> eVar6 = eVar.f26089b;
        if (eVar6 != null) {
            i10 = eVar6.f26095h;
            b10.f26089b = eVar6;
            eVar6.f26088a = b10;
            eVar.f26089b = null;
        } else {
            i10 = 0;
        }
        e<K, V> eVar7 = eVar.f26090c;
        if (eVar7 != null) {
            i11 = eVar7.f26095h;
            b10.f26090c = eVar7;
            eVar7.f26088a = b10;
            eVar.f26090c = null;
        }
        b10.f26095h = Math.max(i10, i11) + 1;
        replaceInParent(eVar, b10);
    }

    /* access modifiers changed from: package-private */
    public e<K, V> removeInternalByKey(Object obj) {
        e<K, V> findByObject = findByObject(obj);
        if (findByObject != null) {
            removeInternal(findByObject, true);
        }
        return findByObject;
    }

    public int size() {
        return this.size;
    }
}
