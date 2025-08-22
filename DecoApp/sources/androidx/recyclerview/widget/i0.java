package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.lang.reflect.Array;

class i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final int f13505a;

    /* renamed from: b  reason: collision with root package name */
    private final SparseArray<a<T>> f13506b = new SparseArray<>(10);

    /* renamed from: c  reason: collision with root package name */
    a<T> f13507c;

    public static class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final T[] f13508a;

        /* renamed from: b  reason: collision with root package name */
        public int f13509b;

        /* renamed from: c  reason: collision with root package name */
        public int f13510c;

        /* renamed from: d  reason: collision with root package name */
        a<T> f13511d;

        public a(Class<T> cls, int i10) {
            this.f13508a = (Object[]) Array.newInstance(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public boolean a(int i10) {
            int i11 = this.f13509b;
            return i11 <= i10 && i10 < i11 + this.f13510c;
        }

        /* access modifiers changed from: package-private */
        public T b(int i10) {
            return this.f13508a[i10 - this.f13509b];
        }
    }

    public i0(int i10) {
        this.f13505a = i10;
    }

    public a<T> a(a<T> aVar) {
        int indexOfKey = this.f13506b.indexOfKey(aVar.f13509b);
        if (indexOfKey < 0) {
            this.f13506b.put(aVar.f13509b, aVar);
            return null;
        }
        a<T> valueAt = this.f13506b.valueAt(indexOfKey);
        this.f13506b.setValueAt(indexOfKey, aVar);
        if (this.f13507c == valueAt) {
            this.f13507c = aVar;
        }
        return valueAt;
    }

    public void b() {
        this.f13506b.clear();
    }

    public a<T> c(int i10) {
        if (i10 < 0 || i10 >= this.f13506b.size()) {
            return null;
        }
        return this.f13506b.valueAt(i10);
    }

    public T d(int i10) {
        a<T> aVar = this.f13507c;
        if (aVar == null || !aVar.a(i10)) {
            int indexOfKey = this.f13506b.indexOfKey(i10 - (i10 % this.f13505a));
            if (indexOfKey < 0) {
                return null;
            }
            this.f13507c = this.f13506b.valueAt(indexOfKey);
        }
        return this.f13507c.b(i10);
    }

    public a<T> e(int i10) {
        a<T> aVar = this.f13506b.get(i10);
        if (this.f13507c == aVar) {
            this.f13507c = null;
        }
        this.f13506b.delete(i10);
        return aVar;
    }

    public int f() {
        return this.f13506b.size();
    }
}
