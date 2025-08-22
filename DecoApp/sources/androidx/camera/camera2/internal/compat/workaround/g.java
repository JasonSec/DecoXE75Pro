package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.quirk.h;
import androidx.camera.camera2.internal.k3;
import androidx.camera.core.impl.a2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@RequiresApi(21)
public class g {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final h f3113a;

    @FunctionalInterface
    public interface a {
        void a(@NonNull k3 k3Var);
    }

    public g(@NonNull a2 a2Var) {
        this.f3113a = (h) a2Var.b(h.class);
    }

    private void a(@NonNull Set<k3> set) {
        for (k3 next : set) {
            next.h().w(next);
        }
    }

    private void b(@NonNull Set<k3> set) {
        for (k3 next : set) {
            next.h().x(next);
        }
    }

    public void c(@NonNull k3 k3Var, @NonNull List<k3> list, @NonNull List<k3> list2, @NonNull a aVar) {
        k3 next;
        k3 next2;
        if (d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<k3> it2 = list.iterator();
            while (it2.hasNext() && (next2 = it2.next()) != k3Var) {
                linkedHashSet.add(next2);
            }
            b(linkedHashSet);
        }
        aVar.a(k3Var);
        if (d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<k3> it3 = list2.iterator();
            while (it3.hasNext() && (next = it3.next()) != k3Var) {
                linkedHashSet2.add(next);
            }
            a(linkedHashSet2);
        }
    }

    public boolean d() {
        return this.f3113a != null;
    }
}
