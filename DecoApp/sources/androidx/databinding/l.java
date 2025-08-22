package androidx.databinding;

import androidx.collection.a;
import androidx.databinding.n;
import java.util.Collection;

public class l<K, V> extends a<K, V> implements n<K, V> {

    /* renamed from: n  reason: collision with root package name */
    private transient j f10337n;

    private void u(Object obj) {
        j jVar = this.f10337n;
        if (jVar != null) {
            jVar.i(this, 0, obj);
        }
    }

    public void a(n.a<? extends n<K, V>, K, V> aVar) {
        if (this.f10337n == null) {
            this.f10337n = new j();
        }
        this.f10337n.a(aVar);
    }

    public void b(n.a<? extends n<K, V>, K, V> aVar) {
        j jVar = this.f10337n;
        if (jVar != null) {
            jVar.o(aVar);
        }
    }

    public void clear() {
        if (!isEmpty()) {
            super.clear();
            u((Object) null);
        }
    }

    public V n(int i10) {
        Object l10 = l(i10);
        V n10 = super.n(i10);
        if (n10 != null) {
            u(l10);
        }
        return n10;
    }

    public V o(int i10, V v10) {
        Object l10 = l(i10);
        V o10 = super.o(i10, v10);
        u(l10);
        return o10;
    }

    public V put(K k10, V v10) {
        super.put(k10, v10);
        u(k10);
        return v10;
    }

    public boolean s(Collection<?> collection) {
        boolean z10 = false;
        for (Object h10 : collection) {
            int h11 = h(h10);
            if (h11 >= 0) {
                n(h11);
                z10 = true;
            }
        }
        return z10;
    }

    public boolean t(Collection<?> collection) {
        boolean z10 = false;
        for (int size = size() - 1; size >= 0; size--) {
            if (!collection.contains(l(size))) {
                n(size);
                z10 = true;
            }
        }
        return z10;
    }
}
