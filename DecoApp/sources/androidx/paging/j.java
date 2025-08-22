package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

final class j<T> extends AbstractList<T> {

    /* renamed from: j  reason: collision with root package name */
    private static final List f12940j = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    private int f12941a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<List<T>> f12942b;

    /* renamed from: c  reason: collision with root package name */
    private int f12943c;

    /* renamed from: d  reason: collision with root package name */
    private int f12944d;

    /* renamed from: e  reason: collision with root package name */
    private int f12945e;

    /* renamed from: f  reason: collision with root package name */
    private int f12946f;

    /* renamed from: g  reason: collision with root package name */
    private int f12947g;

    /* renamed from: h  reason: collision with root package name */
    private int f12948h;

    /* renamed from: i  reason: collision with root package name */
    private int f12949i;

    interface a {
        void b(int i10, int i11);

        void c(int i10, int i11);

        void d(int i10, int i11);

        void f(int i10, int i11, int i12);

        void i();

        void k(int i10, int i11, int i12);

        void m(int i10);

        void n(int i10);

        void o();
    }

    j() {
        this.f12941a = 0;
        this.f12942b = new ArrayList<>();
        this.f12943c = 0;
        this.f12944d = 0;
        this.f12945e = 0;
        this.f12946f = 0;
        this.f12947g = 1;
        this.f12948h = 0;
        this.f12949i = 0;
    }

    j(int i10, List<T> list, int i11) {
        this();
        H(i10, list, i11, 0);
    }

    private j(j<T> jVar) {
        this.f12941a = jVar.f12941a;
        this.f12942b = new ArrayList<>(jVar.f12942b);
        this.f12943c = jVar.f12943c;
        this.f12944d = jVar.f12944d;
        this.f12945e = jVar.f12945e;
        this.f12946f = jVar.f12946f;
        this.f12947g = jVar.f12947g;
        this.f12948h = jVar.f12948h;
        this.f12949i = jVar.f12949i;
    }

    private void H(int i10, List<T> list, int i11, int i12) {
        this.f12941a = i10;
        this.f12942b.clear();
        this.f12942b.add(list);
        this.f12943c = i11;
        this.f12944d = i12;
        int size = list.size();
        this.f12945e = size;
        this.f12946f = size;
        this.f12947g = list.size();
        this.f12948h = 0;
        this.f12949i = 0;
    }

    private boolean S(int i10, int i11, int i12) {
        List list = this.f12942b.get(i12);
        return list == null || (this.f12945e > i10 && this.f12942b.size() > 2 && list != f12940j && this.f12945e - list.size() >= i11);
    }

    /* access modifiers changed from: package-private */
    public int E() {
        return this.f12943c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0010, code lost:
        r4 = r2.f12942b.get(r4 - r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean G(int r3, int r4) {
        /*
            r2 = this;
            int r0 = r2.f12941a
            int r0 = r0 / r3
            r3 = 0
            if (r4 < r0) goto L_0x0020
            java.util.ArrayList<java.util.List<T>> r1 = r2.f12942b
            int r1 = r1.size()
            int r1 = r1 + r0
            if (r4 < r1) goto L_0x0010
            goto L_0x0020
        L_0x0010:
            java.util.ArrayList<java.util.List<T>> r1 = r2.f12942b
            int r4 = r4 - r0
            java.lang.Object r4 = r1.get(r4)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L_0x0020
            java.util.List r0 = f12940j
            if (r4 == r0) goto L_0x0020
            r3 = 1
        L_0x0020:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.j.G(int, int):boolean");
    }

    /* access modifiers changed from: package-private */
    public void J(int i10, @NonNull List<T> list, int i11, int i12, @NonNull a aVar) {
        H(i10, list, i11, i12);
        aVar.m(size());
    }

    /* access modifiers changed from: package-private */
    public void K(int i10, @NonNull List<T> list, int i11, int i12, int i13, @NonNull a aVar) {
        int size = (list.size() + (i13 - 1)) / i13;
        int i14 = 0;
        while (i14 < size) {
            int i15 = i14 * i13;
            int i16 = i14 + 1;
            List<T> subList = list.subList(i15, Math.min(list.size(), i16 * i13));
            if (i14 == 0) {
                H(i10, subList, (list.size() + i11) - subList.size(), i12);
            } else {
                L(i15 + i10, subList, (a) null);
            }
            i14 = i16;
        }
        aVar.m(size());
    }

    public void L(int i10, @NonNull List<T> list, @Nullable a aVar) {
        int size = list.size();
        if (size != this.f12947g) {
            int size2 = size();
            int i11 = this.f12947g;
            boolean z10 = false;
            boolean z11 = i10 == size2 - (size2 % i11) && size < i11;
            if (this.f12943c == 0 && this.f12942b.size() == 1 && size > this.f12947g) {
                z10 = true;
            }
            if (!z10 && !z11) {
                throw new IllegalArgumentException("page introduces incorrect tiling");
            } else if (z10) {
                this.f12947g = size;
            }
        }
        int i12 = i10 / this.f12947g;
        b(i12, i12);
        int i13 = i12 - (this.f12941a / this.f12947g);
        List list2 = this.f12942b.get(i13);
        if (list2 == null || list2 == f12940j) {
            this.f12942b.set(i13, list);
            this.f12945e += size;
            if (aVar != null) {
                aVar.d(i10, size);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid position " + i10 + ": data already loaded");
    }

    /* access modifiers changed from: package-private */
    public boolean Q() {
        return this.f12947g > 0;
    }

    /* access modifiers changed from: package-private */
    public boolean T(int i10, int i11) {
        return S(i10, i11, this.f12942b.size() - 1);
    }

    /* access modifiers changed from: package-private */
    public boolean V(int i10, int i11) {
        return S(i10, i11, 0);
    }

    /* access modifiers changed from: package-private */
    public boolean W(int i10, boolean z10) {
        if (this.f12947g < 1 || this.f12942b.size() < 2) {
            throw new IllegalStateException("Trimming attempt before sufficient load");
        }
        int i11 = this.f12941a;
        if (i10 < i11) {
            return z10;
        }
        if (i10 >= this.f12946f + i11) {
            return !z10;
        }
        int i12 = (i10 - i11) / this.f12947g;
        if (z10) {
            for (int i13 = 0; i13 < i12; i13++) {
                if (this.f12942b.get(i13) != null) {
                    return false;
                }
            }
        } else {
            for (int size = this.f12942b.size() - 1; size > i12; size--) {
                if (this.f12942b.get(size) != null) {
                    return false;
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void X(@NonNull List<T> list, @NonNull a aVar) {
        int size = list.size();
        if (size == 0) {
            aVar.o();
            return;
        }
        int i10 = this.f12947g;
        if (i10 > 0 && size != i10) {
            if (this.f12942b.size() != 1 || size <= this.f12947g) {
                this.f12947g = -1;
            } else {
                this.f12947g = size;
            }
        }
        this.f12942b.add(0, list);
        this.f12945e += size;
        this.f12946f += size;
        int min = Math.min(this.f12941a, size);
        int i11 = size - min;
        if (min != 0) {
            this.f12941a -= min;
        }
        this.f12944d -= i11;
        this.f12948h += size;
        aVar.k(this.f12941a, min, i11);
    }

    /* access modifiers changed from: package-private */
    public boolean Y(int i10, int i11, int i12) {
        return this.f12945e + i12 > i10 && this.f12942b.size() > 1 && this.f12945e >= i11;
    }

    /* access modifiers changed from: package-private */
    public j<T> Z() {
        return new j<>(this);
    }

    /* access modifiers changed from: package-private */
    public boolean a0(boolean z10, int i10, int i11, @NonNull a aVar) {
        int i12 = 0;
        while (T(i10, i11)) {
            ArrayList<List<T>> arrayList = this.f12942b;
            List remove = arrayList.remove(arrayList.size() - 1);
            int size = remove == null ? this.f12947g : remove.size();
            i12 += size;
            this.f12946f -= size;
            this.f12945e -= remove == null ? 0 : remove.size();
        }
        if (i12 > 0) {
            int i13 = this.f12941a + this.f12946f;
            if (z10) {
                this.f12943c += i12;
                aVar.b(i13, i12);
            } else {
                aVar.c(i13, i12);
            }
        }
        return i12 > 0;
    }

    /* access modifiers changed from: package-private */
    public void b(int i10, int i11) {
        int i12;
        int i13 = this.f12941a / this.f12947g;
        if (i10 < i13) {
            int i14 = 0;
            while (true) {
                i12 = i13 - i10;
                if (i14 >= i12) {
                    break;
                }
                this.f12942b.add(0, (Object) null);
                i14++;
            }
            int i15 = i12 * this.f12947g;
            this.f12946f += i15;
            this.f12941a -= i15;
        } else {
            i10 = i13;
        }
        if (i11 >= this.f12942b.size() + i10) {
            int min = Math.min(this.f12943c, ((i11 + 1) - (this.f12942b.size() + i10)) * this.f12947g);
            for (int size = this.f12942b.size(); size <= i11 - i10; size++) {
                ArrayList<List<T>> arrayList = this.f12942b;
                arrayList.add(arrayList.size(), (Object) null);
            }
            this.f12946f += min;
            this.f12943c -= min;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean b0(boolean z10, int i10, int i11, @NonNull a aVar) {
        int i12 = 0;
        while (V(i10, i11)) {
            List remove = this.f12942b.remove(0);
            int size = remove == null ? this.f12947g : remove.size();
            i12 += size;
            this.f12946f -= size;
            this.f12945e -= remove == null ? 0 : remove.size();
        }
        if (i12 > 0) {
            if (z10) {
                int i13 = this.f12941a;
                this.f12941a = i13 + i12;
                aVar.b(i13, i12);
            } else {
                this.f12944d += i12;
                aVar.c(this.f12941a, i12);
            }
        }
        return i12 > 0;
    }

    public void c(int i10, int i11, int i12, a aVar) {
        int i13 = this.f12947g;
        if (i12 != i13) {
            if (i12 < i13) {
                throw new IllegalArgumentException("Page size cannot be reduced");
            } else if (this.f12942b.size() == 1 && this.f12943c == 0) {
                this.f12947g = i12;
            } else {
                throw new IllegalArgumentException("Page size can change only if last page is only one present");
            }
        }
        int size = size();
        int i14 = this.f12947g;
        int i15 = ((size + i14) - 1) / i14;
        int max = Math.max((i10 - i11) / i14, 0);
        int min = Math.min((i10 + i11) / this.f12947g, i15 - 1);
        b(max, min);
        int i16 = this.f12941a / this.f12947g;
        while (max <= min) {
            int i17 = max - i16;
            if (this.f12942b.get(i17) == null) {
                this.f12942b.set(i17, f12940j);
                aVar.n(max);
            }
            max++;
        }
    }

    /* access modifiers changed from: package-private */
    public void c0(int i10, @NonNull List<T> list, int i11, int i12, int i13, @NonNull a aVar) {
        boolean z10 = i12 != Integer.MAX_VALUE;
        boolean z11 = i11 > p();
        if (!z10 || !Y(i12, i13, list.size()) || !W(i10, z11)) {
            L(i10, list, aVar);
        } else {
            this.f12942b.set((i10 - this.f12941a) / this.f12947g, (Object) null);
            this.f12946f -= list.size();
            ArrayList<List<T>> arrayList = this.f12942b;
            if (z11) {
                arrayList.remove(0);
                this.f12941a += list.size();
            } else {
                arrayList.remove(arrayList.size() - 1);
                this.f12943c += list.size();
            }
        }
        if (!z10) {
            return;
        }
        if (z11) {
            b0(true, i12, i13, aVar);
        } else {
            a0(true, i12, i13, aVar);
        }
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull List<T> list, @NonNull a aVar) {
        int size = list.size();
        if (size == 0) {
            aVar.i();
            return;
        }
        if (this.f12947g > 0) {
            ArrayList<List<T>> arrayList = this.f12942b;
            int size2 = arrayList.get(arrayList.size() - 1).size();
            int i10 = this.f12947g;
            if (size2 != i10 || size > i10) {
                this.f12947g = -1;
            }
        }
        this.f12942b.add(list);
        this.f12945e += size;
        this.f12946f += size;
        int min = Math.min(this.f12943c, size);
        int i11 = size - min;
        if (min != 0) {
            this.f12943c -= min;
        }
        this.f12949i += size;
        aVar.f((this.f12941a + this.f12946f) - size, min, i11);
    }

    /* access modifiers changed from: package-private */
    public int f() {
        int i10 = this.f12941a;
        int size = this.f12942b.size();
        for (int i11 = 0; i11 < size; i11++) {
            List list = this.f12942b.get(i11);
            if (list != null && list != f12940j) {
                break;
            }
            i10 += this.f12947g;
        }
        return i10;
    }

    public T get(int i10) {
        int i11;
        if (i10 < 0 || i10 >= size()) {
            throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + size());
        }
        int i12 = i10 - this.f12941a;
        if (i12 >= 0 && i12 < this.f12946f) {
            if (Q()) {
                int i13 = this.f12947g;
                i11 = i12 / i13;
                i12 %= i13;
            } else {
                int size = this.f12942b.size();
                i11 = 0;
                while (i11 < size) {
                    int size2 = this.f12942b.get(i11).size();
                    if (size2 > i12) {
                        break;
                    }
                    i12 -= size2;
                    i11++;
                }
            }
            List list = this.f12942b.get(i11);
            if (!(list == null || list.size() == 0)) {
                return list.get(i12);
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public int i() {
        int i10 = this.f12943c;
        for (int size = this.f12942b.size() - 1; size >= 0; size--) {
            List list = this.f12942b.get(size);
            if (list != null && list != f12940j) {
                break;
            }
            i10 += this.f12947g;
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public T k() {
        return this.f12942b.get(0).get(0);
    }

    /* access modifiers changed from: package-private */
    public T m() {
        ArrayList<List<T>> arrayList = this.f12942b;
        List list = arrayList.get(arrayList.size() - 1);
        return list.get(list.size() - 1);
    }

    /* access modifiers changed from: package-private */
    public int n() {
        return this.f12941a;
    }

    /* access modifiers changed from: package-private */
    public int o() {
        return this.f12945e;
    }

    /* access modifiers changed from: package-private */
    public int p() {
        return this.f12941a + this.f12944d + (this.f12946f / 2);
    }

    /* access modifiers changed from: package-private */
    public int s() {
        return this.f12949i;
    }

    public int size() {
        return this.f12941a + this.f12946f + this.f12943c;
    }

    /* access modifiers changed from: package-private */
    public int t() {
        return this.f12948h;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("leading " + this.f12941a + ", storage " + this.f12946f + ", trailing " + E());
        for (int i10 = 0; i10 < this.f12942b.size(); i10++) {
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(this.f12942b.get(i10));
        }
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    public int u() {
        return this.f12942b.size();
    }

    /* access modifiers changed from: package-private */
    public int v() {
        return this.f12944d;
    }

    /* access modifiers changed from: package-private */
    public int w() {
        return this.f12946f;
    }
}
