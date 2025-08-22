package com.google.android.datatransport.runtime.dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class m<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f21148b = "Set contributions cannot be null";

    /* renamed from: a  reason: collision with root package name */
    private final List<T> f21149a;

    private m(int i10) {
        this.f21149a = new ArrayList(i10);
    }

    public static <T> m<T> d(int i10) {
        return new m<>(i10);
    }

    public m<T> a(T t10) {
        this.f21149a.add(k.c(t10, f21148b));
        return this;
    }

    public m<T> b(Collection<? extends T> collection) {
        for (Object c10 : collection) {
            k.c(c10, f21148b);
        }
        this.f21149a.addAll(collection);
        return this;
    }

    public Set<T> c() {
        int size = this.f21149a.size();
        return size != 0 ? size != 1 ? Collections.unmodifiableSet(new HashSet(this.f21149a)) : Collections.singleton(this.f21149a.get(0)) : Collections.emptySet();
    }
}
