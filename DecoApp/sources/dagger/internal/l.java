package dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class l<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f80269b = "Set contributions cannot be null";

    /* renamed from: a  reason: collision with root package name */
    private final List<T> f80270a;

    private l(int i10) {
        this.f80270a = new ArrayList(i10);
    }

    public static <T> l<T> d(int i10) {
        return new l<>(i10);
    }

    public l<T> a(T t10) {
        this.f80270a.add(j.c(t10, f80269b));
        return this;
    }

    public l<T> b(Collection<? extends T> collection) {
        for (Object c10 : collection) {
            j.c(c10, f80269b);
        }
        this.f80270a.addAll(collection);
        return this;
    }

    public Set<T> c() {
        return this.f80270a.isEmpty() ? Collections.emptySet() : this.f80270a.size() == 1 ? Collections.singleton(this.f80270a.get(0)) : Collections.unmodifiableSet(new HashSet(this.f80270a));
    }
}
