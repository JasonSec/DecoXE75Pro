package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class z0 {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, u0> f12078a = new HashMap<>();

    public final void a() {
        for (u0 clear : this.f12078a.values()) {
            clear.clear();
        }
        this.f12078a.clear();
    }

    /* access modifiers changed from: package-private */
    public final u0 b(String str) {
        return this.f12078a.get(str);
    }

    /* access modifiers changed from: package-private */
    public Set<String> c() {
        return new HashSet(this.f12078a.keySet());
    }

    /* access modifiers changed from: package-private */
    public final void d(String str, u0 u0Var) {
        u0 put = this.f12078a.put(str, u0Var);
        if (put != null) {
            put.onCleared();
        }
    }
}
