package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

public class e0<T> {

    /* renamed from: j  reason: collision with root package name */
    public static final int f13400j = -1;

    /* renamed from: k  reason: collision with root package name */
    private static final int f13401k = 10;

    /* renamed from: l  reason: collision with root package name */
    private static final int f13402l = 10;

    /* renamed from: m  reason: collision with root package name */
    private static final int f13403m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f13404n = 2;

    /* renamed from: o  reason: collision with root package name */
    private static final int f13405o = 4;

    /* renamed from: a  reason: collision with root package name */
    T[] f13406a;

    /* renamed from: b  reason: collision with root package name */
    private T[] f13407b;

    /* renamed from: c  reason: collision with root package name */
    private int f13408c;

    /* renamed from: d  reason: collision with root package name */
    private int f13409d;

    /* renamed from: e  reason: collision with root package name */
    private int f13410e;

    /* renamed from: f  reason: collision with root package name */
    private b f13411f;

    /* renamed from: g  reason: collision with root package name */
    private a f13412g;

    /* renamed from: h  reason: collision with root package name */
    private int f13413h;

    /* renamed from: i  reason: collision with root package name */
    private final Class<T> f13414i;

    public static class a<T2> extends b<T2> {

        /* renamed from: a  reason: collision with root package name */
        final b<T2> f13415a;

        /* renamed from: b  reason: collision with root package name */
        private final f f13416b;

        public a(b<T2> bVar) {
            this.f13415a = bVar;
            this.f13416b = new f(bVar);
        }

        public void a(int i10, int i11) {
            this.f13416b.a(i10, i11);
        }

        public void b(int i10, int i11) {
            this.f13416b.b(i10, i11);
        }

        public void c(int i10, int i11, Object obj) {
            this.f13416b.c(i10, i11, obj);
        }

        public int compare(T2 t22, T2 t23) {
            return this.f13415a.compare(t22, t23);
        }

        public void d(int i10, int i11) {
            this.f13416b.d(i10, i11);
        }

        public boolean e(T2 t22, T2 t23) {
            return this.f13415a.e(t22, t23);
        }

        public boolean f(T2 t22, T2 t23) {
            return this.f13415a.f(t22, t23);
        }

        @Nullable
        public Object g(T2 t22, T2 t23) {
            return this.f13415a.g(t22, t23);
        }

        public void h(int i10, int i11) {
            this.f13416b.c(i10, i11, (Object) null);
        }

        public void i() {
            this.f13416b.e();
        }
    }

    public static abstract class b<T2> implements Comparator<T2>, u {
        public void c(int i10, int i11, Object obj) {
            h(i10, i11);
        }

        public abstract int compare(T2 t22, T2 t23);

        public abstract boolean e(T2 t22, T2 t23);

        public abstract boolean f(T2 t22, T2 t23);

        @Nullable
        public Object g(T2 t22, T2 t23) {
            return null;
        }

        public abstract void h(int i10, int i11);
    }

    public e0(@NonNull Class<T> cls, @NonNull b<T> bVar) {
        this(cls, bVar, 10);
    }

    public e0(@NonNull Class<T> cls, @NonNull b<T> bVar, int i10) {
        this.f13414i = cls;
        this.f13406a = (Object[]) Array.newInstance(cls, i10);
        this.f13411f = bVar;
        this.f13413h = 0;
    }

    private void A(@NonNull T[] tArr) {
        boolean z10 = !(this.f13411f instanceof a);
        if (z10) {
            h();
        }
        this.f13408c = 0;
        this.f13409d = this.f13413h;
        this.f13407b = this.f13406a;
        this.f13410e = 0;
        int D = D(tArr);
        this.f13406a = (Object[]) Array.newInstance(this.f13414i, D);
        while (true) {
            int i10 = this.f13410e;
            if (i10 >= D && this.f13408c >= this.f13409d) {
                break;
            }
            int i11 = this.f13408c;
            int i12 = this.f13409d;
            if (i11 >= i12) {
                int i13 = D - i10;
                System.arraycopy(tArr, i10, this.f13406a, i10, i13);
                this.f13410e += i13;
                this.f13413h += i13;
                this.f13411f.a(i10, i13);
                break;
            } else if (i10 >= D) {
                int i14 = i12 - i11;
                this.f13413h -= i14;
                this.f13411f.b(i10, i14);
                break;
            } else {
                T t10 = this.f13407b[i11];
                T t11 = tArr[i10];
                int compare = this.f13411f.compare(t10, t11);
                if (compare < 0) {
                    B();
                } else {
                    if (compare <= 0) {
                        if (!this.f13411f.f(t10, t11)) {
                            B();
                        } else {
                            T[] tArr2 = this.f13406a;
                            int i15 = this.f13410e;
                            tArr2[i15] = t11;
                            this.f13408c++;
                            this.f13410e = i15 + 1;
                            if (!this.f13411f.e(t10, t11)) {
                                b bVar = this.f13411f;
                                bVar.c(this.f13410e - 1, 1, bVar.g(t10, t11));
                            }
                        }
                    }
                    z(t11);
                }
            }
        }
        this.f13407b = null;
        if (z10) {
            k();
        }
    }

    private void B() {
        this.f13413h--;
        this.f13408c++;
        this.f13411f.b(this.f13410e, 1);
    }

    private int D(@NonNull T[] tArr) {
        if (tArr.length == 0) {
            return 0;
        }
        Arrays.sort(tArr, this.f13411f);
        int i10 = 0;
        int i11 = 1;
        for (int i12 = 1; i12 < tArr.length; i12++) {
            T t10 = tArr[i12];
            if (this.f13411f.compare(tArr[i10], t10) == 0) {
                int m10 = m(t10, tArr, i10, i11);
                if (m10 != -1) {
                    tArr[m10] = t10;
                } else {
                    if (i11 != i12) {
                        tArr[i11] = t10;
                    }
                    i11++;
                }
            } else {
                if (i11 != i12) {
                    tArr[i11] = t10;
                }
                i10 = i11;
                i11++;
            }
        }
        return i11;
    }

    private void E() {
        if (this.f13407b != null) {
            throw new IllegalStateException("Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.");
        }
    }

    private int b(T t10, boolean z10) {
        int l10 = l(t10, this.f13406a, 0, this.f13413h, 1);
        if (l10 == -1) {
            l10 = 0;
        } else if (l10 < this.f13413h) {
            T t11 = this.f13406a[l10];
            if (this.f13411f.f(t11, t10)) {
                if (this.f13411f.e(t11, t10)) {
                    this.f13406a[l10] = t10;
                    return l10;
                }
                this.f13406a[l10] = t10;
                b bVar = this.f13411f;
                bVar.c(l10, 1, bVar.g(t11, t10));
                return l10;
            }
        }
        g(l10, t10);
        if (z10) {
            this.f13411f.a(l10, 1);
        }
        return l10;
    }

    private void f(T[] tArr) {
        if (tArr.length >= 1) {
            int D = D(tArr);
            if (this.f13413h == 0) {
                this.f13406a = tArr;
                this.f13413h = D;
                this.f13411f.a(0, D);
                return;
            }
            q(tArr, D);
        }
    }

    private void g(int i10, T t10) {
        int i11 = this.f13413h;
        if (i10 <= i11) {
            T[] tArr = this.f13406a;
            if (i11 == tArr.length) {
                T[] tArr2 = (Object[]) Array.newInstance(this.f13414i, tArr.length + 10);
                System.arraycopy(this.f13406a, 0, tArr2, 0, i10);
                tArr2[i10] = t10;
                System.arraycopy(this.f13406a, i10, tArr2, i10 + 1, this.f13413h - i10);
                this.f13406a = tArr2;
            } else {
                System.arraycopy(tArr, i10, tArr, i10 + 1, i11 - i10);
                this.f13406a[i10] = t10;
            }
            this.f13413h++;
            return;
        }
        throw new IndexOutOfBoundsException("cannot add item to " + i10 + " because size is " + this.f13413h);
    }

    private T[] j(T[] tArr) {
        T[] tArr2 = (Object[]) Array.newInstance(this.f13414i, tArr.length);
        System.arraycopy(tArr, 0, tArr2, 0, tArr.length);
        return tArr2;
    }

    private int l(T t10, T[] tArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            int i13 = (i10 + i11) / 2;
            T t11 = tArr[i13];
            int compare = this.f13411f.compare(t11, t10);
            if (compare < 0) {
                i10 = i13 + 1;
            } else if (compare != 0) {
                i11 = i13;
            } else if (this.f13411f.f(t11, t10)) {
                return i13;
            } else {
                int p10 = p(t10, i13, i10, i11);
                return i12 == 1 ? p10 == -1 ? i13 : p10 : p10;
            }
        }
        if (i12 == 1) {
            return i10;
        }
        return -1;
    }

    private int m(T t10, T[] tArr, int i10, int i11) {
        while (i10 < i11) {
            if (this.f13411f.f(tArr[i10], t10)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    private int p(T t10, int i10, int i11, int i12) {
        T t11;
        int i13 = i10 - 1;
        while (i13 >= i11) {
            T t12 = this.f13406a[i13];
            if (this.f13411f.compare(t12, t10) != 0) {
                break;
            } else if (this.f13411f.f(t12, t10)) {
                return i13;
            } else {
                i13--;
            }
        }
        do {
            i10++;
            if (i10 >= i12) {
                return -1;
            }
            t11 = this.f13406a[i10];
            if (this.f13411f.compare(t11, t10) != 0) {
                return -1;
            }
        } while (!this.f13411f.f(t11, t10));
        return i10;
    }

    private void q(T[] tArr, int i10) {
        boolean z10 = !(this.f13411f instanceof a);
        if (z10) {
            h();
        }
        this.f13407b = this.f13406a;
        int i11 = 0;
        this.f13408c = 0;
        int i12 = this.f13413h;
        this.f13409d = i12;
        this.f13406a = (Object[]) Array.newInstance(this.f13414i, i12 + i10 + 10);
        this.f13410e = 0;
        while (true) {
            int i13 = this.f13408c;
            int i14 = this.f13409d;
            if (i13 >= i14 && i11 >= i10) {
                break;
            } else if (i13 == i14) {
                int i15 = i10 - i11;
                System.arraycopy(tArr, i11, this.f13406a, this.f13410e, i15);
                int i16 = this.f13410e + i15;
                this.f13410e = i16;
                this.f13413h += i15;
                this.f13411f.a(i16 - i15, i15);
                break;
            } else if (i11 == i10) {
                int i17 = i14 - i13;
                System.arraycopy(this.f13407b, i13, this.f13406a, this.f13410e, i17);
                this.f13410e += i17;
                break;
            } else {
                T t10 = this.f13407b[i13];
                T t11 = tArr[i11];
                int compare = this.f13411f.compare(t10, t11);
                if (compare > 0) {
                    T[] tArr2 = this.f13406a;
                    int i18 = this.f13410e;
                    int i19 = i18 + 1;
                    this.f13410e = i19;
                    tArr2[i18] = t11;
                    this.f13413h++;
                    i11++;
                    this.f13411f.a(i19 - 1, 1);
                } else if (compare != 0 || !this.f13411f.f(t10, t11)) {
                    T[] tArr3 = this.f13406a;
                    int i20 = this.f13410e;
                    this.f13410e = i20 + 1;
                    tArr3[i20] = t10;
                    this.f13408c++;
                } else {
                    T[] tArr4 = this.f13406a;
                    int i21 = this.f13410e;
                    this.f13410e = i21 + 1;
                    tArr4[i21] = t11;
                    i11++;
                    this.f13408c++;
                    if (!this.f13411f.e(t10, t11)) {
                        b bVar = this.f13411f;
                        bVar.c(this.f13410e - 1, 1, bVar.g(t10, t11));
                    }
                }
            }
        }
        this.f13407b = null;
        if (z10) {
            k();
        }
    }

    private boolean t(T t10, boolean z10) {
        int l10 = l(t10, this.f13406a, 0, this.f13413h, 2);
        if (l10 == -1) {
            return false;
        }
        v(l10, z10);
        return true;
    }

    private void v(int i10, boolean z10) {
        T[] tArr = this.f13406a;
        System.arraycopy(tArr, i10 + 1, tArr, i10, (this.f13413h - i10) - 1);
        int i11 = this.f13413h - 1;
        this.f13413h = i11;
        this.f13406a[i11] = null;
        if (z10) {
            this.f13411f.b(i10, 1);
        }
    }

    private void z(T t10) {
        T[] tArr = this.f13406a;
        int i10 = this.f13410e;
        tArr[i10] = t10;
        int i11 = i10 + 1;
        this.f13410e = i11;
        this.f13413h++;
        this.f13411f.a(i11 - 1, 1);
    }

    public int C() {
        return this.f13413h;
    }

    public void F(int i10, T t10) {
        E();
        T n10 = n(i10);
        boolean z10 = n10 == t10 || !this.f13411f.e(n10, t10);
        if (n10 == t10 || this.f13411f.compare(n10, t10) != 0) {
            if (z10) {
                b bVar = this.f13411f;
                bVar.c(i10, 1, bVar.g(n10, t10));
            }
            v(i10, false);
            int b10 = b(t10, false);
            if (i10 != b10) {
                this.f13411f.d(i10, b10);
                return;
            }
            return;
        }
        this.f13406a[i10] = t10;
        if (z10) {
            b bVar2 = this.f13411f;
            bVar2.c(i10, 1, bVar2.g(n10, t10));
        }
    }

    public int a(T t10) {
        E();
        return b(t10, true);
    }

    public void c(@NonNull Collection<T> collection) {
        e(collection.toArray((Object[]) Array.newInstance(this.f13414i, collection.size())), true);
    }

    public void d(@NonNull T... tArr) {
        e(tArr, false);
    }

    public void e(@NonNull T[] tArr, boolean z10) {
        E();
        if (tArr.length != 0) {
            if (z10) {
                f(tArr);
            } else {
                f(j(tArr));
            }
        }
    }

    public void h() {
        E();
        b bVar = this.f13411f;
        if (!(bVar instanceof a)) {
            if (this.f13412g == null) {
                this.f13412g = new a(bVar);
            }
            this.f13411f = this.f13412g;
        }
    }

    public void i() {
        E();
        int i10 = this.f13413h;
        if (i10 != 0) {
            Arrays.fill(this.f13406a, 0, i10, (Object) null);
            this.f13413h = 0;
            this.f13411f.b(0, i10);
        }
    }

    public void k() {
        E();
        b bVar = this.f13411f;
        if (bVar instanceof a) {
            ((a) bVar).i();
        }
        b bVar2 = this.f13411f;
        a aVar = this.f13412g;
        if (bVar2 == aVar) {
            this.f13411f = aVar.f13415a;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000a, code lost:
        r1 = r3.f13410e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public T n(int r4) throws java.lang.IndexOutOfBoundsException {
        /*
            r3 = this;
            int r0 = r3.f13413h
            if (r4 >= r0) goto L_0x001a
            if (r4 < 0) goto L_0x001a
            T[] r0 = r3.f13407b
            if (r0 == 0) goto L_0x0015
            int r1 = r3.f13410e
            if (r4 < r1) goto L_0x0015
            int r4 = r4 - r1
            int r1 = r3.f13408c
            int r4 = r4 + r1
            r4 = r0[r4]
            return r4
        L_0x0015:
            T[] r0 = r3.f13406a
            r4 = r0[r4]
            return r4
        L_0x001a:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Asked to get item at "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = " but size is "
            r1.append(r4)
            int r4 = r3.f13413h
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.e0.n(int):java.lang.Object");
    }

    public int o(T t10) {
        if (this.f13407b != null) {
            int l10 = l(t10, this.f13406a, 0, this.f13410e, 4);
            if (l10 != -1) {
                return l10;
            }
            int l11 = l(t10, this.f13407b, this.f13408c, this.f13409d, 4);
            if (l11 != -1) {
                return (l11 - this.f13408c) + this.f13410e;
            }
            return -1;
        }
        return l(t10, this.f13406a, 0, this.f13413h, 4);
    }

    public void r(int i10) {
        E();
        Object n10 = n(i10);
        v(i10, false);
        int b10 = b(n10, false);
        if (i10 != b10) {
            this.f13411f.d(i10, b10);
        }
    }

    public boolean s(T t10) {
        E();
        return t(t10, true);
    }

    public T u(int i10) {
        E();
        T n10 = n(i10);
        v(i10, true);
        return n10;
    }

    public void w(@NonNull Collection<T> collection) {
        y(collection.toArray((Object[]) Array.newInstance(this.f13414i, collection.size())), true);
    }

    public void x(@NonNull T... tArr) {
        y(tArr, false);
    }

    public void y(@NonNull T[] tArr, boolean z10) {
        E();
        if (z10) {
            A(tArr);
        } else {
            A(j(tArr));
        }
    }
}
