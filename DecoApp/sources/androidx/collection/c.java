package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class c<E> implements Collection<E>, Set<E> {

    /* renamed from: e  reason: collision with root package name */
    private static final boolean f5424e = false;

    /* renamed from: f  reason: collision with root package name */
    private static final String f5425f = "ArraySet";

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f5426g = new int[0];

    /* renamed from: h  reason: collision with root package name */
    private static final Object[] f5427h = new Object[0];

    /* renamed from: i  reason: collision with root package name */
    private static final int f5428i = 4;

    /* renamed from: j  reason: collision with root package name */
    private static final int f5429j = 10;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private static Object[] f5430k;

    /* renamed from: l  reason: collision with root package name */
    private static int f5431l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private static Object[] f5432m;

    /* renamed from: n  reason: collision with root package name */
    private static int f5433n;

    /* renamed from: a  reason: collision with root package name */
    private int[] f5434a;

    /* renamed from: b  reason: collision with root package name */
    Object[] f5435b;

    /* renamed from: c  reason: collision with root package name */
    int f5436c;

    /* renamed from: d  reason: collision with root package name */
    private k<E, E> f5437d;

    class a extends k<E, E> {
        a() {
        }

        /* access modifiers changed from: protected */
        public void a() {
            c.this.clear();
        }

        /* access modifiers changed from: protected */
        public Object b(int i10, int i11) {
            return c.this.f5435b[i10];
        }

        /* access modifiers changed from: protected */
        public Map<E, E> c() {
            throw new UnsupportedOperationException("not a map");
        }

        /* access modifiers changed from: protected */
        public int d() {
            return c.this.f5436c;
        }

        /* access modifiers changed from: protected */
        public int e(Object obj) {
            return c.this.indexOf(obj);
        }

        /* access modifiers changed from: protected */
        public int f(Object obj) {
            return c.this.indexOf(obj);
        }

        /* access modifiers changed from: protected */
        public void g(E e10, E e11) {
            c.this.add(e10);
        }

        /* access modifiers changed from: protected */
        public void h(int i10) {
            c.this.o(i10);
        }

        /* access modifiers changed from: protected */
        public E i(int i10, E e10) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public c() {
        this(0);
    }

    public c(int i10) {
        if (i10 == 0) {
            this.f5434a = f5426g;
            this.f5435b = f5427h;
        } else {
            c(i10);
        }
        this.f5436c = 0;
    }

    public c(@Nullable c<E> cVar) {
        this();
        if (cVar != null) {
            b(cVar);
        }
    }

    public c(@Nullable Collection<E> collection) {
        this();
        if (collection != null) {
            addAll(collection);
        }
    }

    private void c(int i10) {
        if (i10 == 8) {
            synchronized (c.class) {
                Object[] objArr = f5432m;
                if (objArr != null) {
                    this.f5435b = objArr;
                    f5432m = (Object[]) objArr[0];
                    this.f5434a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f5433n--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (c.class) {
                Object[] objArr2 = f5430k;
                if (objArr2 != null) {
                    this.f5435b = objArr2;
                    f5430k = (Object[]) objArr2[0];
                    this.f5434a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f5431l--;
                    return;
                }
            }
        }
        this.f5434a = new int[i10];
        this.f5435b = new Object[i10];
    }

    private static void f(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                if (f5433n < 10) {
                    objArr[0] = f5432m;
                    objArr[1] = iArr;
                    for (int i11 = i10 - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    f5432m = objArr;
                    f5433n++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (c.class) {
                if (f5431l < 10) {
                    objArr[0] = f5430k;
                    objArr[1] = iArr;
                    for (int i12 = i10 - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    f5430k = objArr;
                    f5431l++;
                }
            }
        }
    }

    private k<E, E> i() {
        if (this.f5437d == null) {
            this.f5437d = new a();
        }
        return this.f5437d;
    }

    private int k(Object obj, int i10) {
        int i11 = this.f5436c;
        if (i11 == 0) {
            return -1;
        }
        int a10 = g.a(this.f5434a, i11, i10);
        if (a10 < 0 || obj.equals(this.f5435b[a10])) {
            return a10;
        }
        int i12 = a10 + 1;
        while (i12 < i11 && this.f5434a[i12] == i10) {
            if (obj.equals(this.f5435b[i12])) {
                return i12;
            }
            i12++;
        }
        int i13 = a10 - 1;
        while (i13 >= 0 && this.f5434a[i13] == i10) {
            if (obj.equals(this.f5435b[i13])) {
                return i13;
            }
            i13--;
        }
        return ~i12;
    }

    private int m() {
        int i10 = this.f5436c;
        if (i10 == 0) {
            return -1;
        }
        int a10 = g.a(this.f5434a, i10, 0);
        if (a10 < 0 || this.f5435b[a10] == null) {
            return a10;
        }
        int i11 = a10 + 1;
        while (i11 < i10 && this.f5434a[i11] == 0) {
            if (this.f5435b[i11] == null) {
                return i11;
            }
            i11++;
        }
        int i12 = a10 - 1;
        while (i12 >= 0 && this.f5434a[i12] == 0) {
            if (this.f5435b[i12] == null) {
                return i12;
            }
            i12--;
        }
        return ~i11;
    }

    public boolean add(@Nullable E e10) {
        int i10;
        int i11;
        if (e10 == null) {
            i11 = m();
            i10 = 0;
        } else {
            int hashCode = e10.hashCode();
            i10 = hashCode;
            i11 = k(e10, hashCode);
        }
        if (i11 >= 0) {
            return false;
        }
        int i12 = ~i11;
        int i13 = this.f5436c;
        int[] iArr = this.f5434a;
        if (i13 >= iArr.length) {
            int i14 = 8;
            if (i13 >= 8) {
                i14 = (i13 >> 1) + i13;
            } else if (i13 < 4) {
                i14 = 4;
            }
            Object[] objArr = this.f5435b;
            c(i14);
            int[] iArr2 = this.f5434a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f5435b, 0, objArr.length);
            }
            f(iArr, objArr, this.f5436c);
        }
        int i15 = this.f5436c;
        if (i12 < i15) {
            int[] iArr3 = this.f5434a;
            int i16 = i12 + 1;
            System.arraycopy(iArr3, i12, iArr3, i16, i15 - i12);
            Object[] objArr2 = this.f5435b;
            System.arraycopy(objArr2, i12, objArr2, i16, this.f5436c - i12);
        }
        this.f5434a[i12] = i10;
        this.f5435b[i12] = e10;
        this.f5436c++;
        return true;
    }

    public boolean addAll(@NonNull Collection<? extends E> collection) {
        d(this.f5436c + collection.size());
        boolean z10 = false;
        for (Object add : collection) {
            z10 |= add(add);
        }
        return z10;
    }

    public void b(@NonNull c<? extends E> cVar) {
        int i10 = cVar.f5436c;
        d(this.f5436c + i10);
        if (this.f5436c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                add(cVar.p(i11));
            }
        } else if (i10 > 0) {
            System.arraycopy(cVar.f5434a, 0, this.f5434a, 0, i10);
            System.arraycopy(cVar.f5435b, 0, this.f5435b, 0, i10);
            this.f5436c = i10;
        }
    }

    public void clear() {
        int i10 = this.f5436c;
        if (i10 != 0) {
            f(this.f5434a, this.f5435b, i10);
            this.f5434a = f5426g;
            this.f5435b = f5427h;
            this.f5436c = 0;
        }
    }

    public boolean contains(@Nullable Object obj) {
        return indexOf(obj) >= 0;
    }

    public boolean containsAll(@NonNull Collection<?> collection) {
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public void d(int i10) {
        int[] iArr = this.f5434a;
        if (iArr.length < i10) {
            Object[] objArr = this.f5435b;
            c(i10);
            int i11 = this.f5436c;
            if (i11 > 0) {
                System.arraycopy(iArr, 0, this.f5434a, 0, i11);
                System.arraycopy(objArr, 0, this.f5435b, 0, this.f5436c);
            }
            f(iArr, objArr, this.f5436c);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            int i10 = 0;
            while (i10 < this.f5436c) {
                try {
                    if (!set.contains(p(i10))) {
                        return false;
                    }
                    i10++;
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        int[] iArr = this.f5434a;
        int i10 = this.f5436c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    public int indexOf(@Nullable Object obj) {
        return obj == null ? m() : k(obj, obj.hashCode());
    }

    public boolean isEmpty() {
        return this.f5436c <= 0;
    }

    public Iterator<E> iterator() {
        return i().m().iterator();
    }

    public boolean n(@NonNull c<? extends E> cVar) {
        int i10 = cVar.f5436c;
        int i11 = this.f5436c;
        for (int i12 = 0; i12 < i10; i12++) {
            remove(cVar.p(i12));
        }
        return i11 != this.f5436c;
    }

    public E o(int i10) {
        E[] eArr = this.f5435b;
        E e10 = eArr[i10];
        int i11 = this.f5436c;
        if (i11 <= 1) {
            f(this.f5434a, eArr, i11);
            this.f5434a = f5426g;
            this.f5435b = f5427h;
            this.f5436c = 0;
        } else {
            int[] iArr = this.f5434a;
            int i12 = 8;
            if (iArr.length <= 8 || i11 >= iArr.length / 3) {
                int i13 = i11 - 1;
                this.f5436c = i13;
                if (i10 < i13) {
                    int i14 = i10 + 1;
                    System.arraycopy(iArr, i14, iArr, i10, i13 - i10);
                    Object[] objArr = this.f5435b;
                    System.arraycopy(objArr, i14, objArr, i10, this.f5436c - i10);
                }
                this.f5435b[this.f5436c] = null;
            } else {
                if (i11 > 8) {
                    i12 = i11 + (i11 >> 1);
                }
                c(i12);
                this.f5436c--;
                if (i10 > 0) {
                    System.arraycopy(iArr, 0, this.f5434a, 0, i10);
                    System.arraycopy(eArr, 0, this.f5435b, 0, i10);
                }
                int i15 = this.f5436c;
                if (i10 < i15) {
                    int i16 = i10 + 1;
                    System.arraycopy(iArr, i16, this.f5434a, i10, i15 - i10);
                    System.arraycopy(eArr, i16, this.f5435b, i10, this.f5436c - i10);
                }
            }
        }
        return e10;
    }

    @Nullable
    public E p(int i10) {
        return this.f5435b[i10];
    }

    public boolean remove(@Nullable Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        o(indexOf);
        return true;
    }

    public boolean removeAll(@NonNull Collection<?> collection) {
        boolean z10 = false;
        for (Object remove : collection) {
            z10 |= remove(remove);
        }
        return z10;
    }

    public boolean retainAll(@NonNull Collection<?> collection) {
        boolean z10 = false;
        for (int i10 = this.f5436c - 1; i10 >= 0; i10--) {
            if (!collection.contains(this.f5435b[i10])) {
                o(i10);
                z10 = true;
            }
        }
        return z10;
    }

    public int size() {
        return this.f5436c;
    }

    @NonNull
    public Object[] toArray() {
        int i10 = this.f5436c;
        Object[] objArr = new Object[i10];
        System.arraycopy(this.f5435b, 0, objArr, 0, i10);
        return objArr;
    }

    @NonNull
    public <T> T[] toArray(@NonNull T[] tArr) {
        if (tArr.length < this.f5436c) {
            tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f5436c);
        }
        System.arraycopy(this.f5435b, 0, tArr, 0, this.f5436c);
        int length = tArr.length;
        int i10 = this.f5436c;
        if (length > i10) {
            tArr[i10] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f5436c * 14);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f5436c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object p10 = p(i10);
            if (p10 != this) {
                sb2.append(p10);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
