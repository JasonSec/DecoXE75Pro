package com.airbnb.lottie.parser.moshi;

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

final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private static final Comparator<Comparable> f17125a = new a();

    /* renamed from: b  reason: collision with root package name */
    static final /* synthetic */ boolean f17126b = false;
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
        private g<K, V> f17127a;

        /* renamed from: b  reason: collision with root package name */
        private int f17128b;

        /* renamed from: c  reason: collision with root package name */
        private int f17129c;

        /* renamed from: d  reason: collision with root package name */
        private int f17130d;

        b() {
        }

        /* access modifiers changed from: package-private */
        public void a(g<K, V> gVar) {
            gVar.f17142c = null;
            gVar.f17140a = null;
            gVar.f17141b = null;
            gVar.f17148i = 1;
            int i10 = this.f17128b;
            if (i10 > 0) {
                int i11 = this.f17130d;
                if ((i11 & 1) == 0) {
                    this.f17130d = i11 + 1;
                    this.f17128b = i10 - 1;
                    this.f17129c++;
                }
            }
            gVar.f17140a = this.f17127a;
            this.f17127a = gVar;
            int i12 = this.f17130d + 1;
            this.f17130d = i12;
            int i13 = this.f17128b;
            if (i13 > 0 && (i12 & 1) == 0) {
                this.f17130d = i12 + 1;
                this.f17128b = i13 - 1;
                this.f17129c++;
            }
            int i14 = 4;
            while (true) {
                int i15 = i14 - 1;
                if ((this.f17130d & i15) == i15) {
                    int i16 = this.f17129c;
                    if (i16 == 0) {
                        g<K, V> gVar2 = this.f17127a;
                        g<K, V> gVar3 = gVar2.f17140a;
                        g<K, V> gVar4 = gVar3.f17140a;
                        gVar3.f17140a = gVar4.f17140a;
                        this.f17127a = gVar3;
                        gVar3.f17141b = gVar4;
                        gVar3.f17142c = gVar2;
                        gVar3.f17148i = gVar2.f17148i + 1;
                        gVar4.f17140a = gVar3;
                        gVar2.f17140a = gVar3;
                    } else {
                        if (i16 == 1) {
                            g<K, V> gVar5 = this.f17127a;
                            g<K, V> gVar6 = gVar5.f17140a;
                            this.f17127a = gVar6;
                            gVar6.f17142c = gVar5;
                            gVar6.f17148i = gVar5.f17148i + 1;
                            gVar5.f17140a = gVar6;
                        } else if (i16 != 2) {
                        }
                        this.f17129c = 0;
                    }
                    i14 *= 2;
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(int i10) {
            this.f17128b = ((Integer.highestOneBit(i10) * 2) - 1) - i10;
            this.f17130d = 0;
            this.f17129c = 0;
            this.f17127a = null;
        }

        /* access modifiers changed from: package-private */
        public g<K, V> c() {
            g<K, V> gVar = this.f17127a;
            if (gVar.f17140a == null) {
                return gVar;
            }
            throw new IllegalStateException();
        }
    }

    static class c<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private g<K, V> f17131a;

        c() {
        }

        public g<K, V> a() {
            g<K, V> gVar = this.f17131a;
            if (gVar == null) {
                return null;
            }
            g<K, V> gVar2 = gVar.f17140a;
            gVar.f17140a = null;
            g<K, V> gVar3 = gVar.f17142c;
            while (true) {
                g<K, V> gVar4 = gVar2;
                gVar2 = gVar3;
                g<K, V> gVar5 = gVar4;
                if (gVar2 != null) {
                    gVar2.f17140a = gVar5;
                    gVar3 = gVar2.f17141b;
                } else {
                    this.f17131a = gVar5;
                    return gVar;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(g<K, V> gVar) {
            g<K, V> gVar2 = null;
            while (gVar != null) {
                gVar.f17140a = gVar2;
                gVar2 = gVar;
                gVar = gVar.f17141b;
            }
            this.f17131a = gVar2;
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
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.g((Map.Entry) obj) != null;
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        public boolean remove(Object obj) {
            g g10;
            if (!(obj instanceof Map.Entry) || (g10 = LinkedHashTreeMap.this.g((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.k(g10, true);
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
                return a().f17145f;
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
            return LinkedHashTreeMap.this.l(obj) != null;
        }

        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    abstract class f<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        g<K, V> f17136a;

        /* renamed from: b  reason: collision with root package name */
        g<K, V> f17137b = null;

        /* renamed from: c  reason: collision with root package name */
        int f17138c;

        f() {
            this.f17136a = LinkedHashTreeMap.this.header.f17143d;
            this.f17138c = LinkedHashTreeMap.this.modCount;
        }

        /* access modifiers changed from: package-private */
        public final g<K, V> a() {
            g<K, V> gVar = this.f17136a;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (gVar == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            } else if (linkedHashTreeMap.modCount == this.f17138c) {
                this.f17136a = gVar.f17143d;
                this.f17137b = gVar;
                return gVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        public final boolean hasNext() {
            return this.f17136a != LinkedHashTreeMap.this.header;
        }

        public final void remove() {
            g<K, V> gVar = this.f17137b;
            if (gVar != null) {
                LinkedHashTreeMap.this.k(gVar, true);
                this.f17137b = null;
                this.f17138c = LinkedHashTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    static final class g<K, V> implements Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        g<K, V> f17140a;

        /* renamed from: b  reason: collision with root package name */
        g<K, V> f17141b;

        /* renamed from: c  reason: collision with root package name */
        g<K, V> f17142c;

        /* renamed from: d  reason: collision with root package name */
        g<K, V> f17143d;

        /* renamed from: e  reason: collision with root package name */
        g<K, V> f17144e;

        /* renamed from: f  reason: collision with root package name */
        final K f17145f;

        /* renamed from: g  reason: collision with root package name */
        final int f17146g;

        /* renamed from: h  reason: collision with root package name */
        V f17147h;

        /* renamed from: i  reason: collision with root package name */
        int f17148i;

        g() {
            this.f17145f = null;
            this.f17146g = -1;
            this.f17144e = this;
            this.f17143d = this;
        }

        g(g<K, V> gVar, K k10, int i10, g<K, V> gVar2, g<K, V> gVar3) {
            this.f17140a = gVar;
            this.f17145f = k10;
            this.f17146g = i10;
            this.f17148i = 1;
            this.f17143d = gVar2;
            this.f17144e = gVar3;
            gVar3.f17143d = this;
            gVar2.f17144e = this;
        }

        public g<K, V> a() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f17141b; gVar2 != null; gVar2 = gVar2.f17141b) {
                gVar = gVar2;
            }
            return gVar;
        }

        public g<K, V> b() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f17142c; gVar2 != null; gVar2 = gVar2.f17142c) {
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
                K r0 = r3.f17145f
                if (r0 != 0) goto L_0x0012
                java.lang.Object r0 = r4.getKey()
                if (r0 != 0) goto L_0x002e
                goto L_0x001c
            L_0x0012:
                java.lang.Object r2 = r4.getKey()
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L_0x002e
            L_0x001c:
                V r0 = r3.f17147h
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
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.g.equals(java.lang.Object):boolean");
        }

        public K getKey() {
            return this.f17145f;
        }

        public V getValue() {
            return this.f17147h;
        }

        public int hashCode() {
            K k10 = this.f17145f;
            int i10 = 0;
            int hashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f17147h;
            if (v10 != null) {
                i10 = v10.hashCode();
            }
            return hashCode ^ i10;
        }

        public V setValue(V v10) {
            V v11 = this.f17147h;
            this.f17147h = v10;
            return v11;
        }

        public String toString() {
            return this.f17145f + "=" + this.f17147h;
        }
    }

    LinkedHashTreeMap() {
        this((Comparator) null);
    }

    LinkedHashTreeMap(Comparator<? super K> comparator2) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator2 == null ? f17125a : comparator2;
        this.header = new g<>();
        g<K, V>[] gVarArr = new g[16];
        this.table = gVarArr;
        this.threshold = (gVarArr.length / 2) + (gVarArr.length / 4);
    }

    private void c() {
        g<K, V>[] d10 = d(this.table);
        this.table = d10;
        this.threshold = (d10.length / 2) + (d10.length / 4);
    }

    static <K, V> g<K, V>[] d(g<K, V>[] gVarArr) {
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
                    } else if ((a10.f17146g & length) == 0) {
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
                    } else if ((a11.f17146g & length) == 0) {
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

    private boolean e(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void j(g<K, V> gVar, boolean z10) {
        while (gVar != null) {
            g<K, V> gVar2 = gVar.f17141b;
            g<K, V> gVar3 = gVar.f17142c;
            int i10 = 0;
            int i11 = gVar2 != null ? gVar2.f17148i : 0;
            int i12 = gVar3 != null ? gVar3.f17148i : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                g<K, V> gVar4 = gVar3.f17141b;
                g<K, V> gVar5 = gVar3.f17142c;
                int i14 = gVar5 != null ? gVar5.f17148i : 0;
                if (gVar4 != null) {
                    i10 = gVar4.f17148i;
                }
                int i15 = i10 - i14;
                if (i15 != -1 && (i15 != 0 || z10)) {
                    o(gVar3);
                }
                n(gVar);
                if (z10) {
                    return;
                }
            } else if (i13 == 2) {
                g<K, V> gVar6 = gVar2.f17141b;
                g<K, V> gVar7 = gVar2.f17142c;
                int i16 = gVar7 != null ? gVar7.f17148i : 0;
                if (gVar6 != null) {
                    i10 = gVar6.f17148i;
                }
                int i17 = i10 - i16;
                if (i17 != 1 && (i17 != 0 || z10)) {
                    n(gVar2);
                }
                o(gVar);
                if (z10) {
                    return;
                }
            } else if (i13 == 0) {
                gVar.f17148i = i11 + 1;
                if (z10) {
                    return;
                }
            } else {
                gVar.f17148i = Math.max(i11, i12) + 1;
                if (!z10) {
                    return;
                }
            }
            gVar = gVar.f17140a;
        }
    }

    private void m(g<K, V> gVar, g<K, V> gVar2) {
        g<K, V> gVar3 = gVar.f17140a;
        gVar.f17140a = null;
        if (gVar2 != null) {
            gVar2.f17140a = gVar3;
        }
        if (gVar3 == null) {
            int i10 = gVar.f17146g;
            g<K, V>[] gVarArr = this.table;
            gVarArr[i10 & (gVarArr.length - 1)] = gVar2;
        } else if (gVar3.f17141b == gVar) {
            gVar3.f17141b = gVar2;
        } else {
            gVar3.f17142c = gVar2;
        }
    }

    private void n(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f17141b;
        g<K, V> gVar3 = gVar.f17142c;
        g<K, V> gVar4 = gVar3.f17141b;
        g<K, V> gVar5 = gVar3.f17142c;
        gVar.f17142c = gVar4;
        if (gVar4 != null) {
            gVar4.f17140a = gVar;
        }
        m(gVar, gVar3);
        gVar3.f17141b = gVar;
        gVar.f17140a = gVar3;
        int i10 = 0;
        int max = Math.max(gVar2 != null ? gVar2.f17148i : 0, gVar4 != null ? gVar4.f17148i : 0) + 1;
        gVar.f17148i = max;
        if (gVar5 != null) {
            i10 = gVar5.f17148i;
        }
        gVar3.f17148i = Math.max(max, i10) + 1;
    }

    private void o(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f17141b;
        g<K, V> gVar3 = gVar.f17142c;
        g<K, V> gVar4 = gVar2.f17141b;
        g<K, V> gVar5 = gVar2.f17142c;
        gVar.f17141b = gVar5;
        if (gVar5 != null) {
            gVar5.f17140a = gVar;
        }
        m(gVar, gVar2);
        gVar2.f17142c = gVar;
        gVar.f17140a = gVar2;
        int i10 = 0;
        int max = Math.max(gVar3 != null ? gVar3.f17148i : 0, gVar5 != null ? gVar5.f17148i : 0) + 1;
        gVar.f17148i = max;
        if (gVar4 != null) {
            i10 = gVar4.f17148i;
        }
        gVar2.f17148i = Math.max(max, i10) + 1;
    }

    private static int p(int i10) {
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
        g<K, V> gVar2 = gVar.f17143d;
        while (gVar2 != gVar) {
            g<K, V> gVar3 = gVar2.f17143d;
            gVar2.f17144e = null;
            gVar2.f17143d = null;
            gVar2 = gVar3;
        }
        gVar.f17144e = gVar;
        gVar.f17143d = gVar;
    }

    public boolean containsKey(Object obj) {
        return h(obj) != null;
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
    public g<K, V> f(K k10, boolean z10) {
        int i10;
        g<K, V> gVar;
        Comparator<? super K> comparator2 = this.comparator;
        g<K, V>[] gVarArr = this.table;
        int p10 = p(k10.hashCode());
        int length = (gVarArr.length - 1) & p10;
        g<K, V> gVar2 = gVarArr[length];
        if (gVar2 != null) {
            Comparable comparable = comparator2 == f17125a ? (Comparable) k10 : null;
            while (true) {
                K k11 = gVar2.f17145f;
                i10 = comparable != null ? comparable.compareTo(k11) : comparator2.compare(k10, k11);
                if (i10 == 0) {
                    return gVar2;
                }
                g<K, V> gVar3 = i10 < 0 ? gVar2.f17141b : gVar2.f17142c;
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
            gVar = new g<>(gVar4, k10, p10, gVar5, gVar5.f17144e);
            if (i11 < 0) {
                gVar4.f17141b = gVar;
            } else {
                gVar4.f17142c = gVar;
            }
            j(gVar4, true);
        } else if (comparator2 != f17125a || (k10 instanceof Comparable)) {
            gVar = new g<>(gVar4, k10, p10, gVar5, gVar5.f17144e);
            gVarArr[length] = gVar;
        } else {
            throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
        }
        int i12 = this.size;
        this.size = i12 + 1;
        if (i12 > this.threshold) {
            c();
        }
        this.modCount++;
        return gVar;
    }

    /* access modifiers changed from: package-private */
    public g<K, V> g(Map.Entry<?, ?> entry) {
        g<K, V> h10 = h(entry.getKey());
        if (h10 != null && e(h10.f17147h, entry.getValue())) {
            return h10;
        }
        return null;
    }

    public V get(Object obj) {
        g h10 = h(obj);
        if (h10 != null) {
            return h10.f17147h;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public g<K, V> h(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return f(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public void k(g<K, V> gVar, boolean z10) {
        int i10;
        if (z10) {
            g<K, V> gVar2 = gVar.f17144e;
            gVar2.f17143d = gVar.f17143d;
            gVar.f17143d.f17144e = gVar2;
            gVar.f17144e = null;
            gVar.f17143d = null;
        }
        g<K, V> gVar3 = gVar.f17141b;
        g<K, V> gVar4 = gVar.f17142c;
        g<K, V> gVar5 = gVar.f17140a;
        int i11 = 0;
        if (gVar3 == null || gVar4 == null) {
            if (gVar3 != null) {
                m(gVar, gVar3);
                gVar.f17141b = null;
            } else if (gVar4 != null) {
                m(gVar, gVar4);
                gVar.f17142c = null;
            } else {
                m(gVar, (g<K, V>) null);
            }
            j(gVar5, false);
            this.size--;
            this.modCount++;
            return;
        }
        g<K, V> b10 = gVar3.f17148i > gVar4.f17148i ? gVar3.b() : gVar4.a();
        k(b10, false);
        g<K, V> gVar6 = gVar.f17141b;
        if (gVar6 != null) {
            i10 = gVar6.f17148i;
            b10.f17141b = gVar6;
            gVar6.f17140a = b10;
            gVar.f17141b = null;
        } else {
            i10 = 0;
        }
        g<K, V> gVar7 = gVar.f17142c;
        if (gVar7 != null) {
            i11 = gVar7.f17148i;
            b10.f17142c = gVar7;
            gVar7.f17140a = b10;
            gVar.f17142c = null;
        }
        b10.f17148i = Math.max(i10, i11) + 1;
        m(gVar, b10);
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

    /* access modifiers changed from: package-private */
    public g<K, V> l(Object obj) {
        g<K, V> h10 = h(obj);
        if (h10 != null) {
            k(h10, true);
        }
        return h10;
    }

    public V put(K k10, V v10) {
        if (k10 != null) {
            g f10 = f(k10, true);
            V v11 = f10.f17147h;
            f10.f17147h = v10;
            return v11;
        }
        throw new NullPointerException("key == null");
    }

    public V remove(Object obj) {
        g l10 = l(obj);
        if (l10 != null) {
            return l10.f17147h;
        }
        return null;
    }

    public int size() {
        return this.size;
    }
}
