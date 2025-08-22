package androidx.coordinatorlayout.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.l;
import androidx.core.util.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final q.a<ArrayList<T>> f8068a = new q.b(10);

    /* renamed from: b  reason: collision with root package name */
    private final l<T, ArrayList<T>> f8069b = new l<>();

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<T> f8070c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private final HashSet<T> f8071d = new HashSet<>();

    private void e(T t10, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (!arrayList.contains(t10)) {
            if (!hashSet.contains(t10)) {
                hashSet.add(t10);
                ArrayList arrayList2 = this.f8069b.get(t10);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        e(arrayList2.get(i10), arrayList, hashSet);
                    }
                }
                hashSet.remove(t10);
                arrayList.add(t10);
                return;
            }
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
    }

    @NonNull
    private ArrayList<T> f() {
        ArrayList<T> acquire = this.f8068a.acquire();
        return acquire == null ? new ArrayList<>() : acquire;
    }

    private void k(@NonNull ArrayList<T> arrayList) {
        arrayList.clear();
        this.f8068a.a(arrayList);
    }

    public void a(@NonNull T t10, @NonNull T t11) {
        if (!this.f8069b.containsKey(t10) || !this.f8069b.containsKey(t11)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayList = this.f8069b.get(t10);
        if (arrayList == null) {
            arrayList = f();
            this.f8069b.put(t10, arrayList);
        }
        arrayList.add(t11);
    }

    public void b(@NonNull T t10) {
        if (!this.f8069b.containsKey(t10)) {
            this.f8069b.put(t10, null);
        }
    }

    public void c() {
        int size = this.f8069b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList p10 = this.f8069b.p(i10);
            if (p10 != null) {
                k(p10);
            }
        }
        this.f8069b.clear();
    }

    public boolean d(@NonNull T t10) {
        return this.f8069b.containsKey(t10);
    }

    @Nullable
    public List g(@NonNull T t10) {
        return this.f8069b.get(t10);
    }

    @Nullable
    public List<T> h(@NonNull T t10) {
        int size = this.f8069b.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList p10 = this.f8069b.p(i10);
            if (p10 != null && p10.contains(t10)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f8069b.l(i10));
            }
        }
        return arrayList;
    }

    @NonNull
    public ArrayList<T> i() {
        this.f8070c.clear();
        this.f8071d.clear();
        int size = this.f8069b.size();
        for (int i10 = 0; i10 < size; i10++) {
            e(this.f8069b.l(i10), this.f8070c, this.f8071d);
        }
        return this.f8070c;
    }

    public boolean j(@NonNull T t10) {
        int size = this.f8069b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList p10 = this.f8069b.p(i10);
            if (p10 != null && p10.contains(t10)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public int l() {
        return this.f8069b.size();
    }
}
