package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ConcurrentModificationException;
import java.util.Map;

public class l<K, V> {

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f5474d = false;

    /* renamed from: e  reason: collision with root package name */
    private static final String f5475e = "ArrayMap";

    /* renamed from: f  reason: collision with root package name */
    private static final boolean f5476f = true;

    /* renamed from: g  reason: collision with root package name */
    private static final int f5477g = 4;

    /* renamed from: h  reason: collision with root package name */
    private static final int f5478h = 10;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    static Object[] f5479i;

    /* renamed from: j  reason: collision with root package name */
    static int f5480j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    static Object[] f5481k;

    /* renamed from: l  reason: collision with root package name */
    static int f5482l;

    /* renamed from: a  reason: collision with root package name */
    int[] f5483a;

    /* renamed from: b  reason: collision with root package name */
    Object[] f5484b;

    /* renamed from: c  reason: collision with root package name */
    int f5485c;

    public l() {
        this.f5483a = g.f5447a;
        this.f5484b = g.f5449c;
        this.f5485c = 0;
    }

    public l(int i10) {
        if (i10 == 0) {
            this.f5483a = g.f5447a;
            this.f5484b = g.f5449c;
        } else {
            c(i10);
        }
        this.f5485c = 0;
    }

    public l(l<K, V> lVar) {
        this();
        if (lVar != null) {
            m(lVar);
        }
    }

    private void c(int i10) {
        if (i10 == 8) {
            synchronized (l.class) {
                Object[] objArr = f5481k;
                if (objArr != null) {
                    this.f5484b = objArr;
                    f5481k = (Object[]) objArr[0];
                    this.f5483a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f5482l--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (l.class) {
                Object[] objArr2 = f5479i;
                if (objArr2 != null) {
                    this.f5484b = objArr2;
                    f5479i = (Object[]) objArr2[0];
                    this.f5483a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f5480j--;
                    return;
                }
            }
        }
        this.f5483a = new int[i10];
        this.f5484b = new Object[(i10 << 1)];
    }

    private static int d(int[] iArr, int i10, int i11) {
        try {
            return g.a(iArr, i10, i11);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void f(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (l.class) {
                if (f5482l < 10) {
                    objArr[0] = f5481k;
                    objArr[1] = iArr;
                    for (int i11 = (i10 << 1) - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    f5481k = objArr;
                    f5482l++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (l.class) {
                if (f5480j < 10) {
                    objArr[0] = f5479i;
                    objArr[1] = iArr;
                    for (int i12 = (i10 << 1) - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    f5479i = objArr;
                    f5480j++;
                }
            }
        }
    }

    public void clear() {
        int i10 = this.f5485c;
        if (i10 > 0) {
            int[] iArr = this.f5483a;
            Object[] objArr = this.f5484b;
            this.f5483a = g.f5447a;
            this.f5484b = g.f5449c;
            this.f5485c = 0;
            f(iArr, objArr, i10);
        }
        if (this.f5485c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(@Nullable Object obj) {
        return h(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return k(obj) >= 0;
    }

    public void e(int i10) {
        int i11 = this.f5485c;
        int[] iArr = this.f5483a;
        if (iArr.length < i10) {
            Object[] objArr = this.f5484b;
            c(i10);
            if (this.f5485c > 0) {
                System.arraycopy(iArr, 0, this.f5483a, 0, i11);
                System.arraycopy(objArr, 0, this.f5484b, 0, i11 << 1);
            }
            f(iArr, objArr, i11);
        }
        if (this.f5485c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (size() != lVar.size()) {
                return false;
            }
            int i10 = 0;
            while (i10 < this.f5485c) {
                try {
                    Object l10 = l(i10);
                    Object p10 = p(i10);
                    Object obj2 = lVar.get(l10);
                    if (p10 == null) {
                        if (obj2 != null || !lVar.containsKey(l10)) {
                            return false;
                        }
                    } else if (!p10.equals(obj2)) {
                        return false;
                    }
                    i10++;
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            int i11 = 0;
            while (i11 < this.f5485c) {
                try {
                    Object l11 = l(i11);
                    Object p11 = p(i11);
                    Object obj3 = map.get(l11);
                    if (p11 == null) {
                        if (obj3 != null || !map.containsKey(l11)) {
                            return false;
                        }
                    } else if (!p11.equals(obj3)) {
                        return false;
                    }
                    i11++;
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public int g(Object obj, int i10) {
        int i11 = this.f5485c;
        if (i11 == 0) {
            return -1;
        }
        int d10 = d(this.f5483a, i11, i10);
        if (d10 < 0 || obj.equals(this.f5484b[d10 << 1])) {
            return d10;
        }
        int i12 = d10 + 1;
        while (i12 < i11 && this.f5483a[i12] == i10) {
            if (obj.equals(this.f5484b[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        int i13 = d10 - 1;
        while (i13 >= 0 && this.f5483a[i13] == i10) {
            if (obj.equals(this.f5484b[i13 << 1])) {
                return i13;
            }
            i13--;
        }
        return ~i12;
    }

    @Nullable
    public V get(Object obj) {
        return getOrDefault(obj, (Object) null);
    }

    public V getOrDefault(Object obj, V v10) {
        int h10 = h(obj);
        return h10 >= 0 ? this.f5484b[(h10 << 1) + 1] : v10;
    }

    public int h(@Nullable Object obj) {
        return obj == null ? j() : g(obj, obj.hashCode());
    }

    public int hashCode() {
        int[] iArr = this.f5483a;
        Object[] objArr = this.f5484b;
        int i10 = this.f5485c;
        int i11 = 1;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            i13 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return i13;
    }

    public boolean isEmpty() {
        return this.f5485c <= 0;
    }

    /* access modifiers changed from: package-private */
    public int j() {
        int i10 = this.f5485c;
        if (i10 == 0) {
            return -1;
        }
        int d10 = d(this.f5483a, i10, 0);
        if (d10 < 0 || this.f5484b[d10 << 1] == null) {
            return d10;
        }
        int i11 = d10 + 1;
        while (i11 < i10 && this.f5483a[i11] == 0) {
            if (this.f5484b[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        int i12 = d10 - 1;
        while (i12 >= 0 && this.f5483a[i12] == 0) {
            if (this.f5484b[i12 << 1] == null) {
                return i12;
            }
            i12--;
        }
        return ~i11;
    }

    /* access modifiers changed from: package-private */
    public int k(Object obj) {
        int i10 = this.f5485c * 2;
        Object[] objArr = this.f5484b;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (obj.equals(objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public K l(int i10) {
        return this.f5484b[i10 << 1];
    }

    public void m(@NonNull l<? extends K, ? extends V> lVar) {
        int i10 = lVar.f5485c;
        e(this.f5485c + i10);
        if (this.f5485c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(lVar.l(i11), lVar.p(i11));
            }
        } else if (i10 > 0) {
            System.arraycopy(lVar.f5483a, 0, this.f5483a, 0, i10);
            System.arraycopy(lVar.f5484b, 0, this.f5484b, 0, i10 << 1);
            this.f5485c = i10;
        }
    }

    public V n(int i10) {
        V[] vArr = this.f5484b;
        int i11 = i10 << 1;
        V v10 = vArr[i11 + 1];
        int i12 = this.f5485c;
        int i13 = 0;
        if (i12 <= 1) {
            f(this.f5483a, vArr, i12);
            this.f5483a = g.f5447a;
            this.f5484b = g.f5449c;
        } else {
            int i14 = i12 - 1;
            int[] iArr = this.f5483a;
            int i15 = 8;
            if (iArr.length <= 8 || i12 >= iArr.length / 3) {
                if (i10 < i14) {
                    int i16 = i10 + 1;
                    int i17 = i14 - i10;
                    System.arraycopy(iArr, i16, iArr, i10, i17);
                    Object[] objArr = this.f5484b;
                    System.arraycopy(objArr, i16 << 1, objArr, i11, i17 << 1);
                }
                Object[] objArr2 = this.f5484b;
                int i18 = i14 << 1;
                objArr2[i18] = null;
                objArr2[i18 + 1] = null;
            } else {
                if (i12 > 8) {
                    i15 = i12 + (i12 >> 1);
                }
                c(i15);
                if (i12 == this.f5485c) {
                    if (i10 > 0) {
                        System.arraycopy(iArr, 0, this.f5483a, 0, i10);
                        System.arraycopy(vArr, 0, this.f5484b, 0, i11);
                    }
                    if (i10 < i14) {
                        int i19 = i10 + 1;
                        int i20 = i14 - i10;
                        System.arraycopy(iArr, i19, this.f5483a, i10, i20);
                        System.arraycopy(vArr, i19 << 1, this.f5484b, i11, i20 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
            i13 = i14;
        }
        if (i12 == this.f5485c) {
            this.f5485c = i13;
            return v10;
        }
        throw new ConcurrentModificationException();
    }

    public V o(int i10, V v10) {
        int i11 = (i10 << 1) + 1;
        V[] vArr = this.f5484b;
        V v11 = vArr[i11];
        vArr[i11] = v10;
        return v11;
    }

    public V p(int i10) {
        return this.f5484b[(i10 << 1) + 1];
    }

    @Nullable
    public V put(K k10, V v10) {
        int i10;
        int i11;
        int i12 = this.f5485c;
        if (k10 == null) {
            i11 = j();
            i10 = 0;
        } else {
            int hashCode = k10.hashCode();
            i10 = hashCode;
            i11 = g(k10, hashCode);
        }
        if (i11 >= 0) {
            int i13 = (i11 << 1) + 1;
            V[] vArr = this.f5484b;
            V v11 = vArr[i13];
            vArr[i13] = v10;
            return v11;
        }
        int i14 = ~i11;
        int[] iArr = this.f5483a;
        if (i12 >= iArr.length) {
            int i15 = 8;
            if (i12 >= 8) {
                i15 = (i12 >> 1) + i12;
            } else if (i12 < 4) {
                i15 = 4;
            }
            Object[] objArr = this.f5484b;
            c(i15);
            if (i12 == this.f5485c) {
                int[] iArr2 = this.f5483a;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr, 0, this.f5484b, 0, objArr.length);
                }
                f(iArr, objArr, i12);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i14 < i12) {
            int[] iArr3 = this.f5483a;
            int i16 = i14 + 1;
            System.arraycopy(iArr3, i14, iArr3, i16, i12 - i14);
            Object[] objArr2 = this.f5484b;
            System.arraycopy(objArr2, i14 << 1, objArr2, i16 << 1, (this.f5485c - i14) << 1);
        }
        int i17 = this.f5485c;
        if (i12 == i17) {
            int[] iArr4 = this.f5483a;
            if (i14 < iArr4.length) {
                iArr4[i14] = i10;
                Object[] objArr3 = this.f5484b;
                int i18 = i14 << 1;
                objArr3[i18] = k10;
                objArr3[i18 + 1] = v10;
                this.f5485c = i17 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Nullable
    public V putIfAbsent(K k10, V v10) {
        V v11 = get(k10);
        return v11 == null ? put(k10, v10) : v11;
    }

    @Nullable
    public V remove(Object obj) {
        int h10 = h(obj);
        if (h10 >= 0) {
            return n(h10);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int h10 = h(obj);
        if (h10 < 0) {
            return false;
        }
        Object p10 = p(h10);
        if (obj2 != p10 && (obj2 == null || !obj2.equals(p10))) {
            return false;
        }
        n(h10);
        return true;
    }

    @Nullable
    public V replace(K k10, V v10) {
        int h10 = h(k10);
        if (h10 >= 0) {
            return o(h10, v10);
        }
        return null;
    }

    public boolean replace(K k10, V v10, V v11) {
        int h10 = h(k10);
        if (h10 < 0) {
            return false;
        }
        V p10 = p(h10);
        if (p10 != v10 && (v10 == null || !v10.equals(p10))) {
            return false;
        }
        o(h10, v11);
        return true;
    }

    public int size() {
        return this.f5485c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f5485c * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f5485c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object l10 = l(i10);
            if (l10 != this) {
                sb2.append(l10);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object p10 = p(i10);
            if (p10 != this) {
                sb2.append(p10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
