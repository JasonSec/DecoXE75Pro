package com.google.gson.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new a();
    Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.d entrySet;
    final g<K, V> header;
    private LinkedHashTreeMap<K, V>.e keySet;
    int modCount;
    int size;
    g<K, V>[] table;
    int threshold;

    class a implements Comparator<Comparable> {
        a() {
        }

        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    static final class b<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private g<K, V> f26058a;

        /* renamed from: b  reason: collision with root package name */
        private int f26059b;

        /* renamed from: c  reason: collision with root package name */
        private int f26060c;

        /* renamed from: d  reason: collision with root package name */
        private int f26061d;

        b() {
        }

        /* access modifiers changed from: package-private */
        public void a(g<K, V> gVar) {
            gVar.f26073c = null;
            gVar.f26071a = null;
            gVar.f26072b = null;
            gVar.f26079i = 1;
            int i10 = this.f26059b;
            if (i10 > 0) {
                int i11 = this.f26061d;
                if ((i11 & 1) == 0) {
                    this.f26061d = i11 + 1;
                    this.f26059b = i10 - 1;
                    this.f26060c++;
                }
            }
            gVar.f26071a = this.f26058a;
            this.f26058a = gVar;
            int i12 = this.f26061d + 1;
            this.f26061d = i12;
            int i13 = this.f26059b;
            if (i13 > 0 && (i12 & 1) == 0) {
                this.f26061d = i12 + 1;
                this.f26059b = i13 - 1;
                this.f26060c++;
            }
            int i14 = 4;
            while (true) {
                int i15 = i14 - 1;
                if ((this.f26061d & i15) == i15) {
                    int i16 = this.f26060c;
                    if (i16 == 0) {
                        g<K, V> gVar2 = this.f26058a;
                        g<K, V> gVar3 = gVar2.f26071a;
                        g<K, V> gVar4 = gVar3.f26071a;
                        gVar3.f26071a = gVar4.f26071a;
                        this.f26058a = gVar3;
                        gVar3.f26072b = gVar4;
                        gVar3.f26073c = gVar2;
                        gVar3.f26079i = gVar2.f26079i + 1;
                        gVar4.f26071a = gVar3;
                        gVar2.f26071a = gVar3;
                    } else {
                        if (i16 == 1) {
                            g<K, V> gVar5 = this.f26058a;
                            g<K, V> gVar6 = gVar5.f26071a;
                            this.f26058a = gVar6;
                            gVar6.f26073c = gVar5;
                            gVar6.f26079i = gVar5.f26079i + 1;
                            gVar5.f26071a = gVar6;
                        } else if (i16 != 2) {
                        }
                        this.f26060c = 0;
                    }
                    i14 *= 2;
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(int i10) {
            this.f26059b = ((Integer.highestOneBit(i10) * 2) - 1) - i10;
            this.f26061d = 0;
            this.f26060c = 0;
            this.f26058a = null;
        }

        /* access modifiers changed from: package-private */
        public g<K, V> c() {
            g<K, V> gVar = this.f26058a;
            if (gVar.f26071a == null) {
                return gVar;
            }
            throw new IllegalStateException();
        }
    }

    static class c<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private g<K, V> f26062a;

        c() {
        }

        public g<K, V> a() {
            g<K, V> gVar = this.f26062a;
            if (gVar == null) {
                return null;
            }
            g<K, V> gVar2 = gVar.f26071a;
            gVar.f26071a = null;
            g<K, V> gVar3 = gVar.f26073c;
            while (true) {
                g<K, V> gVar4 = gVar2;
                gVar2 = gVar3;
                g<K, V> gVar5 = gVar4;
                if (gVar2 != null) {
                    gVar2.f26071a = gVar5;
                    gVar3 = gVar2.f26072b;
                } else {
                    this.f26062a = gVar5;
                    return gVar;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(g<K, V> gVar) {
            g<K, V> gVar2 = null;
            while (gVar != null) {
                gVar.f26071a = gVar2;
                gVar2 = gVar;
                gVar = gVar.f26072b;
            }
            this.f26062a = gVar2;
        }
    }

    final class d extends AbstractSet<Map.Entry<K, V>> {

        class a extends LinkedHashTreeMap<K, V>.f<Map.Entry<K, V>> {
            a() {
                super();
            }

            /* renamed from: b */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        d() {
        }

        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        public boolean remove(Object obj) {
            g findByEntry;
            if (!(obj instanceof Map.Entry) || (findByEntry = LinkedHashTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.removeInternal(findByEntry, true);
            return true;
        }

        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    final class e extends AbstractSet<K> {

        class a extends LinkedHashTreeMap<K, V>.f<K> {
            a() {
                super();
            }

            public K next() {
                return a().f26076f;
            }
        }

        e() {
        }

        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        public boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        public Iterator<K> iterator() {
            return new a();
        }

        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.removeInternalByKey(obj) != null;
        }

        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    private abstract class f<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        g<K, V> f26067a;

        /* renamed from: b  reason: collision with root package name */
        g<K, V> f26068b = null;

        /* renamed from: c  reason: collision with root package name */
        int f26069c;

        f() {
            this.f26067a = LinkedHashTreeMap.this.header.f26074d;
            this.f26069c = LinkedHashTreeMap.this.modCount;
        }

        /* access modifiers changed from: package-private */
        public final g<K, V> a() {
            g<K, V> gVar = this.f26067a;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (gVar == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            } else if (linkedHashTreeMap.modCount == this.f26069c) {
                this.f26067a = gVar.f26074d;
                this.f26068b = gVar;
                return gVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        public final boolean hasNext() {
            return this.f26067a != LinkedHashTreeMap.this.header;
        }

        public final void remove() {
            g<K, V> gVar = this.f26068b;
            if (gVar != null) {
                LinkedHashTreeMap.this.removeInternal(gVar, true);
                this.f26068b = null;
                this.f26069c = LinkedHashTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    static final class g<K, V> implements Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        g<K, V> f26071a;

        /* renamed from: b  reason: collision with root package name */
        g<K, V> f26072b;

        /* renamed from: c  reason: collision with root package name */
        g<K, V> f26073c;

        /* renamed from: d  reason: collision with root package name */
        g<K, V> f26074d;

        /* renamed from: e  reason: collision with root package name */
        g<K, V> f26075e;

        /* renamed from: f  reason: collision with root package name */
        final K f26076f;

        /* renamed from: g  reason: collision with root package name */
        final int f26077g;

        /* renamed from: h  reason: collision with root package name */
        V f26078h;

        /* renamed from: i  reason: collision with root package name */
        int f26079i;

        g() {
            this.f26076f = null;
            this.f26077g = -1;
            this.f26075e = this;
            this.f26074d = this;
        }

        g(g<K, V> gVar, K k10, int i10, g<K, V> gVar2, g<K, V> gVar3) {
            this.f26071a = gVar;
            this.f26076f = k10;
            this.f26077g = i10;
            this.f26079i = 1;
            this.f26074d = gVar2;
            this.f26075e = gVar3;
            gVar3.f26074d = this;
            gVar2.f26075e = this;
        }

        public g<K, V> a() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f26072b; gVar2 != null; gVar2 = gVar2.f26072b) {
                gVar = gVar2;
            }
            return gVar;
        }

        public g<K, V> b() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f26073c; gVar2 != null; gVar2 = gVar2.f26073c) {
                gVar = gVar2;
            }
            return gVar;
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
                K r0 = r3.f26076f
                if (r0 != 0) goto L_0x0012
                java.lang.Object r0 = r4.getKey()
                if (r0 != 0) goto L_0x002e
                goto L_0x001c
            L_0x0012:
                java.lang.Object r2 = r4.getKey()
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L_0x002e
            L_0x001c:
                V r0 = r3.f26078h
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.LinkedHashTreeMap.g.equals(java.lang.Object):boolean");
        }

        public K getKey() {
            return this.f26076f;
        }

        public V getValue() {
            return this.f26078h;
        }

        public int hashCode() {
            K k10 = this.f26076f;
            int i10 = 0;
            int hashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f26078h;
            if (v10 != null) {
                i10 = v10.hashCode();
            }
            return hashCode ^ i10;
        }

        public V setValue(V v10) {
            V v11 = this.f26078h;
            this.f26078h = v10;
            return v11;
        }

        public String toString() {
            return this.f26076f + "=" + this.f26078h;
        }
    }

    public LinkedHashTreeMap() {
        this(NATURAL_ORDER);
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator2) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator2 == null ? NATURAL_ORDER : comparator2;
        this.header = new g<>();
        g<K, V>[] gVarArr = new g[16];
        this.table = gVarArr;
        this.threshold = (gVarArr.length / 2) + (gVarArr.length / 4);
    }

    private void doubleCapacity() {
        g<K, V>[] doubleCapacity = doubleCapacity(this.table);
        this.table = doubleCapacity;
        this.threshold = (doubleCapacity.length / 2) + (doubleCapacity.length / 4);
    }

    static <K, V> g<K, V>[] doubleCapacity(g<K, V>[] gVarArr) {
        int length = gVarArr.length;
        g<K, V>[] gVarArr2 = new g[(length * 2)];
        c cVar = new c();
        b bVar = new b();
        b bVar2 = new b();
        for (int i10 = 0; i10 < length; i10++) {
            g<K, V> gVar = gVarArr[i10];
            if (gVar != null) {
                cVar.b(gVar);
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    g a10 = cVar.a();
                    if (a10 == null) {
                        break;
                    } else if ((a10.f26077g & length) == 0) {
                        i11++;
                    } else {
                        i12++;
                    }
                }
                bVar.b(i11);
                bVar2.b(i12);
                cVar.b(gVar);
                while (true) {
                    g a11 = cVar.a();
                    if (a11 == null) {
                        break;
                    } else if ((a11.f26077g & length) == 0) {
                        bVar.a(a11);
                    } else {
                        bVar2.a(a11);
                    }
                }
                g<K, V> gVar2 = null;
                gVarArr2[i10] = i11 > 0 ? bVar.c() : null;
                int i13 = i10 + length;
                if (i12 > 0) {
                    gVar2 = bVar2.c();
                }
                gVarArr2[i13] = gVar2;
            }
        }
        return gVarArr2;
    }

    private boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void rebalance(g<K, V> gVar, boolean z10) {
        while (gVar != null) {
            g<K, V> gVar2 = gVar.f26072b;
            g<K, V> gVar3 = gVar.f26073c;
            int i10 = 0;
            int i11 = gVar2 != null ? gVar2.f26079i : 0;
            int i12 = gVar3 != null ? gVar3.f26079i : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                g<K, V> gVar4 = gVar3.f26072b;
                g<K, V> gVar5 = gVar3.f26073c;
                int i14 = gVar5 != null ? gVar5.f26079i : 0;
                if (gVar4 != null) {
                    i10 = gVar4.f26079i;
                }
                int i15 = i10 - i14;
                if (i15 != -1 && (i15 != 0 || z10)) {
                    rotateRight(gVar3);
                }
                rotateLeft(gVar);
                if (z10) {
                    return;
                }
            } else if (i13 == 2) {
                g<K, V> gVar6 = gVar2.f26072b;
                g<K, V> gVar7 = gVar2.f26073c;
                int i16 = gVar7 != null ? gVar7.f26079i : 0;
                if (gVar6 != null) {
                    i10 = gVar6.f26079i;
                }
                int i17 = i10 - i16;
                if (i17 != 1 && (i17 != 0 || z10)) {
                    rotateLeft(gVar2);
                }
                rotateRight(gVar);
                if (z10) {
                    return;
                }
            } else if (i13 == 0) {
                gVar.f26079i = i11 + 1;
                if (z10) {
                    return;
                }
            } else {
                gVar.f26079i = Math.max(i11, i12) + 1;
                if (!z10) {
                    return;
                }
            }
            gVar = gVar.f26071a;
        }
    }

    private void replaceInParent(g<K, V> gVar, g<K, V> gVar2) {
        g<K, V> gVar3 = gVar.f26071a;
        gVar.f26071a = null;
        if (gVar2 != null) {
            gVar2.f26071a = gVar3;
        }
        if (gVar3 == null) {
            int i10 = gVar.f26077g;
            g<K, V>[] gVarArr = this.table;
            gVarArr[i10 & (gVarArr.length - 1)] = gVar2;
        } else if (gVar3.f26072b == gVar) {
            gVar3.f26072b = gVar2;
        } else {
            gVar3.f26073c = gVar2;
        }
    }

    private void rotateLeft(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f26072b;
        g<K, V> gVar3 = gVar.f26073c;
        g<K, V> gVar4 = gVar3.f26072b;
        g<K, V> gVar5 = gVar3.f26073c;
        gVar.f26073c = gVar4;
        if (gVar4 != null) {
            gVar4.f26071a = gVar;
        }
        replaceInParent(gVar, gVar3);
        gVar3.f26072b = gVar;
        gVar.f26071a = gVar3;
        int i10 = 0;
        int max = Math.max(gVar2 != null ? gVar2.f26079i : 0, gVar4 != null ? gVar4.f26079i : 0) + 1;
        gVar.f26079i = max;
        if (gVar5 != null) {
            i10 = gVar5.f26079i;
        }
        gVar3.f26079i = Math.max(max, i10) + 1;
    }

    private void rotateRight(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f26072b;
        g<K, V> gVar3 = gVar.f26073c;
        g<K, V> gVar4 = gVar2.f26072b;
        g<K, V> gVar5 = gVar2.f26073c;
        gVar.f26072b = gVar5;
        if (gVar5 != null) {
            gVar5.f26071a = gVar;
        }
        replaceInParent(gVar, gVar2);
        gVar2.f26073c = gVar;
        gVar.f26071a = gVar2;
        int i10 = 0;
        int max = Math.max(gVar3 != null ? gVar3.f26079i : 0, gVar5 != null ? gVar5.f26079i : 0) + 1;
        gVar.f26079i = max;
        if (gVar4 != null) {
            i10 = gVar4.f26079i;
        }
        gVar2.f26079i = Math.max(max, i10) + 1;
    }

    private static int secondaryHash(int i10) {
        int i11 = i10 ^ ((i10 >>> 20) ^ (i10 >>> 12));
        return (i11 >>> 4) ^ ((i11 >>> 7) ^ i11);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        g<K, V> gVar = this.header;
        g<K, V> gVar2 = gVar.f26074d;
        while (gVar2 != gVar) {
            g<K, V> gVar3 = gVar2.f26074d;
            gVar2.f26075e = null;
            gVar2.f26074d = null;
            gVar2 = gVar3;
        }
        gVar.f26075e = gVar;
        gVar.f26074d = gVar;
    }

    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.d dVar = this.entrySet;
        if (dVar != null) {
            return dVar;
        }
        LinkedHashTreeMap<K, V>.d dVar2 = new d();
        this.entrySet = dVar2;
        return dVar2;
    }

    /* access modifiers changed from: package-private */
    public g<K, V> find(K k10, boolean z10) {
        int i10;
        g<K, V> gVar;
        Comparator<? super K> comparator2 = this.comparator;
        g<K, V>[] gVarArr = this.table;
        int secondaryHash = secondaryHash(k10.hashCode());
        int length = (gVarArr.length - 1) & secondaryHash;
        g<K, V> gVar2 = gVarArr[length];
        if (gVar2 != null) {
            Comparable comparable = comparator2 == NATURAL_ORDER ? (Comparable) k10 : null;
            while (true) {
                K k11 = gVar2.f26076f;
                i10 = comparable != null ? comparable.compareTo(k11) : comparator2.compare(k10, k11);
                if (i10 == 0) {
                    return gVar2;
                }
                g<K, V> gVar3 = i10 < 0 ? gVar2.f26072b : gVar2.f26073c;
                if (gVar3 == null) {
                    break;
                }
                gVar2 = gVar3;
            }
        } else {
            i10 = 0;
        }
        g<K, V> gVar4 = gVar2;
        int i11 = i10;
        if (!z10) {
            return null;
        }
        g<K, V> gVar5 = this.header;
        if (gVar4 != null) {
            gVar = new g<>(gVar4, k10, secondaryHash, gVar5, gVar5.f26075e);
            if (i11 < 0) {
                gVar4.f26072b = gVar;
            } else {
                gVar4.f26073c = gVar;
            }
            rebalance(gVar4, true);
        } else if (comparator2 != NATURAL_ORDER || (k10 instanceof Comparable)) {
            gVar = new g<>(gVar4, k10, secondaryHash, gVar5, gVar5.f26075e);
            gVarArr[length] = gVar;
        } else {
            throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
        }
        int i12 = this.size;
        this.size = i12 + 1;
        if (i12 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return gVar;
    }

    /* access modifiers changed from: package-private */
    public g<K, V> findByEntry(Map.Entry<?, ?> entry) {
        g<K, V> findByObject = findByObject(entry.getKey());
        if (findByObject != null && equal(findByObject.f26078h, entry.getValue())) {
            return findByObject;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public g<K, V> findByObject(Object obj) {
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
        g findByObject = findByObject(obj);
        if (findByObject != null) {
            return findByObject.f26078h;
        }
        return null;
    }

    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.e eVar = this.keySet;
        if (eVar != null) {
            return eVar;
        }
        LinkedHashTreeMap<K, V>.e eVar2 = new e();
        this.keySet = eVar2;
        return eVar2;
    }

    public V put(K k10, V v10) {
        if (k10 != null) {
            g find = find(k10, true);
            V v11 = find.f26078h;
            find.f26078h = v10;
            return v11;
        }
        throw new NullPointerException("key == null");
    }

    public V remove(Object obj) {
        g removeInternalByKey = removeInternalByKey(obj);
        if (removeInternalByKey != null) {
            return removeInternalByKey.f26078h;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void removeInternal(g<K, V> gVar, boolean z10) {
        int i10;
        if (z10) {
            g<K, V> gVar2 = gVar.f26075e;
            gVar2.f26074d = gVar.f26074d;
            gVar.f26074d.f26075e = gVar2;
            gVar.f26075e = null;
            gVar.f26074d = null;
        }
        g<K, V> gVar3 = gVar.f26072b;
        g<K, V> gVar4 = gVar.f26073c;
        g<K, V> gVar5 = gVar.f26071a;
        int i11 = 0;
        if (gVar3 == null || gVar4 == null) {
            if (gVar3 != null) {
                replaceInParent(gVar, gVar3);
                gVar.f26072b = null;
            } else if (gVar4 != null) {
                replaceInParent(gVar, gVar4);
                gVar.f26073c = null;
            } else {
                replaceInParent(gVar, (g<K, V>) null);
            }
            rebalance(gVar5, false);
            this.size--;
            this.modCount++;
            return;
        }
        g<K, V> b10 = gVar3.f26079i > gVar4.f26079i ? gVar3.b() : gVar4.a();
        removeInternal(b10, false);
        g<K, V> gVar6 = gVar.f26072b;
        if (gVar6 != null) {
            i10 = gVar6.f26079i;
            b10.f26072b = gVar6;
            gVar6.f26071a = b10;
            gVar.f26072b = null;
        } else {
            i10 = 0;
        }
        g<K, V> gVar7 = gVar.f26073c;
        if (gVar7 != null) {
            i11 = gVar7.f26079i;
            b10.f26073c = gVar7;
            gVar7.f26071a = b10;
            gVar.f26073c = null;
        }
        b10.f26079i = Math.max(i10, i11) + 1;
        replaceInParent(gVar, b10);
    }

    /* access modifiers changed from: package-private */
    public g<K, V> removeInternalByKey(Object obj) {
        g<K, V> findByObject = findByObject(obj);
        if (findByObject != null) {
            removeInternal(findByObject, true);
        }
        return findByObject;
    }

    public int size() {
        return this.size;
    }
}
